package frc.robot.Commands;

import frc.robot.subsystems.Swerve;
import frc.robot.subsystems.Shooter;
import frc.robot.subsystems.Feeder;
import edu.wpi.first.wpilibj2.command.Command;
import frc.Robot.Constants;

//for when we get camera figured out
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import org.photonvision.PhotonCamera;
import org.photonvision.targeting.PhotonTrackedTarget;
import org.photonvision.targeting.PhotonPipelineResult;

public class AlignNShoot {
    private final Swerve swerve;
    private final Shooter shooter;
    private final Feeder feeder;

    private final PhotonCamera camera;

    private final double initialSpeed = 60;
    
    private enum State {
        SPIN_UP,  // wait for shooter wheels to reach speed
        ALIGN,    // rotate toward vision target
        CLEAR,    // brief reverse pulse on feeder
        FEED,     // push game piece into shooter
        DONE      // command is finished
    }
    private State state;

    public AlignNShoot(Swerve swerve, Shooter shooter, Feeder feeder, PhotonCamera camera) {
        this.swerve = swerve;
        this.shooter = shooter;
        this.feeder = feeder;
        this.camera = camera;
        addRequirements(swerve, shooter, feeder);
    }

    @Override
    public void initialize() {
        state = State.SPIN_UP;
        shooter.setShooterSpeed(initialSpeed);
    }

    @Override
    public void execute() {
        switch (state){
            case SPIN_UP: {
                if (shooter.isAtSpeed(initialSpeed)) {
                    state = State.ALIGN;
                }
                break;
            }
            case ALIGN: {
                //rotate to face hub
                shooter.driveFaceHub(0,0,0); 

                //get distance from target and set shooter speed
                PhotonPipelineResult result = camera.getLatestResult();
                int[] hubTags = getAllianceHubTagIds();
                PhotonTrackedTarget hubTarget = null;
                double bestArea = 0;
                if (result.hasTargets()) {
                    for (PhotonTrackedTarget target : result.getTargets()){
                        if (isHubTag(hubTags, target) && target.getArea() > bestArea) {
                            hubTarget = target;
                            bestArea = target.getArea();
                        }
                    }
                }
                if (hubTarget != null) {
                    double targetPitch = Shooter.deg2rad(hubTarget.getPitch);
                    double distance = (Constants.HUB_HEIGHT - Constants.CAMERA_HEIGHT) / Math.tan(targetPitch);
                    shooter.setSpeed(shooter.RPM2RPS(shooter.getTheoreticalRPM(distance))); //theoretical
                }
                
                //if reached target pose and target speed
                    state = State.CLEAR;
                break;
            }

        }
    }

    private boolean isHubTag(int[] hubtags, PhotonTrackedTarget target) {
        for (int id : hubtags) {
            if (id == target.getFiducialID()) 
                return true;
        }
    }

    private int[] getAllianceHubTagIds() {
        var alliance = DriverStation.getAlliance();
        if (alliance.isEmpty()) return null;
        return alliance.get() == DriverStation.Alliance.Red
                ? Constants.Vision.RED_HUB_TAG_IDS
                : Constants.Vision.BLUE_HUB_TAG_IDS;
    }
}
