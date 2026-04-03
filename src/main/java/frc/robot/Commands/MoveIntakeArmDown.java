package frc.robot.Commands;

import frc.robot.Constants;
import frc.robot.subsystems.Intake;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkBase.ControlType;

import edu.wpi.first.wpilibj2.command.Command;

public class MoveIntakeArmDown extends Command {
    private final Intake intakeSubsystem;
    private final SparkClosedLoopController pidController;  
    private final RelativeEncoder encoder;  
    private boolean reachedClosePosition = false;

    public MoveIntakeArmDown(Intake intakeSubsystem) {
        this.intakeSubsystem = intakeSubsystem;
        this.pidController = intakeSubsystem.getPIDController();
        this.encoder = intakeSubsystem.getEncoder();

        addRequirements(intakeSubsystem);
    }

    @Override
    public void initialize() {
        //start moving to the up or down position based on if it's currently up or down
        //if (intakeSubsystem.isArmUp()) {
        pidController.setSetpoint(Constants.INTAKE_LIFTER_DOWN_POS, ControlType.kPosition);
        //}
    }

    @Override
    public void execute() {
        if (!reachedClosePosition){
            if (Math.abs(encoder.getPosition() - Constants.INTAKE_LIFTER_DOWN_POS) < Constants.INTAKE_LIFTER_TOLERANCE){
                reachedClosePosition = true;

                intakeSubsystem.stop();
            }
        }
    }

    @Override
    public boolean isFinished() {
        //continuously check if it has reached the up/down position (fault tolerance of 0.05)
        return reachedClosePosition;
    }

    @Override
    public void end(boolean interrupted) {
        //intakeSubsystem.stop();
        intakeSubsystem.getPIDController().setSetpoint(intakeSubsystem.getEncoder().getPosition(), ControlType.kPosition);
        reachedClosePosition = false;
    }
}