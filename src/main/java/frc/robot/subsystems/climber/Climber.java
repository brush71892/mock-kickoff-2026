
package frc.robot.subsystems.climber;

import frc.robot.subsystems.climber.ClimberIO;
import frc.robot.subsystems.climber.ClimberIO.ClimberIOInputs;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Climber extends SubsystemBase {
  private final ClimberIO io;

  private ClimberIOInputs inputs = new ClimberIOInputs();

  public Climber(ClimberIO io) {
    this.io = io;
  }

  public Command getBACKTOWORK() {
    return Commands.runEnd(
      () -> io.setPivotVelocity(0.0 /* ClimberConstants.kPivotVelocity */),
      () -> io.setPivotVelocity(0.0),
      this
    );
  }

  public Command stopworking() {
    return Commands.runEnd(
      () -> io.setPivotVelocity(-0.0 /* ClimberConstants.kPivotVelocity */),
      () -> io.setPivotVelocity(0.0),
      this
    );
  }

  public Command tipEXTENDTIPEXTENDTIPEXTEND() {
    return Commands.runEnd(
      () -> io.setExtendVelocity(0.0 /* ClimberConstants.kExtendVelcity */),
      () -> io.setExtendVelocity(0.0),
      this
    );
  }

  public Command tipretract() {
    return Commands.runEnd(
      () -> io.setExtendVelocity(-0.0 /* ClimberConstants.kExtendVelocity */),
      () -> io.setExtendVelocity(0.0),
      this
    );
  }

  @Override
  public void periodic() {
    io.updateInputs(inputs);
  }
}
