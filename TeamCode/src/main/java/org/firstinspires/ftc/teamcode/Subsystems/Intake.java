package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    DcMotor motor;
    //double power = 1;
    public Intake(HardwareMap hardwareMap) {
        motor = hardwareMap.get(DcMotor.class, "Intor");
    }
    public void inIn(double power) {
        motor.setPower(power);
    }

    public void inNo(double power){ motor.setPower(power);}
    public void inOut(double power) {
        motor.setPower(-power);
    }
}
