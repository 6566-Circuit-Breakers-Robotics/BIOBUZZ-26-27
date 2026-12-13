package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class DriveChain {
    private DcMotor left_front, left_back, right_front, right_back;

    public void init(HardwareMap hwMap) {


        left_front = hwMap.get(DcMotor.class, "left_front");
        left_back = hwMap.get(DcMotor.class, "left_back");
        right_front = hwMap.get(DcMotor.class, "right_front");
        right_back = hwMap.get(DcMotor.class, "right_back");

        left_front.setDirection(DcMotorSimple.Direction.REVERSE);
        left_back.setDirection(DcMotorSimple.Direction.REVERSE);

        left_front.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        left_back.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        right_front.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        right_back.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

    }
    public void drive(double ver, double hor, double rot) {
        double FLpower = ver + hor + rot;
        double BLpower = ver - hor + rot;
        double FRpower = ver - hor - rot;
        double BRpower = ver + hor - rot;

        double mp = 1.0;

        mp = Math.max(mp, Math.abs(FLpower));
        mp = Math.max(mp, Math.abs(BLpower));
        mp = Math.max(mp, Math.abs(FRpower));
        mp = Math.max(mp, Math.abs(BRpower));

        left_front.setPower(FLpower/mp);
        left_back.setPower(BLpower/mp);
        right_front.setPower(FRpower/mp);
        right_back.setPower(BRpower/mp);


    }
}