package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj.Timer;
import frc.robot.Constants;
import frc.robot.subsystems.Intake;
import frc.robot.subsystems.Feeder;
import frc.robot.subsystems.Hood;
import frc.robot.subsystems.Hopper;
import frc.robot.subsystems.Shooter;

public class ManualHood extends Command{
    private final Hood hood;
    private double absPos;

    public ManualHood(Hood hood, double pos) {
        this.hood = hood;
        this.absPos = Math.abs(pos);
        addRequirements(hood);
    }

    @Override
    public void execute()
    {
        hood.setPosition(absPos);
    }

    @Override
    public void end(boolean interrupted) {

    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
