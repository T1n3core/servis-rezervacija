# IT Service Reservation – Android App

## About the Project

This project was developed as part of **Mobile Application Development** (Assignment 8). The goal is to create a demonstration mobile application for booking IT device servicing and repair appointments. 

The application allows users to select a device type (Computer, Smartphone, or Printer), enter contact details, describe the issue, pick a service type, choose an appointment date and time, select a preferred contact method, and confirm the request via a summary dialog.

The application is developed in **Java** using **Android Studio**, with the user interface defined in XML.

## Features

- **Device Selection Screen (`MainActivity`)**:
  - Displays three interactive device categories: Computer, Smartphone, and Printer.
  - Passes the selected device type to the reservation form using explicit `Intent` extras (`putExtra`).
- **Reservation Form (`RezervacijaActivity`)**:
  - **Scrollable Form (`ScrollView`)**: Ensures all fields remain accessible and user input is preserved when scrolling or when the soft keyboard is displayed.
  - **Contact Information**: `EditText` fields for Full Name, Email Address, and Phone Number with appropriate input types and hints.
  - **Device & Issue Details**: Service type selection using a `Spinner` (Diagnostics, Repair, Upgrade, Other) populated from a string array in `strings.xml`, combined with a multi-line problem description field.
  - **Date and Time Pickers**: Interactive `DatePicker` and `TimePicker` dialogs with built-in validation ensuring appointment dates are not set in the past.
  - **Preferred Contact Method**: `RadioGroup` allowing selection between Email, Phone Call, and SMS, with instant feedback via `Toast`.
- **Validation & Confirmation**:
  - Comprehensive form validation checking for mandatory fields and valid appointment timing.
  - Reservation summary displayed using an `AlertDialog.Builder` with **Confirm** and **Cancel** options.
  - Success notification upon confirmation.

## Technologies Used

- **Language:** Java
- **IDE:** Android Studio
- **UI Design:** XML, Material Design Components (`MaterialCardView`, `TextInputLayout`, `Button`)
- **Platform:** Android
- **Core Components:** `Activity`, `Intent`, `ScrollView`, `Spinner`, `DatePickerDialog`, `TimePickerDialog`, `AlertDialog`, `RadioGroup`, `Toast`

## Application Structure

The application consists of the following key files and classes:

- `MainActivity.java` – Displays the device selection screen and handles navigation to the reservation activity.
- `RezervacijaActivity.java` – Manages the reservation form logic, input validation, date/time pickers, contact method selection, and the confirmation summary dialog.
- `activity_main.xml` – Layout definition for the device selection screen.
- `activity_rezervacija.xml` – Layout definition for the scrollable reservation form.
- `strings.xml` – Centralized repository for all user-visible strings, labels, hints, and the service types array.
- `AndroidManifest.xml` – Registers the application's activities and configures window soft input modes.
- `ic_computer.xml`, `ic_phone.xml`, `ic_printer.xml` – Vector drawables representing the service device options.

## How It Works

1. Launch the application to display `MainActivity`.
2. Tap on one of the device cards (**Computer**, **Smartphone**, or **Printer**).
3. The application launches `RezervacijaActivity` and passes the selected device type, which is displayed in the form header.
4. Fill in your contact details (Name, Email, Phone).
5. Select the service type from the dropdown (`Spinner`) and describe the issue.
6. Tap **Select Date** and **Select Time** to pick a valid future appointment date and time.
7. Choose your preferred contact method (**Email**, **Phone Call**, or **SMS**).
8. Tap **Confirm Reservation** to trigger input validation.
9. Review your reservation details in the summary dialog and click **Confirm** to complete the submission.

## Navigation and Data Transfer

The application uses Android `Intent` objects to navigate between activities. 

The selected device type string is attached to the intent using `putExtra()` in `MainActivity` and retrieved in `RezervacijaActivity` using `getStringExtra()`, ensuring the reservation form is dynamically customized for the chosen device.

## Installation and Setup

1. Clone this repository:

   ```bash
   git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
   ```

2. Open **Android Studio**.
3. Select **Open** and choose the cloned project folder.
4. Wait for Gradle to finish syncing.
5. Start an Android emulator or connect an Android device.
6. Click **Run** to build and launch the application.

Replace `YOUR-USERNAME` and `YOUR-REPOSITORY` with your GitHub username and repository name.

## Learning Objectives

This assignment provides practical experience with:

- Creating and managing multi-activity Android applications.
- Passing data between activities using `Intent` extras (`putExtra` / `getStringExtra`).
- Designing scrollable, responsive forms (`ScrollView`, `adjustResize`).
- Implementing user input controls such as `Spinner`, `RadioGroup`, `DatePickerDialog`, and `TimePickerDialog`.
- Implementing robust input validation and error handling (`setError`, `Toast`).
- Presenting modal information and user choices using `AlertDialog.Builder`.
- Designing accessible UI layouts with vector graphics and semantic descriptions in XML.
