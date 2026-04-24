# Web - CURA Healthcare Service Automation

This repository contains an automated testing project for the **CURA Healthcare Service** demo application. The project is built using **Katalon Studio** and follows industry-standard automation practices.

## 🚀 Project Overview

The objective of this project is to provide a robust automated testing suite for the [CURA Healthcare Service](https://katalon-demo-cura.herokuapp.com/) web application. It covers critical user flows such as authentication, appointment booking, and history tracking.

## 🛠️ Tech Stack

- **Tool:** [Katalon Studio](https://www.katalon.com/)
- **Language:** Groovy
- **Architecture:** Page Object Model (POM) using Custom Keywords
- **Build Tool:** Gradle

## 📂 Project Structure

- **Keywords/**: Implements the Page Object Model (POM). Each page (Login, Appointment, etc.) has its own Groovy class defining its actions and validations.
- **Object Repository/**: Stores UI elements (locators) for the web application, organized by page.
- **Test Cases/**: Contains functional test cases grouped by module:
  - `TS-001-Home`: Tests for the landing page.
  - `TS-002-DropDown`: Navigation and menu interactions.
  - `TS-003-Auth`: Authentication flows (Login/Logout).
  - `TS-004-Appointment`: Healthcare appointment booking process.
  - `TS-005-History`: Verification of booked appointments.
- **Scripts/**: The execution scripts for the test cases.
- **Test Suites/**: Collections of test cases for batch execution and reporting.
- **Profiles/**: Environment-specific configurations (e.g., `G_URL`, `G_USERNAME`, `G_PASSWORD`).

## 🧪 Key Features

- **Modular Design**: Easy to maintain and extend thanks to the POM architecture.
- **Reusability**: Common actions are abstracted into custom keywords.
- **Data-Driven Potential**: Configured to use Global Variables for environment switching.
- **Comprehensive Coverage**: Covers the full user journey from landing to appointment confirmation.

## ⚙️ Getting Started

1. **Prerequisites**:
   - Install [Katalon Studio](https://www.katalon.com/download/).
   - Clone this repository.
2. **Opening the Project**:
   - Open Katalon Studio.
   - Select `File > Open Project` and navigate to the cloned directory.
3. **Running Tests**:
   - Navigate to the `Test Suites` folder.
   - Open a Test Suite (e.g., `TS-003.ts`).
   - Click the **Run** button (select your preferred browser).

## 📊 Reporting

Katalon Studio automatically generates detailed reports after test execution, which can be found in the `Reports/` directory (not tracked in Git) or integrated with Katalon TestOps.

---
*Created for automated quality assurance of the CURA Healthcare Service.*
