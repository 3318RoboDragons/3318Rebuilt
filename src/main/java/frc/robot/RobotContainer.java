package frc.robot;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.filter.SlewRateLimiter;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.RobotModeTriggers;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import org.photonvision.PhotonCamera;

import com.ctre.phoenix6.swerve.SwerveRequest;

import frc.robot.subsystems.Intake;
import frc.robot.subsystems.Climber;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.subsystems.Feeder;
import frc.robot.subsystems.Shooter;
import frc.robot.subsystems.Swerve;
import frc.robot.subsystems.TunerConstants;
import frc.robot.subsystems.Hopper;

import com.ctre.phoenix6.swerve.SwerveModule.DriveRequestType;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine.Direction;

import frc.robot.Commands.SpinClimbMotor;
//import frc.robot.Commands.SpinIntakeArmMotor; Not Used
import frc.robot.Commands.SpinIntakeWheelMotor;
import frc.robot.Commands.SpinFeederMotor;
import frc.robot.Commands.SpinHopperMotor;
import frc.robot.Commands.AlignNShoot;
import frc.robot.Commands.MoveIntakeArmMotor;
import frc.robot.Commands.HomeIntakeArm;

//import frc.robot.subsystems.Shooter;

public class RobotContainer {
    public final CommandXboxController joystick = new CommandXboxController(0);

    // private final int translationAxis = XboxController.Axis.kLeftY.value;
    // private final int strafeAxis = XboxController.Axis.kLeftX.value;
    // private final int rotationAxis = XboxController.Axis.kRightX.value ;

    // private final SlewRateLimiter translationLimiter = new SlewRateLimiter(5.0);
    // private final SlewRateLimiter strafeLimiter = new SlewRateLimiter(5.0);
    // private final SlewRateLimiter rotationLimiter = new SlewRateLimiter(5.0);
    // private final SlewRateLimiter shooterLimiter = new SlewRateLimiter(1.0);

    //private final Climber climberSubsystem = new Climber();
    private final Intake intakeSubsystem = new Intake();
    //private final Feeder feederSubsystem = new Feeder();
    //private final Shooter shooterSubsystem = new Shooter();
    private final Swerve swerveSubsystem = new Swerve();
    private final Hopper hopperSubsystem = new Hopper();

    private static final PhotonCamera camera = new PhotonCamera("Camera");
    private HomeIntakeArm homeIntakeArm;
    public final CommandSwerveDrivetrain drivetrain = TunerConstants.createDrivetrain();
    private final SwerveRequest.FieldCentric drive = new SwerveRequest.FieldCentric()
            .withDeadband(Constants.MAX_TRANSLATION_MPS * 0.1).withRotationalDeadband(Constants.MAX_ROTATION_RADPS * 0.1) // Add a 10% deadband
            .withDriveRequestType(DriveRequestType.OpenLoopVoltage); // Use open-loop control for drive motors
    private final SwerveRequest.SwerveDriveBrake brake = new SwerveRequest.SwerveDriveBrake();
    private final SwerveRequest.PointWheelsAt point = new SwerveRequest.PointWheelsAt();

    public RobotContainer() {
        configureControllerButtons();
        //new HomeIntakeArm(intakeSubsystem);
        //hopperSubsystem.setDefaultCommand(new SpinHopperMotor(hopperSubsystem, 0.3));
    }

