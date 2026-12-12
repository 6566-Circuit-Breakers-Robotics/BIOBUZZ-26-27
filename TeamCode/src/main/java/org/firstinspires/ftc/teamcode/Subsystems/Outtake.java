package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Outtake {

    DcMotor motor;

    double power = 1;

    public Outtake (HardwareMap hardwareMap) {
        motor = hardwareMap.get(DcMotor.class, "Outor");
    }

    public void outouton() {
        motor.setPower(power);
    }

    public void outoutoff(){
        motor.setPower(0);
    }

}
