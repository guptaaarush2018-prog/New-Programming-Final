package frc.robot.subsystems.intake.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.intake.Intake;

public class SetIntakeState extends Command {

    private final Intake intake;
    private final boolean deployed;

    public SetIntakeState(Intake intake, boolean deployed) {
        this.intake = intake;
        this.deployed = deployed;
        addRequirements(intake);
    }

    @Override
    public void initialize() {
        intake.setDeployed(deployed);
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
