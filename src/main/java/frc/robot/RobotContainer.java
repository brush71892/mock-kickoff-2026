// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.ClimberConstants;
import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.Autos;
import frc.robot.commands.ExampleCommand;
import frc.robot.subsystems.ExampleSubsystem;
import frc.robot.subsystems.climber.Climber;
import frc.robot.subsystems.climber.ClimberIO;
import frc.robot.subsystems.climber.ClimberIOTalonFX;
import frc.robot.subsystems.climber.ClimberIOSim;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

public class RobotContainer {

  private final ExampleSubsystem m_exampleSubsystem = new ExampleSubsystem();
  private final Climber climber;

  private final CommandXboxController driverController = new CommandXboxController(OperatorConstants.kDriverControllerPort);

  public RobotContainer() {

    if (OperatorConstants.kCurrentMode == "REAL") {
      climber = new Climber(new ClimberIOTalonFX(ClimberConstants.kPivotMotorID,ClimberConstants.kExtendMotorID));
    }
    else {
      climber = new Climber(new ClimberIOSim());
    }
    

    configureBindings();
  }

  private void configureBindings() {
    driverController.x().onTrue(climber.getBACKTOWORK());
    driverController.a().onTrue(climber.stopworking());
    driverController.b().onTrue(climber.tipEXTENDTIPEXTENDTIPEXTEND());
    driverController.y().onTrue(climber.tipretract());
  }

  public Command getAutonomousCommand() {

    return Autos.exampleAuto(m_exampleSubsystem);
  }
}
