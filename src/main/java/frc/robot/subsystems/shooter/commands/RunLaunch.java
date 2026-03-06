package frc.robot.subsystems.shooter.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.shooter.Shooter;

public class RunLaunch extends Command {

    private final Shooter shooter;
    private final double speed;

    public RunLaunch(Shooter shooter, double speed) {
        this.shooter = shooter;
        this.speed = speed;
        addRequirements(shooter);
    }

    @Override
    public void initialize() {
        shooter.runLauncher(speed);
    }

    @Override
    public void end(boolean interrupted) {
        shooter.stopLauncher();
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
