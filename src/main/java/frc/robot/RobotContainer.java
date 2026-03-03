package frc.robot;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.filter.SlewRateLimiter;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.subsystems.Intake;
import frc.robot.subsystems.Shooter;

public class RobotContainer {
    private static RobotContainer m_robotContainer = new RobotContainer();
    public final CommandXboxController driver = new CommandXboxController(0);

    
	// private final int translationAxis = XboxController.Axis.kLeftY.value;
	// private final int strafeAxis = XboxController.Axis.kLeftX.value;
 	// private final int rotationAxis = XboxController.Axis.kRightX.value ;

  	// private final SlewRateLimiter translationLimiter = new SlewRateLimiter(5.0);
  	// private final SlewRateLimiter strafeLimiter = new SlewRateLimiter(5.0);
  	// private final SlewRateLimiter rotationLimiter = new SlewRateLimiter(5.0);
    private final SlewRateLimiter shooterLimiter = new SlewRateLimiter(1.0);
    
    private final Intake intakeSubsystemInstance = new Intake();
    private final Shooter shooterSubsystemInstance = new Shooter();

    public RobotContainer()
    {
        configureControllerButtons();
    }

    public void configureControllerButtons()
    {
        //Controller Buttons Config
        final Trigger intakeTrigger = driver.a();
        final Trigger outtakeTrigger = driver.b();

        //Intake Controller
        intakeTrigger.onTrue(intakeSubsystemInstance.intakeFuel());
        outtakeTrigger.onTrue(intakeSubsystemInstance.OuttakeFuel());

        //Test Shooter Control
        double shooterInput = shooterLimiter.calculate(MathUtil.applyDeadband(-driver.getRightY(), 0.08));
        shooterSubsystemInstance.setDefaultCommand(
            new RunCommand(
                () -> shooterSubsystemInstance.setPercent(shooterInput),
                shooterSubsystemInstance
            )
        );
    }

    public static RobotContainer getInstance() {
    	return m_robotContainer;
  	}

}
