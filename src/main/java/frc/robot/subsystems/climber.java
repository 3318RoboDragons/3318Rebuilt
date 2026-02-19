package frc.robot.subsystems;

//import com.ctre.phoenix.motorcontrol.can.TalonFX;

//import edu.wpi.first.wpilibj.TalonFX;
import edu.wpi.first.wpilibj.motorcontrol.PWMTalonFX;
import edu.wpi.first.wpilibj.motorcontrol.MotorController;
import edu.wpi.first.wpilibj.motorcontrol.PWMVictorSPX;  // Or any other motor controller, in case you use one alongside the TalonFX
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;  // For debugging and logging motor outputs
import edu.wpi.first.wpilibj2.command.SubsystemBase;  // If you're creating a subsystem
import edu.wpi.first.wpilibj.Counter;  // If using encoders for feedback
import edu.wpi.first.wpilibj.Encoder;  // If using an encoder for feedback


import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;

// 1 kraken


public class climber extends SubsystemBase {
    double a = 0.7; //random number
    double b = 1.0;
    public static final MotorController motor = new PWMTalonFX(0); //not spark
    
    public Command extendClimber()
    {
        return Commands.startEnd(
            () -> climber.set(-1*a),
            () -> climber.set(0),
            this
        );
    }
    public Command retractClimber()
    {
        return Commands.startEnd(
            () -> climber.set(a),
            () -> climber.set(0),
            this
        );
    }
    public Command stop()
    {
        return Commands.runOnce(() -> climber.set(0), this);
    }
    public Command resetClimber()
    {
        return Commands.startEnd(
            () -> climber.set(b), 
            () -> climber.set(0), 
            this
        );
    }
    public static void set(double speed)
    {
        motor.set(speed);

        boolean isMotorMoving = (speed != 0);
    }
}
