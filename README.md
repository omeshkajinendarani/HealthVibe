# HealthVibe - Daily Health & Water Intake Tracker

**Course:** HICT 31033 - Mobile Application Development  
**Student Name:** P.G.O.J. Kaushalya  
**Student Number:** GWU/HICT/2022/63  

## Overview
HealthVibe is a native Android application built with Java and XML that helps students, professionals, and everyday users monitor their daily water intake and physical fitness activities.

## Key Features Implemented
1. **User Profile Setup (Explicit Intent):** Captures user name, daily water goal (ml), and activity goal on `MainActivity` and passes them via `Intent` extras to `DashboardActivity`.
2. **Daily Intake Directory (RecyclerView):** Displays logged hydration and fitness entries (`Morning Water - 500ml`, `Noon Water - 1000ml`, `Walk - 30 Mins`, plus quick-log buttons) using `IntakeAdapter`.
3. **Hydration Progress Summary View:** Selecting any entry opens `SummaryActivity`, showing daily completion percentage, a `ProgressBar`, selected entry details, and tailored hydration advice.
4. **Options Menu & Reset Alerts:** Toolbar menu supporting **Reset Daily Logs**, **Edit Profile / Goal**, **About HealthVibe**, and **Exit App** with `AlertDialog` confirmations.
5. **Public Health Resource Linkage (Implicit Intent):** Launches the official World Health Organization (WHO) hydration & health guidelines web portal using `Intent.ACTION_VIEW`.

## How to Run
1. Extract `HealthVibe-Android-Project.zip`.
2. Open Android Studio -> **File > Open** -> Select the extracted `HealthVibe` folder.
3. Wait for Gradle Sync to finish and run on an Android Emulator or physical device (API 24+).
