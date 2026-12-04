package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;



/**
 * Public DriveTrain Code for VL-Core
 *
 * @author Ethan Duggan ethan.c.duggan@gmail.com
 */


@TeleOp(name="Drive", group="Linear Opmode")
public class Drive extends LinearOpMode {

    private DcMotor FrontLeft  = null;
    private DcMotor FrontRight = null;
    private DcMotor BackLeft   = null;
    private DcMotor BackRight  = null;




    private VoltageSensor batteryVoltageSensor = null;

    private ElapsedTime runtime = new ElapsedTime();



    @Override
    public void runOpMode() {

        FrontLeft  = hardwareMap.get(DcMotor.class, "FrontLeft");
        FrontRight = hardwareMap.get(DcMotor.class, "FrontRight");
        BackLeft   = hardwareMap.get(DcMotor.class, "BackLeft");
        BackRight  = hardwareMap.get(DcMotor.class, "BackRight");




        FrontLeft.setDirection(DcMotor.Direction.FORWARD);
        FrontRight.setDirection(DcMotor.Direction.FORWARD);
        BackLeft.setDirection(DcMotor.Direction.REVERSE);
        BackRight.setDirection(DcMotor.Direction.FORWARD);



        FrontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FrontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BackLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BackRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);





        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        runtime.reset();

        while (opModeIsActive()) {

            double drive  = -gamepad1.left_stick_y;
            double strafe =  gamepad1.left_stick_x;
            double turn   =  gamepad1.right_stick_x;

            double FrontLeftPower  = drive + strafe + turn;
            double FrontRightPower = drive - strafe - turn;
            double BackLeftPower   = drive - strafe + turn;
            double BackRightPower  = drive + strafe - turn;

            double maxPower = Math.max(Math.abs(FrontLeftPower), Math.abs(FrontRightPower));
            maxPower = Math.max(maxPower, Math.abs(BackLeftPower));
            maxPower = Math.max(maxPower, Math.abs(BackRightPower));

            if (maxPower > 1.0) {
                FrontLeftPower  /= maxPower;
                FrontRightPower /= maxPower;
                BackLeftPower   /= maxPower;
                BackRightPower  /= maxPower;
            }


            FrontLeft.setPower(FrontLeftPower);
            FrontRight.setPower(FrontRightPower);
            BackLeft.setPower(BackLeftPower);
            BackRight.setPower(BackRightPower);






            telemetry.update();



        }
    }
}