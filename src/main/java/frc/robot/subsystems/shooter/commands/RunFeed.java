package frc.robot.subsystems.shooter.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.shooter.Shooter;

public class RunFeed extends Command {

    private final Shooter shooter;
    private final double speed;

    public RunFeed(Shooter shooter, double speed) {
        this.shooter = shooter;
        this.speed = speed;
        addRequirements(shooter);
    }

    @Override
    public void initialize() {
        shooter.runFeeder(speed);
    }

    @Override
    public void end(boolean interrupted) {
        shooter.stopFeeder();
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
