package org.firstinspires.ftc.teamcode;


import com.qualcomm.hardware.rev.Rev2mDistanceSensor;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import com.qualcomm.robotcore.hardware.ServoImplEx;
import com.qualcomm.robotcore.hardware.ServoImpl;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DistanceSensor;


/*
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
*/






@TeleOp()
public class ATOMS_V3_TELEOP extends LinearOpMode {


    // Declare OpMode members for each of the 4 motors.
//_______________________________________________________    
//timer:
    private ElapsedTime runtime = new ElapsedTime();
    private ElapsedTime timer = new ElapsedTime();
    private ElapsedTime stopwatch = new ElapsedTime();
    private ElapsedTime liftDownTimer = new ElapsedTime();
    private ElapsedTime intakeDelayTimer = new ElapsedTime();


    // Drive motors
    private DcMotor leftFrontDrive = null;
    private DcMotor leftBackDrive = null;
    private DcMotor rightFrontDrive = null;
    private DcMotor rightBackDrive = null;
//______________________________________________________
// Non-drive motors
    private DcMotor arm = null;
    private DcMotor extend = null;
    private DcMotor intake = null;
    private DcMotor lift = null;
    /*
    - arm motor is the intake swivel **NOT TO BE CONFUSED WITH liftArm SERVO**
    - extend is the extension
    - intake is, well, the intake
    - lift is the lift motor, **NOT TO BE CONFUSED WTIH liftArm SERVO**
    */
//____________________________________________________
// Variables
    private int armPos = 0;
    private int liftPos = 0;
    private int extendPos = 0;
    private int intakePos = 0;
    
    //Manual targetPosition of each motor, set to respective integers
    //speed of the motors
    private double speed = 1;
    //private double timer = time;
//__________________________________________________
// Servos
    private Servo intakeL;
    private Servo intakeR;


    private Servo stopper = null;
    private Servo liftArm = null;
    private Servo touch = null;
    private Servo claw = null;
    private Servo hold = null;
    //USE TOUCH AS THE ARM ORBITAL MANUVERING SYSTEM :>
//_______________________________________________
//Positions
    /* Extension:
    https://docs.google.com/document/d/1WuzM-Yzvy7IisadOxcZx6QieWi7Dj-i7FzWv24lqibg/edit?tab=t.0
    
    Extended:-132
    Retracted: -4
    
    IntakeArm:
    Forward: -724
    Sample Transfer: -152
    Back: -55
    
    Lfit:
    Up: 445
    Down: 0
    Clearance for intake: 40
    */




    //Motor positions
    
    //Extension
   private int extended = -250;
   private int retracted = -20;
    //intake swivel
   private int intakeCollect = -600;
   private int intakeDeposit = 0;
   private int intakeClearBar = -350;
   private int sampleTransfer = -55;
    //lift
   private int liftUp = 400;
   public int liftDown = 0;
   private int liftClearIntake = 100;
   private int liftScoreHeight = 75;
   
