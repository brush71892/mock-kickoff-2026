package frc.robot.subsystems.climber;

import edu.wpi.first.math.geometry.Rotation2d;

public interface ClimberIO{

    public static class ClimberIOInputs {
        public boolean connected = false;
    }

    public default void updateInputs(ClimberIOInputs inputs) {}

    public default void reset() {}

    public default double getPosition() {
        return 0.0;
    }

    public default void setPosition(double position) {}
}