package frc.robot.Shooter;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.simulation.FlywheelSim;

public class ShooterIOSim implements ShooterIO{

    private final FlywheelSim sim;
    private final PIDController controller;
    public boolean isPID;
    public double volts;
    public double setpoint;

    public ShooterIOSim() {

        sim = new FlywheelSim(LinearSystemId.createFlywheelSystem(DCMotor.getKrakenX60Foc(1), 0.01, 1), DCMotor.getKrakenX60Foc(1), null);
        controller = new PIDController(ShooterConstants.kP, ShooterConstants.kI, ShooterConstants.kD);
        
    }

    @Override
    public void UpdateInputs(ShooterIOInputs inputs) {

        if (isPID) {

            volts = controller.calculate(sim.getAngularVelocityRPM());
            sim.setInputVoltage(volts);

        }
        else {

            sim.setInputVoltage(volts);

        }
        inputs.Voltage = volts;
        inputs.velocity = sim.getAngularVelocityRPM();
        inputs.setpoint = controller.getSetpoint();


    }
    
    @Override
    public void SetVelocity(double velocity) {

        this.isPID = true;
        this.setpoint = velocity;


    }

    @Override
    public void SetVoltage(double volts) {

        isPID = false;
        this.volts = volts;

    }
}
