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
    private TalonFX extendMotor;

    private TalonFXConfiguration pivotConfig;
    private TalonFXConfiguration extendConfig;

    private final VelocityVoltage pivotRequest = new VelocityVoltage(0);
    private final VelocityVoltage extendRequest = new VelocityVoltage(0);

    public ClimberIOTalonFX(int pivotMotorID, int extendMotorID) {
        
        pivotMotor = new TalonFX(pivotMotorID);
        extendMotor = new TalonFX(extendMotorID);

        pivotConfig = new TalonFXConfiguration();
        extendConfig = new TalonFXConfiguration();

        pivotConfig.Slot0.kA = 0.0;
        pivotConfig.Slot0.kD = 0.0;
        pivotConfig.Slot0.kG = 0.0;
        pivotConfig.Slot0.kI = 0.0;
        pivotConfig.Slot0.kP = 0.0;
        pivotConfig.Slot0.kS = 0.0;
        pivotConfig.Slot0.kV = 0.0;

        extendConfig.Slot0.kA = 0.0;
        extendConfig.Slot0.kD = 0.0;
        extendConfig.Slot0.kG = 0.0;
        extendConfig.Slot0.kI = 0.0;
        extendConfig.Slot0.kP = 0.0;
        extendConfig.Slot0.kS = 0.0;
        extendConfig.Slot0.kV = 0.0;

        pivotMotor.getConfigurator().apply(pivotConfig);
        extendMotor.getConfigurator().apply(extendConfig);
    }

    @Override
    public void updateInputs(ClimberIOInputs inputs) {
        var pivotVelocity = pivotMotor.getVelocity().refresh();
        var pivotPosition = pivotMotor.getPosition().refresh();
        var pivotVoltage = pivotMotor.getMotorVoltage().refresh();
        var pivotCurrent = pivotMotor.getStatorCurrent().refresh();

        var extendVelocity = extendMotor.getVelocity().refresh();
        var extendPosition = extendMotor.getPosition().refresh();
        var extendVoltage = pivotMotor.getMotorVoltage().refresh();
        var extendCurrent = pivotMotor.getStatorCurrent().refresh();

        inputs.pivotVelocityRadPerSec = pivotVelocity.getValueAsDouble()
            * (2.0 * Math.PI * ClimberConstants.kRadiusMeters) / ClimberConstants.kPivotGearRatio;
        inputs.pivotPosition = pivotPosition.getValueAsDouble() 
            * (2.0 * Math.PI * ClimberConstants.kRadiusMeters) / ClimberConstants.kPivotGearRatio;

        inputs.extendVelocityRadPerSec = extendVelocity.getValueAsDouble()
            * (2.0 * Math.PI * ClimberConstants.kRadiusMeters) / ClimberConstants.kExtendGearRatio;
        inputs.extendPosition = extendPosition.getValueAsDouble() 
            * (2.0 * Math.PI * ClimberConstants.kRadiusMeters) / ClimberConstants.kExtendGearRatio;
        
        inputs.pivotAppliedVolts = pivotVoltage.getValueAsDouble();
        inputs.extendAppliedVolts = extendVoltage.getValueAsDouble();
        
        // not sure if .getValueAsDouble() returns in amps
        inputs.pivotCurrentAmps = pivotCurrent.getValueAsDouble();
        inputs.extendCurrentAmps = extendCurrent.getValueAsDouble();
    }

    @Override
    public void setPivotVelocity(double output) {
        double rotationsPerSecond = output
            / (2.0 * Math.PI * ClimberConstants.kRadiusMeters );
        
        double motorRotationsPerSecond = rotationsPerSecond * ClimberConstants.kPivotGearRatio;

        pivotRequest.withVelocity(motorRotationsPerSecond);
        pivotMotor.setControl(pivotRequest);
    }

    @Override
    public void setExtendVelocity(double output) {
        double rotationsPerSecond = output
            / (2.0 * Math.PI * ClimberConstants.kRadiusMeters);

        double motorRotationsPerSecond = rotationsPerSecond * ClimberConstants.kExtendGearRatio;

        extendRequest.withVelocity(motorRotationsPerSecond);
        extendMotor.setControl(extendRequest);
    }

    @Override
    public void stop() {
        pivotMotor.stopMotor();
        extendMotor.stopMotor();
    }
}
