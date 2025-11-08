package org.firstinspires.ftc.teamcode.interfaces;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

public abstract class OptimizedAutonomous extends LinearOpMode {
    @Override
    public abstract void runOpMode();

    public abstract void initialize();

    public abstract void run();
}

