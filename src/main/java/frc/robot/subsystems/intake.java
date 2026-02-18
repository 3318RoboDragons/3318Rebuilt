package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;

import com.revrobotics.CANSparkMax;
import com.revrobotics.CANSparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class intake extends SubsystemBase{
    

    public Command extend()
    {
        return Commands.startEnd(
            
        );
        
    }

    public Command retract()
    {
        return Commands.startEnd{

        };
    }

    public Command startIntake()
    {
        return Commands.startEnd{

        };
    }

    public Command stop()
    {
        return Commands.startEnd{

        };
    }

    public static void setNeo(double speed)
    {
        
    }
}



// kraken for rollers and neo for up and down