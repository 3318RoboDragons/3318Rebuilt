package frc.robot.subsystems;

import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Shooter extends SubsystemBase {
    private final TalonFX rightShooterMotor = new TalonFX(Constants.RIGHT_SHOOTER_KRAKEN_PORT);
    private final TalonFX leftShooterMotor = new TalonFX(Constants.LEFT_SHOOTER_KRAKEN_PORT);
    private final DutyCycleOut shooterMotorDutyRequest = new DutyCycleOut(0);

    public void setPercent(double speed) {
        rightShooterMotor.setControl(shooterMotorDutyRequest.withOutput(speed));
        leftShooterMotor.setControl(shooterMotorDutyRequest.withOutput(speed));
    }

    public void stop() {
        rightShooterMotor.setControl(shooterMotorDutyRequest.withOutput(0));
        leftShooterMotor.setControl(shooterMotorDutyRequest.withOutput(0));
    }

    /**
     * Calculates the flywheel RPM with no slip/backspin and perfect transfer to
     * reach target
     * 
     * @see https://www.desmos.com/calculator/x4skexyoim for plotter, derivation
     *      from 2d kinematics
     * @param deltaDistance Horizontal Distance from shooter exit to hub aim point
     * 
     */
    private double getTheoreticalRPM(double deltaDistance) {
        final double distanceOffset = 0.0; // Increase to aim further than middle of hub
        final double hoodAngleRadians = deg2rad(65); // from horizontal
        final double deltaHeight = inch2met(72) - inch2met(16);
        final double g = 9.81;
        final double flyWheelRadius = inch2met(4);

        double shootingDistance = deltaDistance + distanceOffset;

        double velocityTheoretical = (shootingDistance) / Math.cos(hoodAngleRadians) *
                Math.sqrt(
                        (-0.5 * g) / (deltaHeight - shootingDistance * Math.tan(hoodAngleRadians)));

        double RPMTheoretical = velocityTheoretical / flyWheelRadius * 30.0 / (Math.PI);

        return RPMTheoretical;
    }

    /**
     * Converts degrees to radians
     * 
     * @param degrees Input in degrees
     * @return Output in radians
     */
    private double deg2rad(double degrees) // degrees to radians
    {
        return degrees * Math.PI / 180;
    }

    /**
     * Converts inches to meters (1 Inch -> 0.0254 meters)
     * 
     * @param inches Input in inches
     * @return Output in Meters
     */
    private double inch2met(double inches) {
        return inches * 2.54 / 100.0;
    }
}

// 1 kraken to shoot 1 neo to index for each shooter (2 shooters)