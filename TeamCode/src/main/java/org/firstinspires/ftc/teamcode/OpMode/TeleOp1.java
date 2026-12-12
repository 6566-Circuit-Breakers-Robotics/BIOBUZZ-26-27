package org.firstinspires.ftc.teamcode.OpMode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Subsystems.Outtake;
import org.firstinspires.ftc.teamcode.Util.Timer;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;


@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "tele1", group = "main")
public class TeleOp1 extends OpMode {
    Intake intake;
    Transfer transfer;
    Outtake outtake;

    Timer timer = new Timer();


    @Override
    public void init() {
        intake = new Intake(hardwareMap);
        transfer = new Transfer(hardwareMap);
        outtake = new Outtake(hardwareMap);

        telemetry.addData("timer", timer.getTimeSeconds());

        outtake.outouton();
        transfer.tranSlow();

    }


    @Override
    public void loop() {
        if(gamepad1.right_trigger > 0.2) {
            intake.inIn(gamepad1.right_trigger);
        } else if (gamepad1.left_trigger > 0.1) {
            transfer.transOn(gamepad1.left_trigger);
        }



        if(gamepad1.left_bumper) {
            intake.inOut(1);
            //timer.reset();
            //transfer.transOn();
            //if(timer.getTimeSeconds() > 4.5) {
            //    transfer.tranSlow();
            //}
        }
        telemetry.update();
    }
}
