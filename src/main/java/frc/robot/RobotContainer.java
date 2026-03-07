// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.PneumaticHub;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

import frc.robot.subsystems.drive.Drive;
import frc.robot.subsystems.drive.DrivetrainIOReal;
import frc.robot.subsystems.intake.Intake;
import frc.robot.subsystems.indexer.Indexer;
import frc.robot.subsystems.shooter.Shooter;
import frc.robot.subsystems.hood.HoodState;

import frc.robot.subsystems.shooter.commands.RunFeed;
import frc.robot.subsystems.shooter.commands.RunLaunch;
import frc.robot.subsystems.intake.commands.RunIntake;
import frc.robot.subsystems.intake.commands.SetIntakeState;
import frc.robot.subsystems.indexer.commands.RunIndexer;

import static frc.robot.subsystems.drive.DriveConstants.*;

public class RobotContainer {

  private final Drive drive = new Drive(new DrivetrainIOReal(FrontLeftID, FrontRightID, BackLeftID, BackRightID));
  private final Shooter shooter;
  private final Intake intake;
  private final Indexer indexer;

  private final CommandXboxController controller = new CommandXboxController(0);

  private final PneumaticHub hub = new PneumaticHub(31);

  public RobotContainer(boolean isReal) {
    shooter = new Shooter(hub);
    intake = new Intake(hub);
    indexer = new Indexer();

    configureBindings();
  }

  private void configureBindings() {
    drive.setDefaultCommand(
      drive.arcadeDrive(
        () -> -controller.getLeftY(),
        () -> controller.getRightX()
      )
    );

    controller.x().whileTrue(new RunIntake(intake, 1.0));
    controller.leftBumper().whileTrue(new RunIntake(intake, -1.0));
    controller.b().onTrue(new SetIntakeState(intake, () -> !intake.isDeployed()));

    controller.rightTrigger(0.5).whileTrue(new RunFeed(shooter, 1.0));
    controller.y().toggleOnTrue(new RunLaunch(shooter, 1.0));
    controller.povUp().toggleOnTrue(new HoodState(shooter));

    controller.leftTrigger(0.5).whileTrue(new RunIndexer(indexer, 1.0));
    controller.leftStick().whileTrue(new RunIndexer(indexer, -1.0));
  }

  public Command getAutonomousCommand() {
    return Commands.none();
  }
}