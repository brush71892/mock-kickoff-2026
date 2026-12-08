package frc.robot.subsystems.climber;

import edu.wpi.first.math.geometry.Rotation2d;

public interface ClimberIO{

    public static class ClimberIOInputs {
        public boolean pivotConnected = false;
        public double pivotPosition = 0.0;
        public double pivotVelocityRadPerSec = 0.0;
        public double pivotAppliedVolts = 0.0;
        public double pivotCurrentAmps = 0.0;
        
        public boolean leftExtendConnected = false;
        public double leftExtendPosition = 0.0;
        public double leftExtendVelocityRadPerSec = 0.0;
        public double leftExtendAppliedVolts = 0.0;
        public double leftExtendCurrentAmps = 0.0;

        public boolean rightExtendConnected = false;
        public double rightExtendPosition = 0.0;
        public double rightExtendVelocityRadPerSec = 0.0;
        public double rightExtendAppliedVolts = 0.0;
        public double rightExtendCurrentAmps = 0.0;
    }

    public default void updateInputs(ClimberIOInputs inputs) {}

    public default void reset() {}

    public default double getPivotPosition() {
        return 0.0;
    }

    public default double getPivotVelocityRadPerSec() {
        return 0.0;
    }

    public default double getExtendPosition() {
        return 0.0;
    }

    public default double getExtendVelocityRadPerSec() {
        return 0.0;
    }

    public default void setPivotPosition(double position) {}

    public default void setPivotVelocity(double outputMetersPerSecond) {}

    public default void setExtendPosition(double position) {}

    public default void setExtendVelocity(double outputMetersPerSecond) {}

    public default void stop() {}
}