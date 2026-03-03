package frc.robot;

import com.ctre.phoenix6.hardware.CANcoder;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.jni.CANSparkJNI;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj.motorcontrol.Spark;

public class RobotSwerveModule {

    private int driveMotorCANID;
    private int swerveMotorCANID;
    private int CANCoderID;
    private SparkMax driveMotor;
    private SparkMax swerveMotor;
    private CANcoder absoluteEncoder;
    private RelativeEncoder driveRelativeEncoder;
    private RelativeEncoder swerveRelativeEncoder;

    private Rotation2d angleOffset = new Rotation2d(0);

    private final double wheelRadiusMeters = 0.1;
    private final double maxLinearSpeed = 4.5;
    private final double maxAngularSpeed = 2 * Math.PI;

    private SparkClosedLoopController angleClosedLoopController;

    public RobotSwerveModule(int driveMotorCANID, int swerveMotorCANID, int CANCoderID)
    {
        this.driveMotorCANID = driveMotorCANID;
        this.swerveMotorCANID = swerveMotorCANID;
        this.CANCoderID = CANCoderID;
        driveMotor = new SparkMax(driveMotorCANID, MotorType.kBrushless);
        swerveMotor = new SparkMax(swerveMotorCANID, MotorType.kBrushless);
        absoluteEncoder = new CANcoder(CANCoderID);
        driveRelativeEncoder = driveMotor.getEncoder();
        swerveRelativeEncoder = swerveMotor.getEncoder();
        angleClosedLoopController = swerveMotor.getClosedLoopController();

        resetToAbsolute();
    }

    public void resetToAbsolute()
    {
        double absolutePosition = absoluteEncoder.getAbsolutePosition().getValueAsDouble() * 2 * Math.PI - angleOffset.getRotations();
        swerveRelativeEncoder.setPosition(absolutePosition);
    }

    public SwerveModuleState getState()
    {
        return new SwerveModuleState(
            RPM2MPS( driveRelativeEncoder.getVelocity() ),
            new Rotation2d(ROT2RAD(swerveRelativeEncoder.getPosition()))
        );
    }
    
    public void setDesiredState(SwerveModuleState newState)
    {
        newState.optimize(new Rotation2d(ROT2RAD(swerveRelativeEncoder.getPosition())));

        driveMotor.set(newState.speedMetersPerSecond / maxLinearSpeed);
        angleClosedLoopController.setSetpoint(newState.angle.getRotations(), ControlType.kPosition);
    }

    public SwerveModulePosition getModulePosition()
    {
        return new SwerveModulePosition(
            ROT2MET( driveRelativeEncoder.getPosition()),
            new Rotation2d(ROT2RAD(swerveRelativeEncoder.getPosition()))
        );
    }


    private double ROT2MET(double rotations)
    {
        return rotations * 2 * Math.PI * wheelRadiusMeters;
    }

    private double RPM2MPS(double RPM)
    {
        return RPM * Math.PI * wheelRadiusMeters / 30.0;
    }

    private double ROT2RAD(double rotations)
    {
        return rotations * 2 * Math.PI;
    }
}
