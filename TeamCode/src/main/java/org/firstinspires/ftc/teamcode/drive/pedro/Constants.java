package org.firstinspires.ftc.teamcode.drive.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.follower.Follower;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {
    public static MecanumConfig
            drivetrainConfig = new MecanumConfig( c -> {
        //needs to autotune

        c.manualBrakeMode.set(true);
    });
    public static ForesightConfig foresightConfig = new ForesightConfig(c -> {
        //need to use the autotune website and have a bot
    });
    public static PinpointConfig localizerConfig = new PinpointConfig( c -> {
        //again, I need a bot and an autotune
    });
    public static Follower create(HardwareMap h) {
        // return new Follower(Drivetrain, Localizer, Foresight);
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}