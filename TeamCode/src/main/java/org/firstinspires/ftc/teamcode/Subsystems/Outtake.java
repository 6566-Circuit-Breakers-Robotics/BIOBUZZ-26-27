package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Outtake {

    DcMotor motor;

    public double outpower = 0.85;

    public Outtake (HardwareMap hardwareMap) {
        motor = hardwareMap.get(DcMotor.class, "Outor");
    }

    public void outouton() {
        motor.setPower(outpower);
    }

    public void outspedup() {
        outpower = outpower+0.05;
        motor.setPower(outpower);
    }

    public void outspeddown() {
        outpower = outpower-0.05;
        motor.setPower(outpower);

    }


    public void outoutoff(){
        motor.setPower(0);
    }

}
