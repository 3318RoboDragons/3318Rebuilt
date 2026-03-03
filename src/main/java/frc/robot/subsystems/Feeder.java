package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Feeder extends SubsystemBase {
    private final SparkMax feederMotor;
    private final DutyCycleOut percentageSpeed = new DutyCycleOut(0);

    public Feeder() {
        feederMotor = new SparkMax(Constants.FEEDER_SHOOTER_NEO_PORT, MotorType.kBrushless);
        SparkMaxConfig feederConfig = new SparkMaxConfig();

        feederConfig
                .smartCurrentLimit(40)
                .idleMode(IdleMode.kBrake)
                .inverted(false);

        feederMotor.configure(
                feederConfig,
                ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters);

    }

    public void setFeederSpeed(double speed) {
        feederMotor.set(speed);
    }

    public void stop() {
        feederMotor.stopMotor();
    }
}
