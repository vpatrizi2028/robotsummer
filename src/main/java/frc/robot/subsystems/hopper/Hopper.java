package frc.robot.subsystems.hopper;

import org.wpilib.command2.Command;
import org.wpilib.command2.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class Hopper extends SubsystemBase {
    private final HopperIO io;
    private final HopperIOInputsAutoLogged inputs = new HopperIOInputsAutoLogged();

    public Hopper() {
        io = new HopperIOTalonFX();
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        Logger.processInputs("Hopper", inputs);
    }

    public void runPercentOutput(double setpointPercent) {
        io.runPercentOutput(setpointPercent);
    }

    public Command intakeCommand() {
        return run(() -> runPercentOutput(1)).finallyDo(() -> runPercentOutput(0));
    }
    
}
