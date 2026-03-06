package frc.robot.subsystems.shooter;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.signals.MotorAlignmentValue;



import edu.wpi.first.wpilibj.PneumaticHub;
import edu.wpi.first.wpilibj.Solenoid;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import static frc.robot.subsystems.shooter.ShooterConstants.*;

public class Shooter extends SubsystemBase {

    private final TalonFX leftLaunch = new TalonFX(leftLauncherID);
    private final TalonFX rightLaunch = new TalonFX(rightLauncherID);
    private final TalonSRX feeder = new TalonSRX(feedRollerID);

    private final Solenoid hood;

    public Shooter(PneumaticHub hub) {
        hood = hub.makeSolenoid(solenoidID);
        rightLaunch.setControl(new Follower(leftLaunch.getDeviceID(), MotorAlignmentValue.Opposed));
    }

    public void runLauncher(double speed) {
        leftLaunch.set(speed);
    }

    public void runFeeder(double speed) {
        feeder.set(ControlMode.PercentOutput, speed);
    }

    public void stopLauncher() {
        leftLaunch.set(0);
    }

    public void stopFeeder() {
        feeder.set(ControlMode.PercentOutput, 0);
    }

    public void setHood(boolean state) {
        hood.set(state);
    }

    public boolean getHood() {
        return hood.get();
    }
}
