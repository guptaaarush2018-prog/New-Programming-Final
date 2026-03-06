package frc.robot.subsystems.indexer;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

import static frc.robot.IndexerConstants.*;

public class Indexer extends SubsystemBase {

    private final TalonSRX left = new TalonSRX(leftIndexerID);
    private final TalonSRX right = new TalonSRX(rightIndexerID);
    private final TalonSRX top = new TalonSRX(topRollerID);

    public Indexer() {

        left.configFactoryDefault();
        right.configFactoryDefault();
        top.configFactoryDefault();

        right.follow(left);
        top.follow(left);
    }

    public void run(double speed) {
        left.set(ControlMode.PercentOutput, speed);
    }

    public void stop() {
        left.set(ControlMode.PercentOutput, 0);
    }
    
}
