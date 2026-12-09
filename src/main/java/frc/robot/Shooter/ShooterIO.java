package frc.robot.Shooter;

import org.littletonrobotics.junction.AutoLog;

public interface ShooterIO {

    @AutoLog
    public class ShooterIOInputs {

        public double velocity = 0.0;
        public double position = 0.0;
        public double Current = 0.0;
        public double Voltage = 0.0;
        public double setpoint = 0.0;

    } 

    public default void UpdateInputs(ShooterIOInputs inputs) {}

    public default void SetVelocity(double velocity) {}

    public default void SetVoltage(double volts) {}
}
