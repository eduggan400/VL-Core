# VL-Core | FTC Team 20197 Codebase

> **NOTICE:** This repository contains the public FTC SDK for the BIOBUZZ (2026-2027) competition season[cite: 1], enhanced with **VL-Core**—our advanced, custom control library built for precision turret tracking, robust mecanum drive management, and automated safety routines.

---

## 🚀 Welcome to VL-Core
**VL-Core** is Team 20197’s open-source software framework designed to provide robust, jitter-free control for competitive FTC robots featuring turreted shooters, Limelight vision integration, and mecanum drivebases.

### Key Features & Custom Modules
* **Advanced Mecanum Drivetrain & Tuner**
  * Precision field-oriented/standard mecanum math with stick deadzones to eliminate phantom drift.
  * Includes `MecanumDirectionTuner.java`, an interactive diagnostic utility enabling live motor direction toggling and instant code generation directly on the Driver Station.
* **Vision-Guided Smooth Turret Control**
  * Driven by a goBILDA 1150 RPM motor with a 2.75:1 external gear reduction.
  * Implements a low-pass filter (`smoothedTx`) on Limelight 3A data to completely eliminate micro-twitches and camera noise.
  * Features proportional (P) tracking paired with a friction feedforward term (`MIN_TURRET_POWER`) for buttery-smooth target locking.
  * Includes chassis-turn feedforward compensation to instantly counter-rotate the turret when spinning the chassis.
* **Cable-Loop Wire Protection & Auto-Unwind**
  * Enforces strict $\pm150^\circ$ software soft limits to protect internal cabling tethered through the 105mm center bore.
  * Automatic $300^\circ$ unwind routine that detects when the turret pins against a soft limit and whips around safely to re-acquire targets without driver intervention.
* **Pre-Match Diagnostic HUD & Controls Guide**
  * Real-time initialization checks for battery voltage, motor connectivity, Limelight target locks, and zero-point alignment.
  * Live match HUD displaying weapons-free states, spooling RPMs, active turret tracking modes, and gamepad control instructions.

---

## 🎮 Operator Control Guide (Gamepad Mapping)

| Device / Button | Function |
| :--- | :--- |
| **Gamepad 1 (Drive)** | Left Stick: Axial/Lateral Move & Strafe \| Right Stick: Turn (`ROTATION_MULTIPLIER = 0.6`) |
| **Gamepad 2 (Shooter / Intake)** | Right Bumper: Toggle Shooter Flywheel \| Y Button: Toggle Auto-RPM \| D-Pad Up/Down: Manual RPM Tuning |
| **Gamepad 2 (Turret)** | Left Bumper: Toggle Auto-Lock \| X Button: Recenter Turret ($0^\circ$) \| Left/Right Triggers: Manual Aim Override |
| **Gamepad 2 (Intake)** | A Button: Intake In (80%) \| B Button: Reverse (-80%) |

---

# Standard FTC SDK Documentation & Information

## Welcome!
This GitHub repository contains the source code that is used to build an Android app to control a *FIRST* Tech Challenge competition robot. To use this SDK, download/clone the entire project to your local computer[cite: 1].

## Requirements
To use this Android Studio project, you will need Android Studio Narwhal 3 Feature Drop or later[cite: 1].

To program your robot in Blocks or OnBot Java, you do not need Android Studio[cite: 1].

