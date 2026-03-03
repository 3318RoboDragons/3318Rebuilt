package frc.robot.subsystems;

import com.ctre.phoenix6.swerve.SwerveModule;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.Kinematics;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Swerve extends SubsystemBase {
     Translation2d m_frontLeftModuleLocation = new Translation2d(-1,2);
     Translation2d m_frontRightModuleLocation = new Translation2d(1,2);
     Translation2d m_backLeftModuleLocation = new Translation2d(1,-2);
     Translation2d m_backRightModuleLocation = new Translation2d(-1,2);

     SwerveDriveKinematics m_Kinematics = new SwerveDriveKinematics(
        m_frontLeftModuleLocation,
        m_frontRightModuleLocation,
        m_backLeftModuleLocation,
        m_backRightModuleLocation
    );

    public void drive(double strafeControllerInput, double translationControllerInput, double rotationControllerInput)
    {
        
        ChassisSpeeds speeds = ChassisSpeeds.fromFieldRelativeSpeeds(
            strafeControllerInput, 
            translationControllerInput, 
            rotationControllerInput,
            new Rotation2d()//getPose().getRotation()
        );

        SwerveModuleState[] swerveModuleStates = m_Kinematics.toSwerveModuleStates(speeds);


    }





    private class swerveModProperties
    { 
        private int driveMotorCANID;
        private int swerveMotorCANID;
        private int encoderCANID;

        public swerveModProperties(int driveMotorCANID, int swerveMotorCANID, int encoderCANID)
        {
            this.driveMotorCANID = driveMotorCANID;
            this.swerveMotorCANID = swerveMotorCANID;
            this.encoderCANID = encoderCANID;
        }


    }
}


