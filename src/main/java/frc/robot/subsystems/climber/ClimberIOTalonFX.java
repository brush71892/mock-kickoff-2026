package frc.robot.subsystems.climber;

import frc.robot.subsystems.climber.ClimberIO.ClimberIOInputs;
import frc.robot.subsystems.climber.ClimberConstants;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.configs.CANcoderConfiguration;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class ClimberIOTalonFX implements ClimberIO{
    
    private TalonFX pivotMotor;
    private TalonFX leftExtendMotor;
    private TalonFX rightExtendMotor;

    private TalonFXConfiguration pivotConfig;
    private TalonFXConfiguration leftExtendConfig;
    private TalonFXConfiguration rightExtendConfig;

    private final VelocityVoltage pivotRequest = new VelocityVoltage(0);
    private final VelocityVoltage extendRequest = new VelocityVoltage(0);

    public ClimberIOTalonFX(int pivotMotorID, int leftExtendMotorID, int rightExtendMotorID) {
        
        pivotMotor = new TalonFX(pivotMotorID);
        leftExtendMotor = new TalonFX(leftExtendMotorID);
        rightExtendMotor = new TalonFX(rightExtendMotorID);

        pivotConfig = new TalonFXConfiguration();
        leftExtendConfig = new TalonFXConfiguration();
        rightExtendConfig = new TalonFXConfiguration();

        pivotConfig.Slot0.kA = 0.0;
        pivotConfig.Slot0.kD = 0.0;
        pivotConfig.Slot0.kG = 0.0;
        pivotConfig.Slot0.kI = 0.0;
        pivotConfig.Slot0.kP = 0.0;
        pivotConfig.Slot0.kS = 0.0;
        pivotConfig.Slot0.kV = 0.0;

        leftExtendConfig.Slot0.kA = 0.0;
        leftExtendConfig.Slot0.kD = 0.0;
        leftExtendConfig.Slot0.kG = 0.0;
        leftExtendConfig.Slot0.kI = 0.0;
        leftExtendConfig.Slot0.kP = 0.0;
        leftExtendConfig.Slot0.kS = 0.0;
        leftExtendConfig.Slot0.kV = 0.0;

        rightExtendConfig.Slot0.kA = 0.0;
        rightExtendConfig.Slot0.kD = 0.0;
        rightExtendConfig.Slot0.kG = 0.0;
        rightExtendConfig.Slot0.kI = 0.0;
        rightExtendConfig.Slot0.kP = 0.0;
        rightExtendConfig.Slot0.kS = 0.0;
        rightExtendConfig.Slot0.kV = 0.0;

        pivotMotor.getConfigurator().apply(pivotConfig);
        leftExtendMotor.getConfigurator().apply(leftExtendConfig);
        rightExtendMotor.getConfigurator().apply(rightExtendConfig);
    }

    @Override
    public void updateInputs(ClimberIOInputs inputs) {
        var pivotVelocity = pivotMotor.getVelocity().refresh();
        var pivotPosition = pivotMotor.getPosition().refresh();
        var pivotVoltage = pivotMotor.getMotorVoltage().refresh();
        var pivotCurrent = pivotMotor.getStatorCurrent().refresh();

        var leftExtendVelocity = leftExtendMotor.getVelocity().refresh();
        var leftExtendPosition = leftExtendMotor.getPosition().refresh();
        var leftExtendVoltage = pivotMotor.getMotorVoltage().refresh();
        var leftExtendCurrent = pivotMotor.getStatorCurrent().refresh();

        var rightExtendVelocity = leftExtendMotor.getVelocity().refresh();
        var rightExtendPosition = rightExtendMotor.getPosition().refresh();
        var rightExtendVoltage = pivotMotor.getMotorVoltage().refresh();
        var rightExtendCurrent = pivotMotor.getStatorCurrent().refresh();

        inputs.pivotVelocityRadPerSec = pivotVelocity.getValueAsDouble()
            * (2.0 * Math.PI * 0.0 /* ClimberConstants.kRadiusMeters */) / 1.0 /* ClimberConstants.kPivotGearRatio */;
        inputs.pivotPosition = pivotPosition.getValueAsDouble() 
            * (2.0 * Math.PI * 0.0 /* ClimberConstants.kRadiusMeters */) / 1.0 /* ClimberConstants.kPivotGearRatio */;

        inputs.leftExtendVelocityRadPerSec = leftExtendVelocity.getValueAsDouble()
            * (2.0 * Math.PI * 0.0 /* ClimberConstants.kRadiusMeters */) / 1.0 /* ClimberConstants.kExtendGearRatio */;
        inputs.leftExtendPosition = leftExtendPosition.getValueAsDouble() 
            * (2.0 * Math.PI * 0.0 /* ClimberConstants.kRadiusMeters */) / 1.0 /* ClimberConstants.kExtendGearRatio */;

        inputs.rightExtendVelocityRadPerSec = rightExtendVelocity.getValueAsDouble()
            * (2.0 * Math.PI * 0.0 /* ClimberConstants.kRadiusMeters */) / 1.0 /* ClimberConstants.kExtendGearRatio */;
        inputs.rightExtendPosition = rightExtendPosition.getValueAsDouble() 
            * (2.0 * Math.PI * 0.0 /* ClimberConstants.kRadiusMeters */) / 1.0 /* ClimberConstants.kExtendGearRatio */;
        
        inputs.pivotAppliedVolts = pivotVoltage.getValueAsDouble();
        inputs.leftExtendAppliedVolts = leftExtendVoltage.getValueAsDouble();
        inputs.rightExtendAppliedVolts = rightExtendVoltage.getValueAsDouble();
        
        // not sure if .getValueAsDouble() returns in amps
        inputs.pivotCurrentAmps = pivotCurrent.getValueAsDouble();
        inputs.leftExtendCurrentAmps = leftExtendCurrent.getValueAsDouble();
        inputs.rightExtendCurrentAmps = rightExtendCurrent.getValueAsDouble();
    }

    @Override
    public void setPivotVelocity(double outputMetersPerSecond) {
        double rotationsPerSecond = outputMetersPerSecond 
            / (2.0 * Math.PI * 0.0 /* ClimberConstants.kRadiusMeters */);
        
        double motorRotationsPerSecond = rotationsPerSecond * 0.0 /* ClimberConstants.kPivotGearRatio */;

        pivotRequest.withVelocity(motorRotationsPerSecond);
        pivotMotor.setControl(pivotRequest);
    }

    @Override
    public void setExtendVelocity(double outputMetersPerSecond) {
        double rotationsPerSecond = outputMetersPerSecond 
            / (2.0 * Math.PI * 0.0 /* ClimberConstants.kRadiusMeters */);

        double motorRotationsPerSecond = rotationsPerSecond * 0.0 /* ClimberConstants.kPivotGearRatio */;

        extendRequest.withVelocity(motorRotationsPerSecond);
        leftExtendMotor.setControl(extendRequest);
        rightExtendMotor.setControl(extendRequest);
    }

    @Override
    public void stop() {
        pivotMotor.stopMotor();
        leftExtendMotor.stopMotor();
        rightExtendMotor.stopMotor();
    }
}
