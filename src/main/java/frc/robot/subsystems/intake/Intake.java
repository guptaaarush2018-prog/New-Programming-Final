package frc.robot.subsystems.intake;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj.PneumaticHub;
import edu.wpi.first.wpilibj.Solenoid;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import static frc.robot.subsystems.intake.IntakeConstants.*;

public class Intake extends SubsystemBase {
    
    private final TalonSRX roller = new TalonSRX(frontRollerID);
    private final Solenoid intakeSolenoid;

    public Intake(PneumaticHub hub) {

        roller.configFactoryDefault();
        intakeSolenoid = hub.makeSolenoid(feederSolenoid);
    }

    public void run(double speed) {
        roller.set(ControlMode.PercentOutput, speed);
    }

    public void stop () {
        roller.set(ControlMode.PercentOutput, 0);
    }

    public void setDeployed(boolean state) {
        intakeSolenoid.set(state);
    }

    public boolean isDeployed() {
        return intakeSolenoid.get();
    }
}
