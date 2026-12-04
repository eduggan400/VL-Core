package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/**
 * Mecanum Live Direction Tuner for Team 20197
 * Drive normally with joysticks, use letter buttons to live-flip wheel directions,
 * and view the exact code output and on-screen instructions on the Driver Station.
 *
 * Controls (Gamepad 1):
 * - Left Stick / Right Stick: Normal Mecanum Drive & Turn
 * - A Button: Flip Front Left Direction
 * - B Button: Flip Front Right Direction
 * - X Button: Flip Back Left Direction
 * - Y Button: Flip Back Right Direction
 */
@TeleOp(name="Tuner", group="Diagnostics")
public class Tuner extends LinearOpMode {

    private DcMotor FrontLeft  = null;
    private DcMotor FrontRight = null;
    private DcMotor BackLeft   = null;
    private DcMotor BackRight  = null;

    // Live direction state trackers (false = FORWARD, true = REVERSE)
    private boolean flReversed = false;
    private boolean frReversed = false;
    private boolean blReversed = false;
    private boolean brReversed = false;

    @Override
    public void runOpMode() {
        FrontLeft  = hardwareMap.get(DcMotor.class, "FrontLeft");
        FrontRight = hardwareMap.get(DcMotor.class, "FrontRight");
        BackLeft   = hardwareMap.get(DcMotor.class, "BackLeft");
        BackRight  = hardwareMap.get(DcMotor.class, "BackRight");

        FrontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FrontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BackLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BackRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addData("Status", "Tuner Initialized. Press START.");
        telemetry.update();

        waitForStart();

        boolean lastA = false;
        boolean lastB = false;
        boolean lastX = false;
        boolean lastY = false;

        while (opModeIsActive()) {
            // --- 1. BUTTON TOGGLE LOGIC (WITH DEBOUNCE) ---
            if (gamepad1.a && !lastA) { flReversed = !flReversed; }
            lastA = gamepad1.a;

            if (gamepad1.b && !lastB) { frReversed = !frReversed; }
            lastB = gamepad1.b;

            if (gamepad1.x && !lastX) { blReversed = !blReversed; }
            lastX = gamepad1.x;

            if (gamepad1.y && !lastY) { brReversed = !brReversed; }
            lastY = gamepad1.y;

            // Apply live directions to hardware motors
            FrontLeft.setDirection(flReversed ? DcMotorSimple.Direction.REVERSE : DcMotorSimple.Direction.FORWARD);
            FrontRight.setDirection(frReversed ? DcMotorSimple.Direction.REVERSE : DcMotorSimple.Direction.FORWARD);
            BackLeft.setDirection(blReversed ? DcMotorSimple.Direction.REVERSE : DcMotorSimple.Direction.FORWARD);
            BackRight.setDirection(brReversed ? DcMotorSimple.Direction.REVERSE : DcMotorSimple.Direction.FORWARD);

            // --- 2. STANDARD MECANUM DRIVE MATH ---
            double axial  = -gamepad1.left_stick_y;
            double lateral = gamepad1.left_stick_x;
            double yaw    = gamepad1.right_stick_x * 0.6;

            double flPower = axial + lateral + yaw;
            double frPower = axial - lateral - yaw;
            double blPower = axial - lateral + yaw;
            double brPower = axial + lateral - yaw;

            double maxPower = Math.max(Math.abs(flPower), Math.abs(frPower));
            maxPower = Math.max(maxPower, Math.abs(blPower));
            maxPower = Math.max(maxPower, Math.abs(brPower));

            if (maxPower > 1.0) {
                flPower /= maxPower;
                frPower /= maxPower;
                blPower /= maxPower;
                brPower /= maxPower;
            }

            FrontLeft.setPower(flPower);
            FrontRight.setPower(frPower);
            BackLeft.setPower(blPower);
            BackRight.setPower(brPower);

            // --- 3. LIVE HUD & INSTRUCTIONS TELEMETRY ---
            telemetry.addData("=== MECANUM DIRECTION TUNER ===", "");
            telemetry.addLine("CONTROLS: L-Stick=Drive/Strafe | R-Stick=Turn");
            telemetry.addLine("TOGGLES: A=FrontLeft | B=FrontRight | X=BackLeft | Y=BackRight");
            telemetry.addLine("--------------------------------------------------");
            telemetry.addData("Front Left (A)", flReversed ? "REVERSE" : "FORWARD");
            telemetry.addData("Front Right (B)", frReversed ? "REVERSE" : "FORWARD");
            telemetry.addData("Back Left (X)", blReversed ? "REVERSE" : "FORWARD");
            telemetry.addData("Back Right (Y)", brReversed ? "REVERSE" : "FORWARD");
            telemetry.addLine("--------------------------------------------------");
            telemetry.addLine("📋 COPY CODE OUTPUT:");
            telemetry.addData("FL", String.format("FrontLeft.setDirection(DcMotor.Direction.%s);", flReversed ? "REVERSE" : "FORWARD"));
            telemetry.addData("FR", String.format("FrontRight.setDirection(DcMotor.Direction.%s);", frReversed ? "REVERSE" : "FORWARD"));
            telemetry.addData("BL", String.format("BackLeft.setDirection(DcMotor.Direction.%s);", blReversed ? "REVERSE" : "FORWARD"));
            telemetry.addData("BR", String.format("BackRight.setDirection(DcMotor.Direction.%s);", brReversed ? "REVERSE" : "FORWARD"));
            telemetry.update();
        }
    }
}