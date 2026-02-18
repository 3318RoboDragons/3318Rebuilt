package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

// 1 kraken


public class Climber extends SubsystemBase {
    public static final SparkMax motor = new SparkMax(9, MotorType.kraken);
    public Command extendClimber()
    {
        return Commands.startEnd(
            () -> Climber.set(-0.7),
            () -> Climber.set(0),
            this
        );
    }
    public Command retractClimber()
    {
        return Commands.startEnd(
            () -> Climber.set(0.7),
            () -> Climber.set(0),
            this
        );
    }
    public Command stop()
    {
        return Commands.runOnce(() -> Climber.set(0), this);
    }
    public Command resetClimber()
    {
        return Commands.startEnd(
            () -> Climber.set(1), 
            () -> Climber.set(0), 
            this
        );
    }
    public static void set(double speed)
    {
        motor.set(speed);

        boolean isMotorMoving = (speed != 0);
    }
}
