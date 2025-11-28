CURA Healthcare Service Manual Test and Automation 
website link: https://katalon-demo-cura.herokuapp.com


An automated testing script developed using Selenium WebDriver and Java to validate the core functionalities of the CURA Healthcare Demo Service. This project demonstrates end-to-end (E2E) test automation, covering login security, form manipulation, and validation assertions.

🚀 Features

Browser Configuration: Uses ChromeOptions to disable password managers, notification popups, and sandbox mode for a clean test environment.

Dynamic Waits: Implements WebDriverWait (Explicit Waits) to handle asynchronous page loads and dynamic elements reliably.

End-to-End Workflow:

Secure Login: Automates authentication with valid credentials.

Form Interaction: Handles dropdowns (Select class), radio buttons, and checkboxes.

Date Picker: Navigates complex table-based date pickers using XPath.

Validation: Asserts successful booking by verifying the confirmation header.

🛠️ Prerequisites

Java Development Kit (JDK) 8 or higher

Selenium WebDriver (v4.x recommended)

Google Chrome & Compatible ChromeDriver

⚙️ Setup & Usage

Clone the repository:

git clone [https://github.com/Sadman-Chowdhury/cura-healthcare-automation.git](https://github.com/Sadman-Chowdhury/cura-healthcare-automation.git)

Configure WebDriver Path:
Open full_script.java and update the System.setProperty line with the path to your local chromedriver:

System.setProperty("webdriver.chrome.driver", "C:/path/to/your/chromedriver.exe");


Run the Script:
Compile and run the full_script class as a Java Application.

🧪 Automated Test Scenarios

ID      Scenario                                           Status

TC_01   Verify Page Title & Access                         ✅ Pass

TC_02   Validate Login with Valid Credentials              ✅ Pass

TC_03   Book Appointment (Facility, Readmission, Program)  ✅ Pass

TC_04   Verify Appointment Confirmation Page               ✅ Pass



📋 Manual Testing Suite

In addition to automation, a comprehensive manual testing suite was executed. The manual test cases are documented in cura-healthcare-manual-testing.xlsx.

Scope of Testing:

Login Module: Validation of valid credentials, blank fields, and invalid combinations.

Appointment Booking: Functional testing of facility selection, date picking, and commenting.

Menu Navigation: verification of access control before and after login.

🐛 Bug Reports (Key Findings)

During manual execution, the following issues were identified and logged:

Test ID      Module       Scenario                          Actual Result                                                                        Severity

Log_In_02    Login        Verify blank username/password    System showed "Your username is invalid!" instead of specific blank error message.   Medium

booking_03   Booking      Verify invalid date selection     User is able to book appointments for past dates (e.g., 09/09/2025).                 High

menu_03      Navigation   Verify Profile page content       Profile page displays "Under construction" instead of user details.                  Medium

📂 Project Structure

src/
└── selenium_scripts/
    └── full_script.java  # Main execution logic

