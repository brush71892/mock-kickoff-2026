package frc.robot.subsystems.climber;

import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;
import frc.robot.subsystems.climber.ClimberIO.ClimberIOInputs;

public class ClimberIOSim implements ClimberIO{

    private DCMotor pivotMotor = DCMotor.getKrakenX60(1);
    private DCMotor extendMotor = DCMotor.getKrakenX60(1);

    private DCMotorSim pivotSim;
    private DCMotorSim extendSim;

    private double pivotAppliedVolts = 0.0;
    private double extendAppliedVolts = 0.0;
    
    public ClimberIOSim() {
        pivotSim = new DCMotorSim(
            LinearSystemId.createDCMotorSystem(pivotMotor, 0.025, ClimberConstants.kPivotGearRatio), pivotMotor
        );
        extendSim = new DCMotorSim(
            LinearSystemId.createDCMotorSystem(extendMotor, 0.025, ClimberConstants.kExtendGearRatio), extendMotor
        );
    }

    @Override
    public void updateInputs(ClimberIOInputs inputs) {
        pivotAppliedVolts = inputs.pivotAppliedVolts;
        extendAppliedVolts = inputs.extendAppliedVolts;

        pivotSim.setInputVoltage(pivotAppliedVolts);
        pivotSim.update(0.02);
        extendSim.setInputVoltage(extendAppliedVolts);
        extendSim.update(0.02);

        inputs.pivotPosition = Units.rotationsToRadians(pivotSim.getAngularPositionRotations());
        inputs.extendPosition = Units.rotationsToRadians(extendSim.getAngularPositionRotations());

        inputs.pivotVelocityRadPerSec = Units.rotationsToRadians(pivotSim.getAngularVelocityRPM());
        inputs.extendVelocityRadPerSec = Units.rotationsToRadians(extendSim.getAngularVelocityRPM());

        inputs.pivotAppliedVolts = pivotAppliedVolts;
        inputs.extendAppliedVolts = extendAppliedVolts;
    }

    @Override
    public void setPivotVelocity(double output) {
        pivotAppliedVolts = output;
    }

    @Override
    public void setExtendVelocity(double output) {
        extendAppliedVolts = output;
    } 
}
