package org.firstinspires.ftc.teamcode.launcher;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

@TeleOp(name = "Spinner")
public class Spinner extends OpMode {
    private DcMotor dcmIN = null;
    private DcMotor dcmOut = null;
    private Servo servo = null;
    // Switch servo modes
    boolean mode = false;00
    // D-pad servo control
    double pos = 0.00;

    boolean isPollen = true;


    public void init(){
        dcmIN = hardwareMap.get(DcMotor.class, "port_0");
        dcmOut = hardwareMap.get(DcMotor.class, "port_1");
        servo = hardwareMap.get(Servo.class, "servo_0");

    }
    public void loop(){
        // A -> pollen, B -> Nectar
        if(gamepad1.aWasPressed()){
            isPollen = true;
            telemetry.addData("A was pressed", "");
        }
        if(gamepad1.dpad_left){
            servo.setPosition(0.00);
            telemetry.addData("D left was pressed", "");
        }
        if(gamepad1.aWasPressed()){
            isPollen = true;
            telemetry.addData("A was pressed", "");
        // Different speed for different balls. A -> pollen, B -> Nectar
        dcmIN.setPower(1);
        if(isPollen){

            dcmOut.setPower(0.7);
            telemetry.addData("pollen", dcmOut.getPower());
        }
        else{
            dcmOut.setPower(.9);
            telemetry.addData("power", dcmOut.getPower());
        }
        telemetry.addData("pollen", isPollen);

        if(gamepad1.yWasPressed()) {
            mode = !mode;
        }
        if(mode){
            // Grab controller joystick input
            double value = -gamepad1.left_stick_y;
            // Set servo position to joystick
            servo.setPosition(value);
        }
        // alows the use of dpad to change angle
        else{
            pos = servo.getPosition();
            //
            if(gamepad1.dpad_up){
                pos += .1;
                telemetry.addData("pollen", isPollen);
            }
            //
            if(gamepad1.dpad_down){
                pos -= .1;
                telemetry.addData("pollen", isPollen);

            }
            servo.setPosition(pos);
            telemetry.addData("pos", pos);
        }

    }
}