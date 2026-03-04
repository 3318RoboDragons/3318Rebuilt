package frc.robot;

import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.util.Units;

public final class Constants {
    //climber
    public static final int CLIMBER_KRAKEN_ID = 13; // fix port number

    //intake
    public static final int INTAKE_ARM_NEO_ID = 14; // fix port number
    public static final int INTAKE_WHEEL_KRAKEN_ID = 15; // fix port number

    //shooter
    public static final int LEFT_SHOOTER_KRAKEN_ID = 16; // fix port number
    public static final int RIGHT_SHOOTER_KRAKEN_ID = 17; // fix port number
    
    //feeder
    public static final int FEEDER_SHOOTER_NEO_ID = 18; //fix port number

    //hooper
    public static final int HOPPER_NEO_ID = 19; //fix port number

    // Pigeon 2 IMU (gyro) — used for field-oriented drive
    public static final int PIGEON = 13;

    // ---- Swerve drive motors & encoders ----
    // Each corner has 3 devices: Drive TalonFX, Steer TalonFX, CANcoder
    public static final int FRONT_LEFT_DRIVE    = 1;
    public static final int FRONT_LEFT_STEER    = 2;
    public static final int FRONT_LEFT_CANCODER = 3;

    public static final int FRONT_RIGHT_DRIVE    = 4;
    public static final int FRONT_RIGHT_STEER    = 5;
    public static final int FRONT_RIGHT_CANCODER = 6;

    public static final int BACK_LEFT_DRIVE    = 7;
    public static final int BACK_LEFT_STEER    = 8;
    public static final int BACK_LEFT_CANCODER = 9;


    public static final int BACK_RIGHT_DRIVE    = 10;
    public static final int BACK_RIGHT_STEER    = 11;
    public static final int BACK_RIGHT_CANCODER = 12;

}
