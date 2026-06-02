package frc.robot.subsystems;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveDriveOdometry;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.util.Units;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class SwerveSubsystem extends SubsystemBase{
    SwerveDriveKinematics kinematics;
    SwerveDriveOdometry odometry;
    //Gyroscope gyro;
    //SwerveModule[] SwerveModule;

    public void SwerveDrive(){
        kinematics = new SwerveDriveKinematics(
            //TO-DO update untis
            new Translation2d(Units.inchesToMeters(12.5), Units.inchesToMeters(12.5)), //Front Left
            new Translation2d(Units.inchesToMeters(12.5), Units.inchesToMeters(-12.5)),
            new Translation2d(Units.inchesToMeters(-12.5), Units.inchesToMeters(12.5)), // Back Left
            new Translation2d(Units.inchesToMeters(-12.5), Units.inchesToMeters(-12.5))
        );
    }
    public void Drive(){
        ChassisSpeeds testSpeeds =  new ChassisSpeeds(Units.inchesToMeters(14), Units.inchesToMeters(4), Units.degreesToRadians(30));

        SwerveModuleState[] swerveModuleState = kinematics.toSwerveModuleStates(testSpeeds);
    }
}
