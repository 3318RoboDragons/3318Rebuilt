package frc.robot.subsystems;

import com.ctre.phoenix6.swerve.SwerveModule;

import edu.wpi.first.math.estimator.SwerveDrivePoseEstimator;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.Kinematics;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj.ADXRS450_Gyro;
import edu.wpi.first.wpilibj.SPI;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotSwerveModule;

public class Swerve extends SubsystemBase {
    private final Translation2d m_frontLeftModuleLocation = new Translation2d(-1, 2);
    private final Translation2d m_frontRightModuleLocation = new Translation2d(1, 2);
    private final Translation2d m_backLeftModuleLocation = new Translation2d(1, -2);
    private final Translation2d m_backRightModuleLocation = new Translation2d(-1, 2);

    private final SwerveDriveKinematics m_Kinematics = new SwerveDriveKinematics(
            m_frontLeftModuleLocation,
            m_frontRightModuleLocation,
            m_backLeftModuleLocation,
            m_backRightModuleLocation);

    private SwerveDrivePoseEstimator m_PoseEstimator;
    private static ADXRS450_Gyro gyro = new ADXRS450_Gyro(SPI.Port.kOnboardCS0);

    private RobotSwerveModule frontLeftSwerveMod = new RobotSwerveModule(0, 0, 0);
    private RobotSwerveModule frontRightSwerveMod = new RobotSwerveModule(0, 0, 0);
    private RobotSwerveModule backLeftSwerveMod = new RobotSwerveModule(0, 0, 0);
    private RobotSwerveModule backRightSwerveMod = new RobotSwerveModule(0, 0, 0);
    private RobotSwerveModule[] swerveModules = {
            frontLeftSwerveMod,
            frontRightSwerveMod,
            backLeftSwerveMod,
            backRightSwerveMod
    };

    private final double maxLinearSpeed = 4.5;

    public Swerve() {
        gyro.calibrate();

        m_PoseEstimator = new SwerveDrivePoseEstimator(
                m_Kinematics,
                getHeading(),
                getModulePositions(),
                new Pose2d());
    }

    /**
     * FL,FR,BL,BR
     * 
     * @return an array of swerve module positions (distance, angle)
     */
    public SwerveModulePosition[] getModulePositions() {
        SwerveModulePosition[] modPositions = {
                frontLeftSwerveMod.getModulePosition(),
                frontRightSwerveMod.getModulePosition(),
                backLeftSwerveMod.getModulePosition(),
                backRightSwerveMod.getModulePosition()
        };
        return modPositions;
    }

    /**
     * 
     * @return The robots pose based on the swerve's odometry
     */
    public Pose2d getPose() {
        return m_PoseEstimator.getEstimatedPosition();
    }

    /**
     * Swerve Drive Inputer Handler
     * 
     * @param strafeControllerInput      LeftX Controller Input: controls left-right
     *                                   motion
     * @param translationControllerInput LeftY Controller Input: controls
     *                                   forward-backward motion
     * @param rotationControllerInput    RightX Controller Input: controls rotation
     */
    public void drive(double strafeControllerInput, double translationControllerInput, double rotationControllerInput) {
        ChassisSpeeds speeds = ChassisSpeeds.fromFieldRelativeSpeeds(
                strafeControllerInput,
                translationControllerInput,
                rotationControllerInput,
                getHeading());

        SwerveModuleState[] swerveModuleStates = m_Kinematics.toSwerveModuleStates(speeds);

        SwerveDriveKinematics.desaturateWheelSpeeds(swerveModuleStates, maxLinearSpeed);

        frontLeftSwerveMod.setDesiredState(swerveModuleStates[0]);
        frontRightSwerveMod.setDesiredState(swerveModuleStates[1]);
        backLeftSwerveMod.setDesiredState(swerveModuleStates[2]);
        backRightSwerveMod.setDesiredState(swerveModuleStates[3]);
    }

    /**
     * 
     * @return Yaw angle from gyroscope in radians
     */
    public Rotation2d getHeading() {
        return new Rotation2d(gyro.getAngle() * Math.PI / 180.0);
    }

    @Override
    public void periodic() {
        m_PoseEstimator.update(getHeading(), getModulePositions());
    }
}
