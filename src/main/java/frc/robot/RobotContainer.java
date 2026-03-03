package frc.robot;

import edu.wpi.first.math.filter.SlewRateLimiter;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.Trigger;

import frc.robot.subsystems.Climber;
import frc.robot.commands.SpinClimbMotor;
import frc.robot.subsystems.Intake;
import frc.robot.commands.SpinIntakeArmMotor;
import frc.robot.commands.SpinIntakeWheelMotor;

//import frc.robot.subsystems.*;

public class RobotContainer {
    public final CommandXboxController driver = new CommandXboxController(0);

    
	private final int translationAxis = XboxController.Axis.kLeftY.value;
	private final int strafeAxis = XboxController.Axis.kLeftX.value;
 	private final int rotationAxis = XboxController.Axis.kRightX.value ;

  	private final SlewRateLimiter translationLimiter = new SlewRateLimiter(5.0);
  	private final SlewRateLimiter strafeLimiter = new SlewRateLimiter(5.0);
  	private final SlewRateLimiter rotationLimiter = new SlewRateLimiter(5.0);
    
    private final Climber climberSubsystem = new Climber();
    private final Intake intakeSubsystem = new Intake();

    private RobotContainer()
    {
        configureControllerButtons();
    }

    public void configureControllerButtons()
    {
        driver.a().whileTrue(new SpinClimbMotor(climberSubsystem, 0.5));
        driver.b().whileTrue(new SpinClimbMotor(climberSubsystem, -0.5));

        driver.x().whileTrue(new SpinIntakeArmMotor(intakeSubsystem, 0.5));
        driver.y().whileTrue(new SpinIntakeArmMotor(intakeSubsystem, -0.5));

        driver.rightTrigger().toggleOnTrue(new SpinIntakeWheelMotor(intakeSubsystem, 0.8));
    }

    public static RobotContainer getInstance() {
    	return m_robotContainer;
  	}

}
