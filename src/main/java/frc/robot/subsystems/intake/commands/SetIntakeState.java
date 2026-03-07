package frc.robot.subsystems.intake.commands;

import java.util.function.BooleanSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.intake.Intake;

public class SetIntakeState extends Command {

    private final Intake intake;
    private final BooleanSupplier deployed;

    public SetIntakeState(Intake intake, BooleanSupplier deployed) {
        this.intake = intake;
        this.deployed = deployed;
        addRequirements(intake);
    }

    @Override
    public void initialize() {
        intake.setDeployed(deployed.getAsBoolean());
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
