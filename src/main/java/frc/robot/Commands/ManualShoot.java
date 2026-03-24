package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;

import frc.robot.subsystems.Intake;
import frc.robot.subsystems.Feeder;
import frc.robot.subsystems.Hopper;
import frc.robot.subsystems.Shooter;

public class ManualShoot extends Command{
    private final Intake intake;
    private final Hopper hopper;
    private final Feeder feeder;
    private final Shooter shooter;
    

    private Boolean shooterAtSpeed = false; //Is the shooter at the correct RPS

    public ManualShoot(Intake intake, Hopper hopper, Feeder feeder, Shooter shooter) {
        this.intake = intake;
        this.hopper = hopper;
        this.feeder = feeder;
        this.shooter = shooter;

        addRequirements(intake, hopper, feeder, shooter);
    }


    @Override
    public void execute() {
        if (!shooterAtSpeed) {
            shooter.setShooterSpeed(Constants.MANUAL_SHOOTER_SPEED);
            shooterAtSpeed = shooter.isAtSpeed(Constants.MANUAL_SHOOTER_SPEED);
        }

        else {
            shooter.setShooterSpeed(Constants.MANUAL_SHOOTER_SPEED);
            feeder.setFeederSpeed(Constants.FEED_POWER);
            hopper.setHopperSpeed(Constants.FEED_POWER);
            intake.setWheelSpeedPercentage(Constants.FEED_POWER);
        }
    }

    @Override
    public void end(boolean interrupted) {
        intake.stopWheel();
        shooter.stop();
        feeder.stop();
        hopper.stop();
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
