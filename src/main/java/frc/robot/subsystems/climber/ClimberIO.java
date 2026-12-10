package frc.robot.subsystems.climber;

import edu.wpi.first.math.geometry.Rotation2d;

public interface ClimberIO{

    public static class ClimberIOInputs {
        public boolean pivotConnected = false;
        public double pivotPosition = 0.0;
        public double pivotVelocityRadPerSec = 0.0;
        public double pivotAppliedVolts = 0.0;
        public double pivotCurrentAmps = 0.0;
        
        public boolean extendConnected = false;
        public double extendPosition = 0.0;
        public double extendVelocityRadPerSec = 0.0;
        public double extendAppliedVolts = 0.0;
        public double extendCurrentAmps = 0.0;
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

    public default void setPivotVelocity(double output) {}

    public default void setExtendPosition(double position) {}

    public default void setExtendVelocity(double output) {}

    public default void stop() {}
}