package org.firstinspires.ftc.teamcode.drive.Auto.Examples;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.drive.pedro.Constants;

@Autonomous(name = "ExampleAuto")
public class ExampleAuto extends OpMode {
    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();
    //change degrees() to radians() if you want your heading to be in raidans
    //the following are poses
    private final Pose startPos = p.of(24,24,0);
    private final Pose park = p.of(48,48,90);
    //p.of(x,y,heading(angle)
    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(startPos);
        //setting the follower to the start pos

    }

    @Override
    public void loop() {

    }
}
