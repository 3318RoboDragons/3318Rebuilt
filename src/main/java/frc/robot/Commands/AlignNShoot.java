package frc.robot.Commands;

import frc.robot.subsystems.Swerve;
import frc.robot.subsystems.Shooter;
import frc.robot.subsystems.Feeder;

//for when we get camera figured out
import org.photonvision.PhotonCamera;
import org.photonvision.targeting.PhotonPipelineResult;
import org.photonvision.targeting.PhotonTrackedTarget;

public class AlignNShoot {
    private final Swerve swerve;
    private final Shooter shooter;
    private final Feeder feeder;

    public AlignNShoot(Swerve swerve, Shooter shooter, Feeder feeder) {
        this.swerve = swerve;
        this.shooter = shooter;
        this.feeder = feeder;
    }
}
