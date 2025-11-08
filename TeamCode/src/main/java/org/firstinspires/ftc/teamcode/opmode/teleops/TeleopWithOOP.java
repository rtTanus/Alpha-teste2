package org.firstinspires.ftc.teamcode.opmode.teleops;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.interfaces.OptimizedTeleOp;
import org.firstinspires.ftc.teamcode.hardware.robot.RobotHardware;
import org.firstinspires.ftc.teamcode.hardware.robot.RobotTelemetry;
import org.firstinspires.ftc.teamcode.hardware.subsytems.ArmSubsystem;
import org.firstinspires.ftc.teamcode.hardware.subsytems.ClawSubystem;
import org.firstinspires.ftc.teamcode.hardware.subsytems.DriveBaseSubsytem;
import org.firstinspires.ftc.teamcode.hardware.subsytems.ElevatorSubsystem;
@TeleOp
public class TeleopWithOOP extends OptimizedTeleOp {

    RobotHardware Robot;
    ArmSubsystem Arm ;
    ElevatorSubsystem Elevator ;
    ClawSubystem Claw ;
    DriveBaseSubsytem DriveBase ;
    RobotTelemetry robotTelemetry;
    DcMotorEx motor;
    public void init(){
        motor.setPIDFCoefficients(1,2,3,4);
        Robot = new RobotHardware(this);
        Arm = new ArmSubsystem(Robot);
        Elevator = new ElevatorSubsystem(Robot);
        Claw = new ClawSubystem(Robot);
        DriveBase = new DriveBaseSubsytem(Robot);
        robotTelemetry = new RobotTelemetry(Robot);
        Arm.init();
        Elevator.init();
        Claw.init();
        DriveBase.init();
        robotTelemetry.init();
    }
    public void loop(){
        Arm.periodic();
        Elevator.periodic();
        Claw.periodic();
        DriveBase.periodic();
        keybinds();
        robotTelemetry.periodic();
    }

    public void keybinds(){
        gamepad1Keybinds();
        gamepad2Keybinds();
    }


    public void gamepad1Keybinds(){
        DriveBase.manualControl((gamepad1.right_trigger - gamepad1.left_trigger),gamepad1.left_stick_x,gamepad1.right_stick_x);
    }

    public void gamepad2Keybinds() {

    }

}