## Getting Started
If you are new to robotics or new to the *FIRST* Tech Challenge, then you should consider reviewing the FTC Blocks Tutorial to get familiar with how to use the control system:
* [FTC Blocks Online Tutorial](https://ftc-docs.firstinspires.org/programming_resources/blocks/Blocks-Tutorial.html)[cite: 1]

Even if you are an advanced Java programmer, it is helpful to start with the FTC Blocks tutorial, and then migrate to the OnBot Java Tool or to Android Studio afterwards[cite: 1].

## Downloading the Project
If you are an Android Studio programmer, there are several ways to download this repo. Note that if you use the Blocks or OnBot Java Tool to program your robot, then you do not need to download this repository[cite: 1].

* If you are a git user, you can clone the most current version of the repository:
  ```bash
  git clone [https://github.com/FIRST-Tech-Challenge/FtcRobotController.git](https://github.com/FIRST-Tech-Challenge/FtcRobotController.git)
  ```[cite: 1]
* Or, if you prefer, you can use the "Download Zip" button available through the main repository page. Downloading the project as a .ZIP file will keep the size of the download manageable[cite: 1].
* You can also download the project folder (as a `.zip` or `.tar.gz` archive file) from the Downloads subsection of the [Releases](https://github.com/FIRST-Tech-Challenge/FtcRobotController/releases) page for this repository[cite: 1].
* The Releases page also contains prebuilt APKs[cite: 1].

Once you have downloaded and uncompressed your folder, you can use Android Studio to import the folder ("Import project (Eclipse ADT, Gradle, etc.)")[cite: 1].

## Getting Help
### User Documentation and Tutorials
*FIRST* maintains online documentation with information and tutorials on how to use the *FIRST* Tech Challenge software and robot control system. You can access this documentation using the following link:
* [FIRST Tech Challenge Documentation](https://ftc-docs.firstinspires.org/index.html)[cite: 1]

Note that the online documentation is an "evergreen" document that is constantly being updated and edited[cite: 1].

### Javadoc Reference Material
The Javadoc reference documentation for the FTC SDK is available online at the [FTC Javadoc Documentation](https://javadoc.io/doc/org.firstinspires.ftc)[cite: 1].

### Online User Forum
For technical questions regarding the Control System or the FTC SDK, please visit the [FIRST Tech Challenge Community](https://ftc-community.firstinspires.org/)[cite: 1].

### Sample OpModes
This project contains a large selection of Sample OpModes (robot code examples) which can be cut and pasted into your `/teamcode` folder to be used as-is, or modified to suit your team's needs[cite: 1].
* **Samples Folder:** `/FtcRobotController/src/main/java/org/firstinspires/ftc/robotcontroller/external/samples`[cite: 1]

---

# Release Information

## Version 12.0 (20260907-090034)
### Breaking Changes
* The new AprilTag Cluster capability breaks legacy AprilTag OpModes resulting in compile errors for software that uses `AprilTagDetection` objects in both Android Studio and OnBot Java[cite: 1].
  * Legacy AprilTag OpModes must be updated to check whether the returned AprilTag is a cluster or singleton, and cast the returned detection into the correct type to access its elements[cite: 1]:
    ```java
    for (AprilTagDetection detection : currentDetections) {
      if (detection instanceof AprilTagSingleDetection) {
        AprilTagSingleDetection singleDet = (AprilTagSingleDetection) detection;
        // Do single Tag processing here  
      } else {
        AprilTagClusterDetection clusterDet = (AprilTagClusterDetection) detection;
        // Do cluster Tag processing here  
      }
    }
    ```[cite: 1]
  * For more information see [FTC Docs - AprilTag Clusters](https://ftc-docs.firstinspires.org/apriltag-clusters)[cite: 1].

### Enhancements
* Adds a tree view for robot configurations ([issue 1821](https://github.com/FIRST-Tech-Challenge/FtcRobotController/issues/1821))[cite: 1].
* Gamepad indicators on the Driver Station are now colored orange if connected to the Android generic gamepad driver instead of the Driver Station's usermode USB driver[cite: 1].
* Updated AprilTag Library for BIOBUZZ. `getCurrentGameTagLibrary()` now returns BIOBUZZ tags[cite: 1].
  * In BIOBUZZ, the Origin of each cluster is located in the center of the Cell opening for easy aiming[cite: 1].
  * Note: Since BIOBUZZ AprilTags move, they are not suitable for absolute Field Localization[cite: 1].
* Supports OctoQuad MK2 firmware v3.1.0, adding diagnostics parameters for IMU and MCU uptime[cite: 1].

### Bug Fixes
* Fixes issue [2078](https://github.com/FIRST-Tech-Challenge/FtcRobotController/issues/2078) where battery voltage was not updated on driver station if OpMode did not send any telemetry[cite: 1].

---

*(For older release notes including Versions 11.2, 11.1, 11.0, 10.3, and earlier, please refer to git history or previous releases).*[cite: 1]