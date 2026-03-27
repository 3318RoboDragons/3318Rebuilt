package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;

import com.ctre.phoenix6.swerve.SwerveRequest;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.DriverStation.Alliance;
import frc.robot.LimelightHelpers;
import frc.robot.Constants;

import org.photonvision.PhotonCamera;
import org.photonvision.PhotonPoseEstimator;
import org.photonvision.targeting.PhotonPipelineResult;

import java.util.Optional;

import org.photonvision.EstimatedRobotPose;

import frc.robot.subsystems.Intake;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.subsystems.Feeder;
import frc.robot.subsystems.Hopper;
import frc.robot.subsystems.Shooter;

public class AlignAndShoot extends Command{
    private final Intake intake;
    private final Hopper hopper;
    private final Feeder feeder;
    private final Shooter shooter;
    private final PhotonCamera camera;
    private final CommandSwerveDrivetrain drivetrain;
    private final SwerveRequest.FieldCentric drive;

    private enum State {CLEAR, PREPARE, FEED, DONE}
    private State state;
    private Pose2d hubCoords = null;
    private Timer timer = new Timer();
    private Timer lostTarget = new Timer();
    double targetSpeed = Constants.MANUAL_SHOOTER_SPEED;

    public AlignAndShoot(Intake intake, Hopper hopper, Feeder feeder, Shooter shooter, CommandSwerveDrivetrain drivetrain, SwerveRequest.FieldCentric drive, PhotonCamera camera) {
        this.intake = intake;
        this.hopper = hopper;
        this.feeder = feeder;
        this.shooter = shooter;
        this.drivetrain = drivetrain;
        this.drive = drive;
        this.camera = camera;

        addRequirements(intake, hopper, feeder, shooter, drivetrain);
    }

    @Override
    public void initialize() {
        timer.reset();
        lostTarget.reset();
        state = State.CLEAR;
        //LimelightHelpers.setPipelineIndex(Constants.LIMELIGHT_NAME, Constants.HUB_PIPELINE_INDEX); //looks for only the hub april tags, limelight
        timer.start();
        lostTarget.start();
        findHubCoords();
    }

    @Override
    public void execute() {
        switch(state){
        case CLEAR: //Runs the feeder motors backwards to clear any balls still stuck in the shooter
            feeder.setFeederSpeed(Constants.CLEAR_POWER);

            if (timer.hasElapsed(Constants.CLEAR_TIME_SEC)){
                feeder.stop();
                timer.stop();
                state = State.PREPARE;
            }
            break;

        case PREPARE: //Aligns the bot with the hub and spins the shooter motors up to speed
            
            drivetrain.setControl(
                drive.withVelocityX(0) 
                    .withVelocityY(0) 
                    .withRotationalRate(1)
                    //.withRotationalRate(LimelightHelpers.getTX(Constants.LIMELIGHT_NAME) * -Constants.TX_ROTATIONAL_SPEED) // Locks rotation towards april tag
            );

            boolean hasTarget = LimelightHelpers.getTV(Constants.LIMELIGHT_NAME); //Does the limelight see a target (TV)
            if (hasTarget){
                lostTarget.reset();
                var pose = LimelightHelpers.getTargetPose3d_CameraSpace(Constants.LIMELIGHT_NAME);
                if (pose != null){
                    double x = pose.getX(); //Left/right
                    double z = pose.getZ(); //toward target
                    targetSpeed = shooter.getCorrectedRPS(Math.sqrt(x*x + z*z)); //calculates speed required to go into the hub
                }
            }
            else {
                if (lostTarget.hasElapsed(1)){ //Waits 1 second before exiting the command, this is to stop camera flickers from stopping it
                    state = State.DONE;
                    //Add later some sort of warning that april tag not found
                }
            }

            shooter.setShooterSpeed(targetSpeed); //Sets the shooter to the calculated speed

            //checks if robot is at the correction orientation and shooter is at speed
            if (Math.abs(LimelightHelpers.getTX(Constants.LIMELIGHT_NAME)) < 3.0 && shooter.isAtSpeed(targetSpeed)) {
                state = State.FEED;
            }
            break;

        case FEED: //Runs all of the motors required in the shooting sequence
            feeder.setFeederSpeed(Constants.FEED_POWER);
            hopper.setHopperSpeed(Constants.FEED_POWER);
            intake.setWheelSpeedPercentage(Constants.FEED_POWER);
            shooter.setShooterSpeed(targetSpeed);
            break;
        
        case DONE:
            break;
    }

        
    }

    @Override
    public void end(boolean interrupted) { //stops all motors and resets april tag
        intake.stopWheel();
        shooter.stop();
        feeder.stop();
        hopper.stop();

        //LimelightHelpers.setPipelineIndex(Constants.LIMELIGHT_NAME, Constants.POSE_PIPELINE_INDEX); //resets to looking for all tags

        state = State.DONE;
    }

    @Override 
    public boolean isFinished() {
        return state == State.DONE; 
    }

    //find the alliance color and set the specific hub coords
    public void findHubCoords(){
        Optional<Alliance> alliance = DriverStation.getAlliance();
        if (alliance.isPresent()) {
            hubCoords = (alliance.get() == Alliance.Red) ? Constants.RED_HUB_CORDS : Constants.BLUE_HUB_CORDS;
        }
    }

    public double calcRotation(){
        return 0;
    }
}
