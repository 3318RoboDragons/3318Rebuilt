package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;


import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;



public class Intake extends SubsystemBase
{    
    private SparkMax intakeMotor = new SparkMax(0, MotorType.kBrushless); //CAN ID
    private boolean isMotorMoving = false;
    private boolean intakeIsExtended = true;

    public Command intakeFuel()
    {
        if(intakeIsExtended)
        {
            return Commands.startEnd(
                () -> setNeo(0.5),
                () ->  setNeo(0),
                this
            );
        }
        else
        {
            return Commands.startEnd(
                () -> setNeo(0),
                () ->  setNeo(0),
                this
            );
        }
        
    }

    public Command OuttakeFuel()
    {
        if(intakeIsExtended)
        {
            return Commands.startEnd(
                () -> setNeo(-0.5),
                () ->  setNeo(0),
                this
            );
        }
        else
        {
            return Commands.startEnd(
                () -> setNeo(0),
                () ->  setNeo(0),
                this
            );
        }
    }

    public void setNeo(double speed)
    {
        intakeMotor.set(speed);

        this.isMotorMoving = (speed != 0);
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

    
}



// kraken for rollers and neo for up and down