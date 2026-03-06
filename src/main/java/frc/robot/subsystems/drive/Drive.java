package frc.robot.subsystems.drive;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Drive extends SubsystemBase {

    private DrivetrainIO io;

    public Drive(DrivetrainIO io) {
        this.io = io;
    }

    public Command arcadeDrive(DoubleSupplier speed, DoubleSupplier rotation) {
        return run(() -> {
            double s = speed.getAsDouble();
            double r = rotation.getAsDouble();
            double left = s + r;
            double right = s - r;
            io.arcadeDrive(left, right);
        });
    }
}
