package org.firstinspires.ftc.teamcode.Mechanisms;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.math.Pose;

import dev.nextftc.robot.Mechanism;

@Config
public class  GoalPose implements Mechanism {
    public static int fieldLengthXY = 144;

    public static double redaudienceX = 62;
    public static double redRefereeX = 70;

    public static double redRefereeY = 81;
    public static double redAudienceY = 58;

    public static double blueRefereeX = 82;
    public static double blueAudienceX = 82;

    public static double blueRefereeY = 75;
    public static double blueAudienceY = 60;

    public static Pose redAudienceGoal = new Pose(redaudienceX, redAudienceY);
    public static Pose redRefereeGoal = new Pose(redRefereeX, redRefereeY);
    public static Pose blueRefereeGoal = new Pose(blueRefereeX, blueRefereeY);
    public static Pose blueAudienceGoal = new Pose(blueAudienceX, blueAudienceY);

    @Override
    public void periodic() {
        redAudienceGoal = new Pose(redaudienceX, redAudienceY);
        redRefereeGoal = new Pose(redRefereeX, redRefereeY);
        blueRefereeGoal = new Pose(blueRefereeX, blueRefereeY);
        blueAudienceGoal = new Pose(blueAudienceX, blueAudienceY);
    }
}
