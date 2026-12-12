package org.firstinspires.ftc.teamcode.Subsystems;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Transfer {


    DcMotor motor;
    double power = 1;
    public Transfer(HardwareMap hardwareMap) {
        motor = hardwareMap.get(DcMotor.class, "Transtor");
    }
    public void transOn(double power) {
        motor.setPower(power);
    }

    public void tranSlow() {
        motor.setPower(power/10);
    }
    public void transOff() {
        motor.setPower(0);
    }

}
