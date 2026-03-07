package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.Intake;

public class SpinIntakeWheelMotor extends Command {

    private final Intake intakeSubsystem;
    private final double speed;
    private CommandXboxController joystick = new CommandXboxController(0);

    public SpinIntakeWheelMotor(Intake intakeSubsystem, double speed) {
        this.intakeSubsystem = intakeSubsystem;
        this.speed = speed;
        addRequirements(this.intakeSubsystem);
    }

    @Override
    public void execute() {
        intakeSubsystem.setWheelSpeedPercentage(-1*joystick.getRightY());
    }

    @Override
    public void end(boolean interrupted) {
        intakeSubsystem.stopWheel();
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}