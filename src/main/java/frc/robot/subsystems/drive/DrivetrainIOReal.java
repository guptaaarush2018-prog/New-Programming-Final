package frc.robot.subsystems.drive;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

public class DrivetrainIOReal implements DrivetrainIO{

    private final SparkMax frontLeft;
    private final SparkMax backLeft;
    private final SparkMax frontRight;
    private final SparkMax backRight;

    public DrivetrainIOReal(int fl, int fr, int bl, int br) {
        frontLeft = new SparkMax(fl, MotorType.kBrushless);
        backLeft = new SparkMax(bl, MotorType.kBrushless);
        frontRight = new SparkMax(fr, MotorType.kBrushless);
        backRight = new SparkMax(br, MotorType.kBrushless);

        SparkMaxConfig frontRightConfig = new SparkMaxConfig();
        frontRightConfig.inverted(true);
        frontRight.configure(frontRightConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

        SparkMaxConfig frontLeftConfig = new SparkMaxConfig();
        frontLeftConfig.inverted(true);
        frontLeft.configure(frontLeftConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

        SparkMaxConfig backLeftConfig = new SparkMaxConfig();
        backLeftConfig.follow(frontLeft);
        backLeft.configure(backLeftConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

        SparkMaxConfig backRightConfig = new SparkMaxConfig();
        backRightConfig.follow(frontRight);
        backRight.configure(backRightConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    }

    @Override
    public void arcadeDrive(double left, double right) {
        frontLeft.set(left);
        frontRight.set(right);
    }
}
