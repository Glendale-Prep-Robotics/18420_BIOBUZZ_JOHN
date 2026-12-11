package org.firstinspires.ftc.teamcode.Mechanisms;

import static org.firstinspires.ftc.teamcode.Mechanisms.GoalPose.blueAudienceGoal;
import static org.firstinspires.ftc.teamcode.Mechanisms.GoalPose.blueRefereeGoal;
import static org.firstinspires.ftc.teamcode.Mechanisms.GoalPose.redAudienceGoal;
import static org.firstinspires.ftc.teamcode.Mechanisms.GoalPose.redRefereeGoal;
import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.util.Range;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.Telemetry;

@Config
public class Hood implements Mechanism {
    NextServo hoodServo1 = new NextServo("hs1");
    //NextServo hoodServo2 = new NextServo("hs2");

    public static double closeHoodPosition = 0;
    public enum HoodState {
        SHOOT, CLOSE, INIT
    }
    public static HoodState mode = HoodState.INIT;


    public static double val;

    public static double hoodVal ;
    @Override
    public void periodic(){
        switch (mode){
            case SHOOT:
                val = hoodVal;
                break;

            case CLOSE:
                val = closeHoodPosition;
                break;

            case INIT:
                break;
        }

        hoodServo1.setDirection(NextMotor.Direction.REVERSE);//test


        hoodServo1.setPosition(val);


    }

    public void refreshHoodVal(Pose robotPose, boolean redAllience){
        double robotX = robotPose.x();
        double robotY = robotPose.y();
        double robotHeading = robotPose.heading();
        Pose goalPose;
        if(redAllience){
            if(robotY > 70){
                goalPose = redRefereeGoal;
            }
            else{
                goalPose = redAudienceGoal;
            }
        }
        else{
            if(robotY > 70){
                goalPose = blueRefereeGoal;
            }
            else{
                goalPose = blueAudienceGoal;
            }
        }
        double goalX = goalPose.x();
        double goalY = goalPose.y();

        double xVal = goalX - robotX;
        double yVal = goalY - robotY;

        double distance = Math.sqrt((xVal*xVal)+(yVal*yVal));

        double hoodvelo = (-0.0000011157*(distance*distance*distance*distance))+(0.00014617*(distance*distance*distance))-(0.00691072*(distance*distance))+(0.122087*distance);
        hoodvelo = Range.clip(hoodvelo,0,1);

        hoodVal = hoodvelo;

        Telemetry.log("robo y", robotY);
        Telemetry.log("goal Pose", goalPose);
    }
}
