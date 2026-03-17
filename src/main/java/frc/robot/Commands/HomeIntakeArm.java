package frc.robot.Commands;

import frc.robot.Constants;
import frc.robot.subsystems.Intake;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkBase.ControlType;

import edu.wpi.first.wpilibj2.command.Command;

public class HomeIntakeArm extends Command {
    private final Intake intakeSubsystem;
    private boolean isHomed;

    public HomeIntakeArm(Intake intakeSubsystem) {
        this.intakeSubsystem = intakeSubsystem;
        this.isHomed = intakeSubsystem.getHallEffectSensorState();

        addRequirements(intakeSubsystem);
    }

    @Override
    public void execute() {
        if(intakeSubsystem.getHallEffectSensorState())
        {
            intakeSubsystem.setArmSpeed(0);
            this.isHomed = true;
        }
        else
        {
            intakeSubsystem.setArmSpeed(Constants.INTAKE_LIFTER_HOMING_SPEED);
        }
          
    }

    @Override
    public boolean isFinished() {
        // TODOadd Timeout
        return isHomed;
    }

    @Override
    public void end(boolean interrupted) 
    {
        intakeSubsystem.resetLifterEncoder();
    }
}