   //Servo positions
   private double clawClose = 0;
   private double clawOpen = 0.3;
   private double liftArmUp = 0.277;
   private double liftArmDown = 0.37;
   private double liftArmCollect = 0.035;
   private double touchRest = 0.1;
   private double touchScore = 0.72;
//-------------------------------------
    //booleans
    private boolean uped = true;
    private boolean downed = true;
    private boolean forward = true;
    private boolean back = true;
    private boolean score = true;
    private boolean scoreTilted = true;
    private boolean support = true;
    private boolean rest = true;
    private boolean intakeOn = true;
    private boolean intakeOff = true;
    private boolean closed = true;
    private boolean opened = true;
    private boolean opened2 = true;
    private boolean intakeOverride = true;
    private boolean armBacked = true;
    private boolean liftRotated = true;
    private boolean programOff = true;
    private boolean liftDownReset = true;
    private boolean delayIntakeArm = true;
    private boolean delayIntakeArm2 = true;
    private boolean liftUp2 = true;
    private boolean intakeUpClearBar = true;
    private boolean secondRightBumper = false;
    private boolean foldBack = true;
    private boolean foldDown = true;
    private boolean foldDown2 = true;
    private boolean run1 = false;
    private boolean run2 = false;
    private boolean run3 = false;
    private boolean run4 = false;
    //Release hold
    private boolean run5 = false;
    private boolean overrideControls = false;
    


    
    @Override
    public void runOpMode() {
        
        leftFrontDrive  = hardwareMap.get(DcMotor.class, "LF");
        leftBackDrive  = hardwareMap.get(DcMotor.class, "LB");
        rightFrontDrive = hardwareMap.get(DcMotor.class, "RF");
        rightBackDrive = hardwareMap.get(DcMotor.class, "RB");
        
        arm = hardwareMap.get(DcMotor.class, "arm");
        extend = hardwareMap.get(DcMotor.class, "extend");
        lift = hardwareMap.get(DcMotor.class, "lift");
        liftArm = hardwareMap.get(Servo.class, "liftArm");
        intake = hardwareMap.get(DcMotor.class, "intake");
        touch = hardwareMap.get(Servo.class, "touch");
        claw = hardwareMap.get(Servo.class, "claw");
        stopper = hardwareMap.get(Servo.class, "stopper");
        hold = hardwareMap.get(Servo.class, "hold");
        
//Direction set
        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        leftBackDrive.setDirection(DcMotor.Direction.REVERSE);
        rightFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        rightBackDrive.setDirection(DcMotor.Direction.FORWARD);
        //drive motor brake
        leftFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        //Brake on zero power
        lift.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        extend.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        arm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
       
        //Runmode for Motors
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        arm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        extend.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        lift.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        
        //Reset encoders
        intake.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        arm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        extend.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        lift.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        
        //initial positions, set to zero at start
        armPos = 0;
        liftPos = 0;
        extendPos = 0;
        intakePos = 0;


        //Setting motor powers
        arm.setPower(0.5);
        extend.setPower(1);
        lift.setPower(1);
        //intake.setPower(1);
        
        //Telemetry
        telemetry.addData(">>", "Press start to continue");
        telemetry.update();
        
        // Wait for the game to start (driver presses START)
        telemetry.addData("Status", "Initialized");
        telemetry.update();
        waitForStart();
        runtime.reset();
        timer.reset();
        
            
        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {


            //DRIVE ----------------
        
            // POV Mode uses left joystick to go forward & strafe, and right joystick to rotate.
            double lateral   = gamepad2.left_stick_x;  // Note: pushing stick forward gives negative value
            double axial =  -gamepad2.left_stick_y;
            double yaw     =  gamepad2.right_stick_x;


            // Combine the joystick requests for each axis-motion to determine each wheel's power.
            // Set up a variable for each drive wheel to save the power level for telemetry.
            double leftFrontPower  = axial + lateral + yaw;
            double rightFrontPower = axial - lateral - yaw;
            double leftBackPower   = axial - lateral + yaw;
            double rightBackPower  = axial + lateral - yaw;


            // Normalize the values so no wheel power exceeds 100%
            // This ensures that the robot maintains the desired motion.
            
            // Send calculated power to wheels
            leftFrontDrive.setPower(leftFrontPower * speed);
            rightFrontDrive.setPower(rightFrontPower * speed);
            leftBackDrive.setPower(leftBackPower * speed);
            rightBackDrive.setPower(rightBackPower * speed);
            
            //End of code for drive-----------------------------
            //Set Target Position 
            arm.setTargetPosition(armPos);
            lift.setTargetPosition(liftPos);
            extend.setTargetPosition(extendPos);
            //intake.setTargetPosition(intakePos);
            
            //Command to Run To Position
            arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            extend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            lift.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            //intake.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        
            //Moving motors manually
            if (gamepad1.right_stick_button){
            
            
            //move lift
            if (gamepad1.b){
                liftArm.setPosition(liftArmUp);
            }
            if (gamepad1.x){
                liftArm.setPosition(liftArmDown);
            }
            
            
             if(gamepad1.y){
                liftArm.setPosition(0.43);
                liftPos = 40;
            }
            if (gamepad1.dpad_up){
                liftPos = 425;
                liftArm.setPosition(liftArmDown);
            }
            if (gamepad1.dpad_down){
                liftArm.setPosition(liftArmUp);
                sleep(500);
                liftPos = -2;
                claw.setPosition(clawOpen);
            }if (gamepad1.dpad_left){
                liftPos = 275;
               // claw.setPosition(clawOpen);
            }
            
            if (gamepad1.left_stick_button) {
                touch.setPosition(0.2);
            }
            if (gamepad1.right_stick_button){
                touch.setPosition(0.7);
            }
            if (gamepad1.left_trigger > 0.3){
                claw.setPosition(clawClose);
            }
            if (gamepad1.right_trigger > 0.3){
                claw.setPosition(clawOpen);
            }
            //intake
            
            if (gamepad1.dpad_left){
                intake.setPower(1.0);
            }else if
             (gamepad1.dpad_right){
                intake.setPower(-1.0);
            }else if (intakeOverride == false){
                intake.setPower(0);
            }
            
            //move arm
            if (gamepad1.left_bumper){
                arm.setPower(0.3);
                armPos = -750;
                stopper.setPosition(0.5);
            }
             if (gamepad1.right_bumper){
                armPos = 0;
                stopper.setPosition(0.52);
            }
            
            
            
            
             //move extension
            if (gamepad1.a){
                if(extend.getCurrentPosition() > -115){
                extendPos = -120;
            } else if(extend.getCurrentPosition() < -5){
                extendPos = 0;
            }
            }
            }//bracket for manual motor movement
            //do not delete amy curly brackets
            
            
            
            //--------------------------------------------
            
            
            //Automated motor movement, system sequences
            
            //conditional,
            //prevents 2 differnet sets of commands from 
            //manual movement code and sequence
        
            if (gamepad1.right_stick_button == false){
                
               /* if((timer.seconds() > .75) && intakeUpClearBar == false){
                    liftPos = liftScoreHeight;
                    liftArm.setPosition(liftArmCollect);
                    claw.setPosition(clawOpen);
                    armPos = intakeDeposit;
                    intakeUpClearBar = true;
                }*/
                
            if(run5 == false){
                hold.setPosition(0.3);
                run5 = true;
            }
                
//////////////////////////////////////////////////////////////////////
           
        if(gamepad2.b){   
                overrideControls = true;
                if(gamepad1.y){
                    extendPos -= 15;
                    extend.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                }
                else if(gamepad1.a){
                    extendPos -= 15;
                    extend.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                }
                
                if(gamepad1.dpad_up){
                    liftPos += 15;
                    lift.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                }else if(gamepad1.dpad_down){
                    liftPos -= 15;
                    lift.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                }    
            } else {
                overrideControls = false;
            }     
                    
                        
//////////////////////////////////////////////////////////////////////
             
             if(overrideControls == false){   
                    if(gamepad1.right_bumper){
                        armPos = intakeCollect;
                        intake.setPower(1);
                        run1 = true;
                    }else{
                        if(run1 == true){
                            armPos = intakeClearBar;
                            intake.setPower(0.2);
                            run1 = false;
                        }
                    }
                    
                    
                    if(extendPos >= -250){
                        if(gamepad1.left_stick_y < -0.5){
                        extendPos -= (-5 * gamepad1.left_stick_y);
                        //extendPos = (int) (gamepad1.right_trigger * -250);
                    }
                            
                        }
                    
                    
                    
                    if(extendPos <= 0){
                        if(gamepad1.left_stick_y > 0.5){
                       extendPos += (5 * gamepad1.left_stick_y); 
                            
                        } 
                        //extendPos = (int) (gamepad1.right_trigger * -250);
                    }
                       //extendPos = retracted;
                    
                    
                    if(gamepad1.left_bumper){
                        intakeDelayTimer.reset();
                        armPos = intakeDeposit;
                        extendPos = -90;
                        foldBack = false;
    
                    }
                    if(intakeDelayTimer.seconds() > 1 && foldBack == false){
                        extendPos = retracted + 5;
                        foldBack = true;
    
                    }
                    if(gamepad1.b){
                        armPos = intakeCollect - 150;
                        run3 = true;
                    }
                    else{
                        if(run3 == true){    
                            armPos = intakeClearBar;
                            run3 = false;
                        }
                    }
                    
    ///////////////////////////////////////////////////////////////////////////                
                   
                    if (gamepad1.y){
                            timer.reset();
                            closed = false;
                            foldDown2 = false;
                            armPos = intakeCollect - 150;
                            liftArm.setPosition(liftArmCollect);
                            claw.setPosition(clawClose);
                        }
                    if ((timer.time() >= 0.25) && closed == false){
                        liftPos = liftClearIntake;
                        closed = true;
                    }
                    if(timer.seconds() > 0.5 && foldDown2 == false){
                        armPos = intakeClearBar;
                        foldDown2 = true;
                    }
                    //--------------------------------------
                    //intake at anytime
                   if(gamepad1.left_trigger > 0.1){
                        intake.setPower(-0.65);
                        run2 = true;
                    }else{
                        if(run2 == true){
                            intake.setPower(0);
                            run2 = false;
                        }
                    }
                    
                        
                        //lift up to clear intake
                  /* if(extend.getCurrentPosition() > 10)  
                        if ((timer.time() >= 0) && uped == false){
                            liftPos = liftClearIntake;
                            lift.setPower(1);
                            uped = true;
                        }
                        if ((timer.time()) >= 2.25 && downed == false){
                            liftPos = liftDown;
                            lift.setPower(1);
                            downed = true;
                        }*/
                    /*if(gamepad1.b){
                        claw.setPosition(clawClose);
                        liftArm.setPosition(liftArmUp);
                        
                    }*/
                    if(gamepad1.dpad_up){
                        claw.setPosition(clawClose);
                        liftArm.setPosition(liftArmDown);
                        touch.setPosition(touchRest);
                        stopwatch.reset();
                        liftRotated = false;
                    }
                    if ((stopwatch.time() > 0.3) && liftRotated == false){
                        liftPos = liftUp;
                        liftRotated = true;
                    }
                    else if (gamepad1.dpad_down){ // to rotate, retract, and open
                        timer.reset();
                        touch.setPosition(touchScore);
                        score = false;
                        armBacked = false;
                        scoreTilted = false;
                        opened2 = false;
                        //
                        //
                    }if ((timer.time() >= 0.2) && scoreTilted == false){
                        liftArm.setPosition(liftArmUp);
                        scoreTilted = true;
                        }
                    if ((timer.time() >= 0.8) && score == false){
                            //claw.setPosition(clawOpen);
                            liftPos = liftDown;
                            score = true;
                        }
                    if ((timer.time() >= 1) && opened2 == false){
                            claw.setPosition(clawOpen);
                            opened2 = true;
                        
                        }
                    if ((timer.time() >= 1.15) && armBacked == false){
                            liftArm.setPosition(liftArmCollect);
                            armBacked = true;
    
                    }
                    if (gamepad1.a){
                        liftDownTimer.reset();
                        claw.setPosition(clawOpen);
                        liftDownReset = false;
                        liftArm.setPosition(liftArmCollect);
                        liftPos = -25;
                       
    
                    }
                    if((liftDownTimer.time()) > 0.5 && liftDownReset == false){
                        lift.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                        liftPos = 0;
                        liftDownReset = true;
                    }
                    if(gamepad1.dpad_left){
                      extendPos -= 5;
                    extend.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                    }
                   
                }
            }
            if(gamepad2.right_trigger > 0.1){
                speed = 0.5;   
            } else{
                speed = 1;
            }
            //Curly bracket for automated sequence conditional
            
            //////////////////////////////////////////////////
        
            //////////////////////////////////////////////////
            
            // Show the elapsed game time and wheel power.
            telemetry.addData("Status", "Run Time: " + runtime.toString());
            telemetry.addData("Arm", arm.getCurrentPosition());
           // telemetry.addData("Arm", arm.getCurrentPosition());
            telemetry.addData("lift", lift.getCurrentPosition());
            telemetry.addData("extend", extend.getCurrentPosition());
            telemetry.addData("extendPos", extendPos);
            


            telemetry.addData("extendPos int", extendPos);
            telemetry.addData("LiftPos", liftPos);
            telemetry.addData("armPos int", armPos);
            telemetry.update();
            
            
        }
    }}