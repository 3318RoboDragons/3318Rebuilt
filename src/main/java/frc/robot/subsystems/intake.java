package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;

// import com.revrobotics.CANSparkMax;
// import com.revrobotics.CANSparkLowLevel.MotorType;

import com.ctre.phoenix6.hardware.CANcoder;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;



public class intake extends SubsystemBase{
    
    public static SparkMax intakeMotor = new SparkMax(0, MotorType.kBrushless); //CAN ID
    private static boolean isMotorMoving;

    public Command intakeFuel()
    {
        return Commands.startEnd(
            () -> intake.setNeo(0.5),
            () ->  intake.setNeo(0),
            this
        );
        
    }

    public Command OuttakeFuel()
    {
        return Commands.startEnd(
            () -> intake.setNeo(-0.5),
            () ->  intake.setNeo(0),
            this
        );
        
    }

    // public Command retract()
    // {
    //     return Commands.startEnd{

    //     };
    // }

    // public Command startIntake()
    // {
    //     return Commands.startEnd{

    //     };
    // }

    // public Command stop()
    // {
    //     return Commands.startEnd{

    //     };
    // }

    public static void setNeo(double speed)
    {
        intakeMotor.set(speed);

        isMotorMoving = (speed != 0);
    }
}



// kraken for rollers and neo for up and down