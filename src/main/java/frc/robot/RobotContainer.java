package frc.robot;

import edu.wpi.first.math.filter.SlewRateLimiter;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.Trigger;

import frc.robot.subsystems.*;

public class RobotContainer {
    private static RobotContainer m_robotContainer = new RobotContainer();
    public final CommandXboxController driver = new CommandXboxController(0);

    
	private final int translationAxis = XboxController.Axis.kLeftY.value;
	private final int strafeAxis = XboxController.Axis.kLeftX.value;
 	private final int rotationAxis = XboxController.Axis.kRightX.value ;

  	private final SlewRateLimiter translationLimiter = new SlewRateLimiter(5.0);
  	private final SlewRateLimiter strafeLimiter = new SlewRateLimiter(5.0);
  	private final SlewRateLimiter rotationLimiter = new SlewRateLimiter(5.0);
    
    public final intake intakeSubsystemInstance = new intake();

    private RobotContainer()
    {
        configureControllerButtons();
    }

    public void configureControllerButtons()
    {
        final Trigger intakeTrigger = driver.a();
        final Trigger outtakeTrigger = driver.b();

        intakeTrigger.onTrue(intakeSubsystemInstance.intakeFuel());
        outtakeTrigger.onTrue(intakeSubsystemInstance.OuttakeFuel());
    }

    public static RobotContainer getInstance() {
    	return m_robotContainer;
  	}

}