    public void configureControllerButtons() {
        //driver.a().whileTrue(new SpinClimbMotor(climberSubsystem, 0.5));
        //driver.b().whileTrue(new SpinClimbMotor(climberSubsystem, -0.5));

        //joystick.x().onTrue(new MoveIntakeArmMotor(intakeSubsystem));
        //driver.y().onTrue(new HomeIntakeArm(intakeSubsystem)); 
        joystick.y().whileTrue(new SpinHopperMotor(hopperSubsystem, -0.75)); 

        joystick.x().whileTrue(new SpinIntakeWheelMotor(intakeSubsystem, 0.5));
        //driver.rightBumper().toggleOnTrue(new AlignNShoot(
            //swerveSubsystem,
            //shooterSubsystem,
            //feederSubsystem,
            //hopperSubsystem,
            //camera
        //));



        // IMPORTANT - BELOW IS UNTESTED, PROP THE ROBOT UP AND TEST IT TO MAKE SURE
        // THAT IT WONT DRIVE INTO A WALL OR PERSON OUT OF CONTROL

        //if(false) //ADD PROPER TRIGGER FOR SHOOTING 
        //{
        //     swerveSubsystem.driveFaceHub(driver.getLeftX(),driver.getLeftY());
        //}
        //else
        //{
        //driver.a().whileTrue(() <- swerveSubsystem.drive(driver.getLeftY(), driver.getLeftX(), driver.getRightX()));
        //swerveSubsystem.drive(driver.getLeftY(), driver.getLeftX(), driver.getRightX());
        // swerveSubsystem.setDefaultCommand(
        // new RunCommand(
        // () -> swerveSubsystem.drive(
        //     driver.getLeftY(),  // Forward/Backward axis
        //     driver.getLeftX(),  // Left/Right axis
        //     driver.getRightX()  // Rotation
        // ),
        // swerveSubsystem
        // ));

        // Note that X is defined as forward according to WPILib convention,
        // and Y is defined as to the left according to WPILib convention.

        // // drive code
        // // drivetrain.setDefaultCommand(
        // //     // Drivetrain will execute this command periodically
        // //     drivetrain.applyRequest(() ->
        // //         drive.withVelocityX(-joystick.getLeftY() * Constants.MAX_TRANSLATION_MPS) // Drive forward with negative Y (forward)
        // //             .withVelocityY(-joystick.getLeftX() * Constants.MAX_TRANSLATION_MPS) // Drive left with negative X (left)
        // //             .withRotationalRate(-joystick.getRightX() * Constants.MAX_ROTATION_RADPS) // Drive counterclockwise with negative X (left)
        // //     )
        // // );

        // // Idle while the robot is disabled. This ensures the configured
        // // neutral mode is applied to the drive motors while disabled.
        // final var idle = new SwerveRequest.Idle();
        // RobotModeTriggers.disabled().whileTrue(
        //     drivetrain.applyRequest(() -> idle).ignoringDisable(true)
        // );

        // joystick.a().whileTrue(drivetrain.applyRequest(() -> brake));
        // joystick.b().whileTrue(drivetrain.applyRequest(() ->
        //     point.withModuleDirection(new Rotation2d(-joystick.getLeftY(), -joystick.getLeftX()))
        // ));

        // // Run SysId routines when holding back/start and X/Y.
        // // Note that each routine should be run exactly once in a single log.
        // joystick.back().and(joystick.y()).whileTrue(drivetrain.sysIdDynamic(Direction.kForward));
        // joystick.back().and(joystick.x()).whileTrue(drivetrain.sysIdDynamic(Direction.kReverse));
        // joystick.start().and(joystick.y()).whileTrue(drivetrain.sysIdQuasistatic(Direction.kForward));
        // joystick.start().and(joystick.x()).whileTrue(drivetrain.sysIdQuasistatic(Direction.kReverse));

        // // Reset the field-centric heading on left bumper press.
        // joystick.leftBumper().onTrue(drivetrain.runOnce(drivetrain::seedFieldCentric));

        // drivetrain.registerTelemetry(logger::telemeterize);
        
        //}
    }

    public void periodic()
    {
        SmartDashboard.putNumber("FORBACK: ", joystick.getLeftY());
        SmartDashboard.putNumber("LEFTRIGTT: ", joystick.getLeftX());
        SmartDashboard.putNumber("SPIN: ", joystick.getRightX());
        SmartDashboard.putNumber("IntakeSpeedInput: ", joystick.getRightY());
        
    }

    public static PhotonCamera getCamera() {
        return camera;
    }

    public HomeIntakeArm getHomeIntakeArm() {
        return homeIntakeArm;
    }

}
