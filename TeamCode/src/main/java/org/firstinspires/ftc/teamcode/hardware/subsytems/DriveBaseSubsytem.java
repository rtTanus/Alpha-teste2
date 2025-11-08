package org.firstinspires.ftc.teamcode.hardware.subsytems;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.interfaces.SubsystemBase;
import org.firstinspires.ftc.teamcode.hardware.robot.RobotHardware;


@Disabled
public class DriveBaseSubsytem implements SubsystemBase {
    private RobotHardware Robot;
    double axial,lateral,yaw;
    public DriveBaseSubsytem(RobotHardware Robot){
        this.Robot = Robot;
    }
    public void init(){

    }

    public void periodic() {

    }
    public void manualControl(float axial, float lateral, float yaw){
        this.axial = axial * 0.8;
        this.lateral = lateral;
        this.yaw = yaw;

        double absaxial = Math.abs(this.axial);
        double abslateral = Math.abs(this.lateral);
        double absyaw= Math.abs(this.yaw);
        double denominador = Math.max(absaxial + abslateral + absyaw, 1);
        double motorEsquerdoFf = ((this.axial + this.lateral + this.yaw) / denominador);
        double motorDireitoFf = ((this.axial - this.lateral - this.yaw) / denominador);
        double motorEsquerdoTf = ((this.axial - this.lateral + this.yaw) / denominador);
        double motorDireitoTf = ((this.axial + this.lateral - this.yaw) / denominador);

        setMotorsPower(motorEsquerdoFf, motorDireitoFf, motorEsquerdoTf, motorDireitoTf);
    }
    private void setMotorsPower(double MEFpower,double MDFpower,double METpower,double MDTpower){
        Robot.MEF.setPower(MEFpower);
        Robot.MDF.setPower(MDFpower);
        Robot.MET.setPower(METpower);
        Robot.MDT.setPower(MDTpower);
    }
}
