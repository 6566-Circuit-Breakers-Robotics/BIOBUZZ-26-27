package org.firstinspires.ftc.teamcode.OpMode;

import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.Subsystems.DriveChain;
import org.firstinspires.ftc.teamcode.Subsystems.Outtake;
import org.firstinspires.ftc.teamcode.Subsystems.Timer;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;
import org.firstinspires.ftc.teamcode.pedro.Constants;


@TeleOp(name = "tele1", group = "main")
public class TeleOp1 extends OpMode {

    DcMotor left_front;
    DcMotor left_back;
    DcMotor right_front;
    DcMotor right_back;

    Intake intake;
    Transfer transfer;
    Outtake outtake;

    Timer timer = new Timer();
    private DriveChain driveChain = new DriveChain();
    //private Follower follower;




    @Override
    public void init() {
        //follower = Constants.create(hardwareMap);


        driveChain.init(hardwareMap);

        intake = new Intake(hardwareMap);
        transfer = new Transfer(hardwareMap);
        outtake = new Outtake(hardwareMap);

        telemetry.addData("timer", timer.getTimeSeconds());
        telemetry.addData("OUTSPED", outtake.outpower);

        outtake.outouton();


    }



    @Override
    public void loop() {
        double ver = gamepad1.left_stick_y;
        double hor = -gamepad1.left_stick_x;
        double rot = -gamepad1.right_stick_x;
        //follower.manual(forward, lateral, turn);
        //follower.update();
        driveChain.drive(ver, hor, rot);
        outtake.outouton();

        if(gamepad1.right_trigger > 0.2) {
            intake.inIn(-gamepad1.right_trigger);
        } else {
            intake.inNo(0);
        }


        if (gamepad1.left_trigger > 0.2) {
            transfer.transOn(1);
        } else {
            transfer.transOff();
        }

        if (gamepad1.dpad_up){
            outtake.outspedup();
        }
        if (gamepad1.dpad_down){
            outtake.outspeddown();
        }

        if(gamepad1.left_bumper) {
            intake.inOut(-1);
            //timer.reset();
            //transfer.transOn();
            //if(timer.getTimeSeconds() > 4.5) {
            //    transfer.tranSlow();
            //}
        }



        telemetry.update();
    }
}
