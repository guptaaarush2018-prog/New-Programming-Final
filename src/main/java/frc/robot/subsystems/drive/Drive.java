package frc.robot.subsystems.drive;

import java.util.function.DoubleSupplier;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.filter.SlewRateLimiter;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Drive extends SubsystemBase {

    private DrivetrainIO io;

    private final SlewRateLimiter speedLimiter = new SlewRateLimiter(3);
    private final SlewRateLimiter rotLimiter = new SlewRateLimiter(3);

    public Drive(DrivetrainIO io) {
        this.io = io;
    }

    public Command arcadeDrive(DoubleSupplier speed, DoubleSupplier rotation) {
        return run(() -> {
            double s = MathUtil.applyDeadband(speedLimiter.calculate(speed.getAsDouble()), 0.2);
            double r = MathUtil.applyDeadband(rotLimiter.calculate(rotation.getAsDouble()), 0.2);
            double left = s + r;
            double right = s - r;
            double maxMagnitude = Math.max(1.0, Math.max(Math.abs(left), Math.abs(right)));
            io.arcadeDrive(left / maxMagnitude, right / maxMagnitude);
        });
    }
}
