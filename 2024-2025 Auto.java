package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.hardware.DigitalChannel;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.hardware.rev.Rev2mDistanceSensor;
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


import com.qualcomm.hardware.bosch.BNO055IMU;


import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;


@Autonomous()


public class ATOMS_SPEEDY_AUTO extends LinearOpMode {


    // Declare OpMode members for each of the 4 motors.
//_______________________________________________________   




    //IMU
     Orientation angles;
        BNO055IMU imu;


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
    
    private DistanceSensor sensorDistance;
    private DistanceSensor sensorDistanceTwo;


    private DigitalChannel touchSensor;
    private DigitalChannel distanceRF;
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
    public int  liftPos = 0;
    private int extendPos = 0;
    private int intakePos = 0;
    
    //Manual targetPosition of each motor, set to respective integers
    //speed of the motors
    private double speed = 0.75;
    //private double timer = time;
//__________________________________________________
// Servos
    private Servo intakeL;
    private Servo intakeR;


    private Servo stopper = null;
    private Servo liftArm = null;
    private Servo touch = null;
    private Servo claw = null;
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
   private int extended = -132;
   private int retracted = -20;
    //intake swivel
   private int intakeCollect = -975;
   private int intakeDeposit = 0;
   private int intakeClearBar = -775;
   private int sampleTransfer = -55;
    //lift
   private int liftUp = 400;
   public int liftDown = 0;
   private int liftClearIntake = 100;
   private int liftScoreHeight = 75;
   
   //Servo positions
   private double clawClose = 0;
   private double clawOpen = 0.25;
   private double liftArmUp = 0.3;
   private double liftArmDown = 0.45;
   private double liftArmCollect = 0.035;
   private double touchRest = 0.2;
   private double touchScore = 0.8;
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
    private boolean runScoreSequence = false;
    
    private boolean run1 = false;
    private boolean run2 = false;
    
    //set to true
    private boolean run3 = false;
    private boolean run4 = false;
    private boolean run5 = false;
    private boolean run6 = false;  
    private boolean run7 = false; 
    private boolean run8 = false; 
    private boolean run9 = false;
    
    private boolean xOverride = false;
    private boolean yOverride = false;
    private boolean override = false;
    
    private boolean xTarget = false;
    private boolean yTarget = false;
    
    
    //Auto variables
    //State machines
    private double state = 0;
    private double state2 = 0;
    
    //Self correct x and y position set
    private int zone = 500;
    private int yawZone = 2;
    
    private int normalXPos = 0;
    private int normalYPos = 0;
    
    private int xPos = 40000;
    private int yPos = 40000;
    
    private double xSpeed = 1;
    private double xSpeed2 = 1;
    
    private double ySpeed = 1;
    private double ySpeed2 = 1;
    
    private double yawSpeed = 1;
    private double yawPos = 0;
    
    private double xPIDSpeed = 0.3;
    private double yPIDSpeed = 0.1;


    
    private int xNeg = 1;
    private int yNeg = 1;
    private int xTravel = 1;
    private int yTravel = 1;


    


    //Robot position, using the deadwheels
    private double offset = 0;


    private int xScore = -1000;
    private int yScore = -9000;
    
    private int xHome = 0;
    private int yHome = -5000;
    
    private int xPush1 = 2500;
    private int yPush1 = -3000;
    
    private int xPush2 = 4200;
    private int yPush2 = -2000;
    
    private int xTravel1 = 3790;
    private int yTravel1 = 0;
    
    private int xTravel2 = 5000;
    private int yTravel2 = -16000;
    
    private int xSample1 = 13000;
    private int ySample1 = -16000;
    
    private int xSample2 = 14000;
    private int ySample2 = -16000;
    
    private int xCollect = 8000;
   
   
   
    private double lateral = 0;
    private double axial = 0;
    private double yaw = 0;
        
    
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
        //stopper = hardwareMap.get(Servo.class, "stopper");
        touchSensor = hardwareMap.get(DigitalChannel.class, "touchSensor");
        sensorDistance = hardwareMap.get(DistanceSensor.class, "distanceRF");
        sensorDistanceTwo = hardwareMap.get(DistanceSensor.class, "distanceB");




