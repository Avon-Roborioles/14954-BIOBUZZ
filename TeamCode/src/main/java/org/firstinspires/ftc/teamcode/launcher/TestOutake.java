package org.firstinspires.ftc.teamcode.launcher;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.AnalogSensor;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareDevice;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.TouchSensor;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * OpMode to list and test all connected hardware devices.
 * Inspired by UtilityTestHardware.
 */
@TeleOp(name = "Test Outtake")
public class TestOutake extends OpMode {

    protected static class Device {
        String configName;
        HardwareDevice hardwareDevice;

        Device(String name, HardwareDevice device) {
            this.configName = name;
            this.hardwareDevice = device;
        }
    }

    private int numDevice = 0;
    private List<Device> deviceList = new ArrayList<>();

    @Override
    public void init() {
        // Iterate through the hardware map to find all configured devices
        for (HardwareDevice device : hardwareMap) {
            Set<String> names = hardwareMap.getNamesOf(device);
            for (String name : names) {
                // We exclude hubs to focus on peripherals like motors and sensors
                if (!(name.startsWith("Control Hub") || name.startsWith("Expansion Hub"))) {
                    deviceList.add(new Device(name, device));
                }
            }
        }
        telemetry.addData("Status", "Initialized. Found %d devices.", deviceList.size());
    }

    @Override
    public void loop() {
        if (deviceList.isEmpty()) {
            telemetry.addData("Status", "No devices found in configuration.");
            return;
        }

        // Cycle through devices using Dpad Left/Right
        // Note: dpadRightWasPressed() is available in this project's Gamepad extension
        if (gamepad1.dpadRightWasPressed()) {
            numDevice++;
            if (numDevice >= deviceList.size()) numDevice = 0;
        } else if (gamepad1.dpadLeftWasPressed()) {
            numDevice--;
            if (numDevice < 0) numDevice = deviceList.size() - 1;
        }

        try {
            Device current = deviceList.get(numDevice);
            HardwareDevice hardwareDevice = current.hardwareDevice;

            // Display Device Info
            telemetry.addLine("--- Device Info ---");
            telemetry.addData("Device", "(%d/%d) %s", numDevice + 1, deviceList.size(), current.configName);
            telemetry.addData("Type", hardwareDevice.getDeviceName());
            telemetry.addData("Port/Connection", hardwareDevice.getConnectionInfo());

            // Handle testing for different device types
            if (hardwareDevice instanceof DcMotor) {
                testMotor((DcMotor) hardwareDevice);
            } else if (hardwareDevice instanceof CRServo) {
                testCRServo((CRServo) hardwareDevice);
            } else if (hardwareDevice instanceof Servo) {
                testServo((Servo) hardwareDevice);
            } else if (hardwareDevice instanceof ColorSensor) {
                testColorSensor((ColorSensor) hardwareDevice);
                if (hardwareDevice instanceof DistanceSensor) {
                    testDistanceSensor((DistanceSensor) hardwareDevice);
                }
            } else if (hardwareDevice instanceof DistanceSensor) {
                testDistanceSensor((DistanceSensor) hardwareDevice);
            } else if (hardwareDevice instanceof TouchSensor) {
                testTouchSensor((TouchSensor) hardwareDevice);
            } else if (hardwareDevice instanceof IMU) {
                testIMU((IMU) hardwareDevice);
            } else if (hardwareDevice instanceof WebcamName) {
                testWebcam((WebcamName) hardwareDevice);
            } else if (hardwareDevice instanceof AnalogSensor) {
                testAnalogSensor((AnalogSensor) hardwareDevice);
            } else if (hardwareDevice instanceof DigitalChannel) {
                testDigitalChannel((DigitalChannel) hardwareDevice);
            } else {
                telemetry.addData("Test", "No specific test available for this type.");
            }
        } catch (Exception e) {
            telemetry.addData("Error", "Exception during testing: " + e.getMessage());
        }
    }

    private void testMotor(DcMotor motor) {
        telemetry.addLine("--- Motor Control ---");
        telemetry.addData("Control", "LS Y: Power | RB: Apply Power");
        double power = -gamepad1.left_stick_y;
        telemetry.addData("Encoder", motor.getCurrentPosition());
        telemetry.addData("Input Power", "%.2f", power);
        if (gamepad1.right_bumper) {
            motor.setPower(power);
            telemetry.addData("Action", "Applied Power: %.2f", power);
        }
    }

    private void testServo(Servo servo) {
        telemetry.addLine("--- Servo Control ---");
        telemetry.addData("Control", "LS Y: Position | RB: Apply Position");
        double position = 0.5 + (-gamepad1.left_stick_y / 2.0);
        telemetry.addData("Input Position", "%.2f", position);
        if (gamepad1.right_bumper) {
            servo.setPosition(position);
            telemetry.addData("Action", "Set Position: %.2f", position);
        }
    }

    private void testCRServo(CRServo crServo) {
        telemetry.addLine("--- CR Servo Control ---");
        telemetry.addData("Control", "LS Y: Speed | RB: Apply Speed");
        double power = -gamepad1.left_stick_y;
        telemetry.addData("Input Speed", "%.2f", power);
        if (gamepad1.right_bumper) {
            crServo.setPower(power);
            telemetry.addData("Action", "Applied Speed: %.2f", power);
        }
    }

    private void testColorSensor(ColorSensor colorSensor) {
        telemetry.addLine("--- Color Sensor ---");
        telemetry.addData("Red", colorSensor.red());
        telemetry.addData("Green", colorSensor.green());
        telemetry.addData("Blue", colorSensor.blue());
    }

    private void testDistanceSensor(DistanceSensor distanceSensor) {
        telemetry.addLine("--- Distance Sensor ---");
        telemetry.addData("Distance (in)", "%.2f", distanceSensor.getDistance(DistanceUnit.INCH));
        telemetry.addData("Distance (cm)", "%.2f", distanceSensor.getDistance(DistanceUnit.CM));
    }

    private void testTouchSensor(TouchSensor touchSensor) {
        telemetry.addLine("--- Touch Sensor ---");
        telemetry.addData("State", touchSensor.isPressed() ? "Pressed" : "Released");
    }

    private void testIMU(IMU imu) {
        telemetry.addLine("--- IMU ---");
        telemetry.addData("Angles", imu.getRobotYawPitchRollAngles().toString());
    }

    private void testWebcam(WebcamName webcam) {
        telemetry.addLine("--- Webcam ---");
        telemetry.addData("Attached", webcam.isAttached());
    }

    private void testAnalogSensor(AnalogSensor analog) {
        telemetry.addLine("--- Analog Sensor ---");
        telemetry.addData("Voltage", "%.3f V", analog.readRawVoltage());
    }

    private void testDigitalChannel(DigitalChannel digital) {
        telemetry.addLine("--- Digital Channel ---");
        telemetry.addData("State", digital.getState());
    }
}
