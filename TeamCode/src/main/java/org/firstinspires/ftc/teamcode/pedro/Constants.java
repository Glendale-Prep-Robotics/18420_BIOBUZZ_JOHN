package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }


    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("fl");
        c.frontRightName.set("br");
        c.backLeftName.set("bl");
        c.backRightName.set("fr");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(1.1070687001145731);
        c.yPodOffset.set(-0.0664579164324783);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.34648199502924176);
                Controller secondaryTranslationalForward = Controller.proportional(0.12801583899388752);
                Controller primaryTranslationalLateral = Controller.proportional(0.5283727580731631);
                Controller secondaryTranslationalLateral = Controller.proportional(0.1952196157279161);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.012054686308542999));
                c.brake.set(Controller.proportionalFeedforward(0.010246483362261548));

                c.headingFeedback.set(Controller.proportional(5.424272586014123));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.04695239010718763, 0.007450925212221845));

                c.linearBrakeCoefficients.set(Matrix.diag(0.11406630845047819, 0.052957613578066845));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0015571823636186105, 0.00237373341609149));

                c.maxAchievableForwardVelocity.set(78.88076706328852);
                c.maxAchievableStrafeVelocity.set(64.10451219128797);
                c.naturalForwardDeceleration.set(31.434545568848105);
                c.naturalStrafeDeceleration.set(63.102014368116905);
            }
    );
}