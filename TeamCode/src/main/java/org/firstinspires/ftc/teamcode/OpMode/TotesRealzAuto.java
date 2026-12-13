package org.firstinspires.ftc.teamcode.OpMode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Subsystems.DriveChain;

@Autonomous(name = "TotesRealzAuto")
public class TotesRealzAuto extends OpMode {

    private DriveChain driveChain;
    private ElapsedTime runtime;

    @Override
    public void init() {
        driveChain = new DriveChain();
        driveChain.init(hardwareMap);
        runtime = new ElapsedTime();
    }

    @Override
    public void start() {
        runtime.reset();
    }

    @Override
    public void loop() {
        if (runtime.seconds() < 1.5) {
            driveChain.drive(0, 0.5, 0);
        } else {
            driveChain.drive(0, 0, 0);
        }

        telemetry.addData("Runtime", runtime.seconds());
        telemetry.update();
    }
}