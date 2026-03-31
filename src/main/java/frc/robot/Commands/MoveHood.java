package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj.Timer;
import frc.robot.Constants;
import frc.robot.subsystems.Intake;
import frc.robot.subsystems.Feeder;
import frc.robot.subsystems.Hood;
import frc.robot.subsystems.Hopper;
import frc.robot.subsystems.Shooter;

public class MoveHood extends Command{

    private final Hood hood;
    private double distance;
    
    public MoveHood(Hood hood, double distance)
    {
        this.hood = hood;
        this.distance = distance;
        addRequirements(this.hood);
    }

    @Override
    public void initialize() {

    }

    @Override
    public void execute() {
        hood.setPosition(distance);

    }

    @Override
    public void end(boolean interrupted) {
    
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}

