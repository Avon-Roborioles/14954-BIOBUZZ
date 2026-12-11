package org.firstinspires.ftc.teamcode.drive.Auto.Examples;

import static org.opencv.imgproc.Imgproc.line;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import static com.pedropathing.api.Paths.line;
import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;

import org.firstinspires.ftc.teamcode.drive.pedro.Constants;


@Autonomous(name = "ExampleAuto")
public class ExampleAuto extends CommandOpMode {
    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();
    //change degrees() to radians() if you want your heading to be in raidans
    //the following are poses
    private final Pose startPos = p.of(24,24,0);
    private final Pose scorePos = p.of(48,48,90);
    private final Pose park = p.of(48,48,90);
    //p.of(x,y,heading(angle)
    private Path startToScore() {
        return line(startPos, scorePos).linear(startPos, scorePos);
        //creates a path
    }
    private Path park() {
        return line(scorePos, park).linear(scorePos, park);
    }
    private SequentialCommandGroup autoRoutine() {
        //runs a path sequentially
        return new SequentialCommandGroup(
                new FollowPathCommand(follower, startToScore()),
                //add commands/mechanisms here
                new FollowPathCommand(follower,park())
                //follower, the path you want to run
        );
    }

    @Override
    public void initialize() {
        super.reset();//resets all commands

        follower = Constants.create(hardwareMap);
        //creates it in the hardwaremap so the robot can find it
        follower.setPose(startPos);
        //sets the starting position
        follower.update();
        //updates the follower so it can adjust
        schedule(autoRoutine());
        //runs the path
    }
    @Override
    public void run() {
        follower.update();
        super.run(); // runs the CommandScheduler
        // add your other methods needed in the loop here
        //the following is adding things to the driver hub for data
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        telemetry.update();
    }
}
