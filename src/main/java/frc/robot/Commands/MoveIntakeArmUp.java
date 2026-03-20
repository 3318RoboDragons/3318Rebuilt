package frc.robot.Commands;

import frc.robot.Constants;
import frc.robot.subsystems.Intake;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkBase.ControlType;

import edu.wpi.first.wpilibj2.command.Command;

public class MoveIntakeArmUp extends Command {
    private final Intake intakeSubsystem;
    private final SparkClosedLoopController pidController;  
    private final RelativeEncoder encoder;  

    public MoveIntakeArmUp(Intake intakeSubsystem) {
        this.intakeSubsystem = intakeSubsystem;
        this.pidController = intakeSubsystem.getPIDController();
        this.encoder = intakeSubsystem.getEncoder();

        addRequirements(intakeSubsystem);
    }

    @Override
    public void initialize() {
        if (!intakeSubsystem.isArmUp()) {
            pidController.setSetpoint(Constants.INTAKE_LIFTER_UP_POS, ControlType.kPosition);
        }
    }

    @Override
    public void execute() {}

    @Override
    public boolean isFinished() {
        //continuously check if it has reached the up position
        return Math.abs(encoder.getPosition() - Constants.INTAKE_LIFTER_UP_POS) < Constants.INTAKE_LIFTER_TOLERANCE;
    }

    @Override
    public void end(boolean interrupted) {
        intakeSubsystem.stop();
    }
}