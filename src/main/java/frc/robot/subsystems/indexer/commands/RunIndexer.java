package frc.robot.subsystems.indexer.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.indexer.Indexer;

public class RunIndexer extends Command {

    private final Indexer indexer;
    private final double speed;

    public RunIndexer(Indexer indexer, double speed) {
        this.indexer = indexer;
        this.speed = speed;
        addRequirements(indexer);
    }

    @Override
    public void initialize() {
        indexer.run(speed);
    }

    @Override
    public void end(boolean interrupted) {
        indexer.stop();
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
