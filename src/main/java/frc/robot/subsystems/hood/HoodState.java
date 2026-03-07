package frc.robot.subsystems.hood;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.shooter.Shooter;

public class HoodState extends Command {

    private final Shooter shooter;

    public HoodState(Shooter shooter) {
        this.shooter = shooter;
        addRequirements(shooter);
    }

    @Override
    public void initialize() {
        shooter.setHood(!shooter.getHood());
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
