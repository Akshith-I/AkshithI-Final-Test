package frc.robot.Shooter;

import com.ctre.phoenix6.configs.TalonFXConfigurator;
import com.ctre.phoenix6.hardware.TalonFX;

public class ShooterIOReal implements ShooterIO{
    
    TalonFX shooter;
    TalonFXConfigurator config;

    public ShooterIOReal() {

        shooter = new TalonFX(1);
        config = new TalonFXConfigurator(null);
        

    }

}
