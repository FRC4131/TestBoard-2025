// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.DriveBase;
import frc.robot.subsystems.ExampleSubsystem;

import java.lang.ModuleLayer.Controller;

import edu.wpi.first.wpilibj2.command.Command;

/** An example command that uses an example subsystem. */
public class DriveTeleop extends Command {
  @SuppressWarnings({"PMD.UnusedPrivateField", "PMD.SingularField"})
  private DriveBase m_DriveBase;
  private double m_throttle;

  public DriveTeleop(DriveBase driveBase, double throttle) {
    //TODO Auto-generated constructor stub

    m_DriveBase = driveBase;
    m_throttle = throttle;

    execute();
    
    addRequirements(driveBase);
  }

  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   
  public void DriveTeleop(DriveBase driveBase, double throttle) {
    m_DriveBase = driveBase;
    m_throttle = throttle;

    execute();
    
    addRequirements(driveBase);
  }
  */

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {

  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {

    DriveBase.drive(m_throttle);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