        touchSensor.setMode(DigitalChannel.Mode.INPUT);
        Rev2mDistanceSensor sensorTimeOfFlight = (Rev2mDistanceSensor) sensorDistance;
        Rev2mDistanceSensor sensorTimeOfFlight2 = (Rev2mDistanceSensor) sensorDistanceTwo;




        //drive motor brake
        leftFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        
        //Direction set
        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        leftBackDrive.setDirection(DcMotor.Direction.REVERSE);
        rightFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        rightBackDrive.setDirection(DcMotor.Direction.FORWARD);
      
        lift.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        extend.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        arm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        
        leftFrontDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        
        //Runmode for Motors
        leftFrontDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftBackDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightFrontDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightBackDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);




        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        arm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        extend.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        lift.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        
        //Reset encoders
        intake.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        arm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        extend.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        lift.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);


        claw.setPosition(clawClose);


        
        //initial positions, set to zero at start
        armPos = 0;
        liftPos = 0;
        extendPos = 0;
        intakePos = 0;


        //Offset
        offset = 300;
        //Setting motor powers
        arm.setPower(0.5);
        extend.setPower(0.75);
        lift.setPower(1);
        
       // state = 0;
        //intake.setPower(1);
        liftArm.setPosition(liftArmCollect);
        
        //IMU
        BNO055IMU.Parameters parameters = new BNO055IMU.Parameters();
        // Set IMU to mode IMU, this is a fusion mode that provides a better heading
        // by using both the accelerometers and gyros to produce a heading
        // see Bosch BNo055 datasheet for details.
        parameters.mode = BNO055IMU.SensorMode.IMU;
        imu = hardwareMap.get(BNO055IMU.class, "imu");
        imu.initialize(parameters);


        //Telemetry
        telemetry.addData(">>", "Press start to continue");
        telemetry.update();
        liftArm.setPosition(0.08);
        
        // Wait for the game to start (driver presses START)
        telemetry.addData("Status", "Initialized");
        telemetry.update();
        waitForStart();
        
        //more IMU
            telemetry.update();
            // Get new data from IMU
            // angles is type orientation, it contains heading, pitch, and roll numbers.
            // getAngles() is a function found below
            angles   = getAngles();
            // angles.firstAngle returns a double that is the heading number.
            telemetry.addData("1", "angles.firstAngle " + angles.firstAngle);
        
        runtime.reset();
        timer.reset();
        
    
     
        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            //Close the claw




            //int xPos = rightBackDrive.getCurrentPosition();
            //int yPos = leftFrontDrive.getCurrentPosition();
            //DRIVE ----------------
        
            // POV Mode uses left joystick to go forward & strafe, and right joystick to rotate.
            //   =  gamepad2.right_stick_x;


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


            //Command to Run To Position
            arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            extend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            lift.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            //Auto begins here...
            
            
         speed = 01;
         
            //xPos = normalXPos + 40000;
            //yPos = normalYPos + 40000;
            yTravel = leftFrontDrive.getCurrentPosition() + 40000;
            xTravel = rightBackDrive.getCurrentPosition() + 40000;
            
            //Our version of PID
            //if(yPos >= 40000){
                if(yPos < yTravel){
                    ySpeed = ((((yTravel * 0.1))/((yPos * 0.1))*0.8) - yPIDSpeed);
                }else if (yPos > yTravel){
                    ySpeed = ((((yPos * 0.1 - 1000)/(yTravel * 0.1) * 0.9) + 0.12) - yPIDSpeed);
                }
          
          
         
            
                if(xPos < xTravel){
                    xSpeed = ((((xTravel * 0.1))/((xPos * 0.1)*0.7) - 0.64) - xPIDSpeed);
                }else if (xPos > xTravel){
                    xSpeed = ((((xPos * 0.1 - 1000)/(xTravel * 0.1) * 0.8) + .2) - xPIDSpeed);
                }
           
           
           
            ySpeed = Math.abs(ySpeed); 
            xSpeed = Math.abs(xSpeed); 
            
            
            
            //Makes everything positive
          
            //Calls the function
            angles = getAngles();
            
            //Rotation self-correct 
            if(angles.firstAngle > yawPos + yawZone){
                yaw = 0.5 * yawSpeed;
            }else if (angles.firstAngle < yawPos - yawZone) {
                yaw = -0.5 * yawSpeed;
            } else {
                yaw = 0;
            }
            
            ///Yaw PID speed control, 2 parts:
            ///Main
            yawSpeed = (((Math.abs(angles.firstAngle + 1))/(Math.abs(yawPos) + 1)) * 0.08)-.25;
            
            ///Speed floor: prevents underpowering
            if(yawSpeed < 0.4){
                yawSpeed = 0.4;
            }
            
            if(override == false){
                //x self correct
               if(xOverride == false){
                    if(xTravel > (xPos + zone)){
                        lateral = -1 * xSpeed;
                    }
                    else if(xTravel < (xPos - zone)){
                        lateral = 1 * xSpeed;
                    }else{
                        lateral = 0;
                        xTarget = true;
                    }
               }
                if(yOverride == false) {      
                    //yPos self-correct positive (forward):
                    if(yTravel > (yPos + zone)){
                        axial = 1 * ySpeed;
                    }
                    else if(yTravel < (yPos - zone)){
                        axial = -1 * ySpeed;
                    }else {
                        axial = 0;
                        yTarget = true;
                    }
                }    
            }
            
            //End of **yPos self-correct positive (forward)**
                
              
           //Sideways to align w/ submersible
            if(state == 0){
                if(run1 == false){  
                    xTarget = false;
                    run1 = true;
                }    
                xPos = 35500;
                if(xTarget == true){
                    run1 = false;
                    state = 1;
                }
            }
            //Touch sensor
            /*
            if(state == 1){ 
                override = true;
                 if(touchSensor.getState() == true){
                    axial = 0.8;
                }
            } else{
                axial = 0;
                lateral = 0;
                state = 2;
            }*/
            
            //Move to scoring position **CHECK POSITIONS**
           if(state == 1){
                if(run1 == false){
                    yTarget = false;
                    run1 = true;
                }
                yPos = 28000;
                if(yTarget == true|| touchSensor.getState() == false){
                    override = true;
                    axial = 0;
                    lateral = 0;
                    state = 2;
                    run1 = false;
                }
            }
            
            if(state == 2){
                liftPos = 100;
                run3 = false;
                run4 = false;
                run5 = false;
                run6 = false;  
                run7 = false; 
                run8 = false;  
                timer.reset();
                state = 2.5;
            }
        
            if(state == 2.5){
                if(run9 == false){
                    extendPos = -4;
                    claw.setPosition(clawClose);
                    //sleep(250);
                    liftArm.setPosition(liftArmDown);
                    touch.setPosition(touchRest);
                    run9 = true;
                }
                 if(timer.seconds() > 0.450 && run3 == false){
                    
                    liftPos = 400;
                    lift.setTargetPosition(liftPos);
                    lift.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    run3 = true;
                 }
                 if(timer.seconds() > 0.650 && run4 == false && run3 == true){
                    touch.setPosition(touchScore);
    
                   // sleep(600);
                    
                    liftArm.setPosition(liftArmUp);
                    run4 = true;
                 }
                 if(timer.seconds() > 1.250 && run5 == false && run4 == true){
                    liftPos = liftDown;
                    lift.setTargetPosition(liftPos);
                    lift.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    run5 = true;
                 }
                 if(timer.seconds() > 1.450 && run6 == false && run5 == true){
                    claw.setPosition(clawOpen);
                    run6 = true;
                 }
                 if(timer.seconds() > 1.500 && run7 == false && run6 == true){
                    liftArm.setPosition(liftArmCollect);
                    run7 = true;
                    state = 3;
                    override = false;
                 }
            }
            
            //Move back
            if(state == 3){
                override = false;
                if(run1 == false){
                    yTarget = false;
                    run1 = true;
                }
                yPos = 33000;
                if(yTarget == true){
                    state = 4;
                    run1 = false;
                }
            }
            //move left past submersible **CHECK POSITIONS**
            if(state == 4){
                xPIDSpeed = 0.2;
                if(run1 == false){  
                    xTarget = false;
                    run1 = true;
                }    
                xPos = 48000;
                if(xTarget == true){
                    state = 5;
                    run1 = false;
                }
            }
            //Move forward
            if(state == 5){
                override = false; 
                if(run1 == false){
                    yTarget = false;
                    run1 = true;
                }
                yPos = 23500;
                if(yTarget == true){
                    state = 6;
                    run1 = false;
                }
            }
            //Move left to sample 1
            if(state == 6){
                xPIDSpeed = 0.3;
                if(run1 == false){  
                    xTarget = false;
                    run1 = true;
                }    
                xPos = 52000;
                if(xTarget == true){
                    state = 6.5;
                    run1 = false;
                }
            } 
            if(state == 6.5){
                if(run1 == false){
                    timer.reset();
                    run1 = true;
                }
                if(timer.seconds() > 0.15){
                    state = 7;
                    run1 = false;
                }
            }
            //Push 1 to OZ
            if(state == 7){
                override = false;
                if(run1 == false){
                    yTarget = false;
                    run1 = true;
                }
                yPos = 37000;
                if(yTarget == true){
                    state = 12;
                    run1 = false;
                }
            }
            
            /////////////////////////////////
            
            
             if(state == 8){
                override = false;
                if(run1 == false){
                    yTarget = false;
                    run1 = true;
                }
                yPos = 24000;
                if(yTarget == true){
                    state = 9;
                    run1 = false;
                }
            }
             //Move left to sample 2
            if(state == 9){
                if(run1 == false){  
                    xTarget = false;
                    run1 = true;
                }    
                xPos = 55000;
                if(xTarget == true){
                    state = 10;
                    run1 = false;
                }
            } 
            
            if(state == 10){
                if(run1 == false){
                    timer.reset();
                    run1 = true;
                }
                if(timer.seconds() > 0.15){
                    state = 11;
                    run1 = false;
                }
            }
            
                //Push 2 to OZ
            if(state == 11){
                override = false;
                if(run1 == false){
                    yTarget = false;
                    run1 = true;
                }
                yPos = 37000;
                if(yTarget == true){
                    state = 12;
                    run1 = false;
                }
            }//Move forward to clear sample
             if(state == 12){
                override = false;
                if(run1 == false){
                    yTarget = false;
                    run1 = true;
                }
                yPos = 34000;
                if(yTarget == true){
                    state = 13;
                    run1 = false;
                }
            }
            
            
            ///////////////////////////
            
            //Move left to clear sample
            if(state == 13){
                xPIDSpeed = 0.3;
                if(run1 == false){  
                    xTarget = false;
                    run1 = true;
                }    
                xPos = 52000;
                claw.setPosition(clawOpen);
                if(xTarget == true){
                    state = 14;
                    run1 = false;
                }
            } //Move back against the wall to collect
            if(state == 14){
                override = false;
                if(run1 == false){
                    yTarget = false;
                    run1 = true;
                }
                if(sensorDistanceTwo.getDistance(DistanceUnit.CM) < 5){
                    yTarget = true;
                }
                yPos = 40000;
                claw.setPosition(clawOpen);
                if(yTarget == true){
                    state = 15;
                    run1 = false;
                }
            }//Setup
            if(state == 15){
                
                liftPos = 0;
                liftArm.setPosition(liftArmCollect);
                claw.setPosition(clawClose);
                state = 16;
                leftFrontDrive.setPower(0);
                leftBackDrive.setPower(0);
                rightFrontDrive.setPower(0);
                rightBackDrive.setPower(0);
        }    
            //Delay, the close claw
            
            if(state == 16){
                leftFrontDrive.setPower(0);
                leftBackDrive.setPower(0);
                rightFrontDrive.setPower(0);
                rightBackDrive.setPower(0);
                lift.setTargetPosition(liftPos);
                lift.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                claw.setPosition(clawClose);
                sleep(500);
                claw.setPosition(clawClose);
                sleep(200);
                state = 16.5;
            }
            if(state == 16.5){
                override = false;
                if(run1 == false){
                    yTarget = false;
                    xOverride = true;
                    run1 = true;
                }
                yPos = 38000;
                if(yTarget == true){
                    state = 17;
                    run1 = false;
                    xOverride = false;
                }
            }
            
            //Move to submersible
            if(state == 17){
                if(run1 == false){  
                    xTarget = false;
                    yTarget = false;
                    run1 = true;
                }    
                xPos = 37000;
                yPos = 34000;
                if(xTarget == true && yTarget == true){
                    run1 = false;
                    state = 18;
                }
            }
            //Move to scoring position **CHECK POSITIONS**
           if(state == 18){
                if(run1 == false){
                    yTarget = false;
                    run1 = true;
                }
                yPos = 28000;
                if(yTarget == true || touchSensor.getState() == false){
                    override = true;
                    axial = 0;
                    lateral = 0;
                    state = 19;
                    run1 = false;
                }
            }
            
             if(state == 19){
                liftPos = 50;
                run3 = false;
                run4 = false;
                run5 = false;
                run6 = false;  
                run7 = false; 
                run8 = false;
                run9 = false;
                timer.reset();
                state = 19.5;
            }
            if(state == 19.5){
                if(run9 == false){
                    extendPos = -4;
                    claw.setPosition(clawClose);
                    //sleep(250);
                    liftArm.setPosition(liftArmDown);
                    touch.setPosition(touchRest);
                    run9 = true;
                }
                 if(timer.seconds() > 0.450 && run3 == false && run9 == true){
                    
                    liftPos = 400;
                    lift.setTargetPosition(liftPos);
                    lift.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    run3 = true;
                 }
                 if(timer.seconds() > 0.650 && run4 == false && run3 == true){
                    touch.setPosition(touchScore);
    
                   // sleep(600);
                    
                    liftArm.setPosition(liftArmUp);
                    run4 = true;
                 }
                 if(timer.seconds() > 1.250 && run5 == false && run4 == true){
                    liftPos = liftDown;
                    lift.setTargetPosition(liftPos);
                    lift.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    run5 = true;
                 }
                 if(timer.seconds() > 1.450 && run6 == false && run5 == true){
                    claw.setPosition(clawOpen);
                    run6 = true;
                 }
                 if(timer.seconds() > 1.500 && run7 == false && run6 == true){
                    liftArm.setPosition(liftArmCollect);
                    run7 = true;
                    state = 20;
                    override = false;
                 }
            }
           /* if(state == 20){
                 if(run1 == false){  
                    yTarget = false;
                    timer.reset();
                    run1 = true;
                    
                } 
                if(sensorDistanceTwo.getDistance(DistanceUnit.CM) < 5){
                    yTarget = true;
                }
                //Move back against the wall to grab specimen
                yPos = 40000;
                if(yTarget == true){
                    run1 = false;
                    state = 22;
                }
            }*/
          
          
            if(state == 20){
                if(run1 == false){  
                    xTarget = false;
                    yTarget = false;
                    timer.reset();
                    run1 = true;
                    run2 = true;
                } 
                if(sensorDistanceTwo.getDistance(DistanceUnit.CM) < 5){
                    yTarget = true;
                }
                if(sensorDistance.getDistance(DistanceUnit.CM) < 1000){
                    xTarget = true;
                }
                //Move back against the wall to grab specimen
                yPos = 40000;
                xPos = 58000;
                if(timer.seconds() > 0.5 && run2 == true){
                    run2 = false;
                    xPos = 58000;
                }
                if(xTarget == true && yTarget == true){
                    run1 = false;
                    state = 21;
                }
            }
             if(state == 21){
                
                liftPos = 0;
                liftArm.setPosition(liftArmCollect);
                claw.setPosition(clawOpen);
                state = 22;
                run1 = false;
        }
            //Delay, the close claw
            
            /*if(state == 22){
                timer.reset();f
                if(run1 = false){
                    run3 = true;
                    run1 = true;
                }
                if(timer.seconds() > 0.3 && run3 == true){
                    run3 = false;
                    run1 = false;
                    claw.setPosition(clawClose);
                    state = 23;
                }
            }*/
            if(state == 22){
                leftFrontDrive.setPower(0);
                leftBackDrive.setPower(0);
                rightFrontDrive.setPower(0);
                rightBackDrive.setPower(0);
                lift.setTargetPosition(liftPos);
                lift.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                claw.setPosition(clawClose);
                sleep(500);
                claw.setPosition(clawClose);
                sleep(200);
                state = 24;
            }
            
            //Move forward slightly
          /*  if(state == 23){
                if(run1 == false){
                    override = false;
                    xOverride = false;
                    yOverride = false;
                    yTarget = false;
                    run1 = true;
                }
                yPos = 38000;
                if(yTarget == true){
                    state = 25;
                    run1 = false;
                }
            }*/
            
            //Move to submersible
             /* if(state == 24){
                if(run1 == false){  
                    xTarget = false;
                    yTarget = false;
                    run1 = true;
                }    
                xPos = 40000;
                yPos = 34000;
                if(xTarget == true && yTarget == true){
                    run1 = false;
                    state = 25;
                }
            }*/
            if(state == 24){
                if(run1 == false){
                    override = false;
                    xOverride = false;
                    yOverride = false;
                    xTarget = false;
                    run1 = true;
                }
                xPos = 36000;
                if(xTarget == true){
                    run1 = false;
                    state = 26;
                }
            }
            //Move to scoring position **CHECK POSITIONS**
           if(state == 26){
                if(run1 == false){
                    yTarget = false;
                    run1 = true;
            }
            yPos = 28000;
                if(yTarget == true || touchSensor.getState() == false){
                    override = true;
                    axial = 0;
                    lateral = 0;
                    state = 27;
                    run1 = false;
                }
            }
            if(state == 27){
                liftPos = 50;
                run3 = false;
                run4 = false;
                run5 = false;
                run6 = false;  
                run7 = false; 
                run8 = false; 
                run9 = false;
                timer.reset();
                state = 28;
            }
            if(state == 28){
                if(run9 == false){
                    extendPos = -4;
                    claw.setPosition(clawClose);
                    //sleep(250);
                    liftArm.setPosition(liftArmDown);
                    touch.setPosition(touchRest);
                    run9 = true;
                }
                 if(timer.seconds() > 0.450 && run3 == false){
                    
                    liftPos = 400;
                    lift.setTargetPosition(liftPos);
                    lift.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    run3 = true;
                 }
                 if(timer.seconds() > 0.650 && run4 == false && run3 == true){
                    touch.setPosition(touchScore);
    
                   // sleep(600);
                    
                    liftArm.setPosition(liftArmUp);
                    run4 = true;
                 }
                 if(timer.seconds() > 1.250 && run5 == false && run4 == true){
                    liftPos = liftDown;
                    lift.setTargetPosition(liftPos);
                    lift.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    run5 = true;
                 }
                 if(timer.seconds() > 1.450 && run6 == false && run5 == true){
                    claw.setPosition(clawOpen);
                    run6 = true;
                 }
                 if(timer.seconds() > 1.500 && run7 == false && run6 == true){
                    liftArm.setPosition(liftArmCollect);
                    run7 = true;
                    state = 29;
                    override = false;
                 }
            }
            if(state == 29){
                override = true;
            }
            
            




                /*
            if(state == 1){
                yTarget = false;
                yPos = -15000;
                if(yTarget == true){
                    state = 2;
                }
            }*/


            
            
            
            
            


            
            //Axial -1 is backwards
            //Axial 1 is forwards
            //Y deadwheel positive tick number is backwards due to reversed motor direction, and vice versa
            
            //Position 3: X: 8,000 Y: -16,000
            
            //Position 6: X: 11,500 Y: -16,000
            
            //Position 1: X: 4,000 Y: 0
             //END OF COMMENT
            
            
            
           
            telemetry.addData("Status", "Run Time: " + runtime.toString());
     
            telemetry.addData("dist sensor 1", String.format("%.01f cm", sensorDistance.getDistance(DistanceUnit.CM)));
            telemetry.addData("range 2", String.format("%.01f cm", sensorDistanceTwo.getDistance(DistanceUnit.CM)));


            telemetry.addData("Y-Travel", leftFrontDrive.getCurrentPosition());
            telemetry.addData("X-Travel", rightBackDrive.getCurrentPosition());
            telemetry.addData("State", state);
            telemetry.addData("lift", lift.getCurrentPosition());
            telemetry.addData("ySpeed", ySpeed);


            telemetry.addData("xSpeed", xSpeed);
            telemetry.addData("yawSpeed", yawSpeed); 
            telemetry.addData("yPos", yPos);
            telemetry.addData("xPos", xPos);
            telemetry.addData("lateral", lateral);
            telemetry.addData("axial", axial);
            telemetry.addData("yaw", yaw);
            telemetry.addData("run1", run1);
            
            telemetry.addData("xTarget", xTarget);
            telemetry.addData("yTarget", yTarget);






            angles   = getAngles();
            telemetry.addData("1", "angles.firstAngle " + angles.firstAngle);


            telemetry.update();
            
             }    
        
    }
     
    //IMU function
    Orientation getAngles() {
        // Too much to type everytime I want to get a new IMU number, so made a function
        return imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.DEGREES);
    }
            
}