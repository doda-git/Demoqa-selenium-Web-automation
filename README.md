# demoqa-selenium-automation

Automated UI testing framework for the [DemoQA Text Box page](https://demoqa.com/text-box), built using Selenium WebDriver and Java, following a layered Page Object Model (POM) design.

## 🛠 Tech Stack
- **Language:** Java (JDK 21)
- **Automation Tool:** Selenium WebDriver
- **Build Tool:** Maven
- **Test Framework:** TestNG
- **Reporting:** Allure Reports
- **Test Data Management:** Excel (Apache POI)
- **IDE:** Eclipse

## 📐 Framework Design
This project follows a **Layered Page Object Model (POM)** architecture for better maintainability and scalability:
- **Locators Layer** (`com.demoqa.locators`) — Web element locators
- **Pages Layer** (`com.demoqa.pages`) — Page Object classes with action methods
- **Utils Layer** (`com.demoqa.utils`) — Helper utilities (Excel reader, driver manager, screenshot capture, etc.)
- **Base Layer** (`com.demoqa.base`) — Base test setup/teardown configuration
- **Listeners Layer** (`com.demoqa.listeners`) — TestNG listeners (e.g., for screenshot-on-failure, reporting hooks)
- **Tests Layer** (`com.demoqa.tests`) — TestNG test classes
- **Data Layer** (`Test Case Report.xlsx`) — Excel-driven test cases and test data

## ✅ Features
- Data-driven testing using Excel for test inputs and expected results
- Allure reporting integrated for detailed, visual test execution reports
- **Automatic screenshot capture on test failure** via TestNG listeners, attached to Allure report
- Clean separation of concerns via layered POM
- Maven-based dependency management and build lifecycle

## 📋 Field Validation Coverage

### Full Name (Optional)
- Accepts standard real-world names (e.g., "John Smith", "María García")
- Allowed: letters (including accented/Unicode), spaces, hyphens, apostrophes
- Rejects special characters (`! @ # $ % ^ & * ( ) _ + = [ ] { } | ; : " , . < > ? /`)
- Rejects numeric digits
- Max length: 100 characters

### Email (Required)
- Mandatory field — form must not submit without a valid email
- Validates standard format: `user@domain.tld`
- Rejects malformed addresses (missing `@`, missing domain, spaces)
- Max length: 254 characters (per RFC 5321)

### Current Address (Optional)
- Accepts alphanumeric characters, spaces, and common punctuation (`, . - # /`)
- Supports multi-line input
- Max length: 500 characters

### Permanent Address (Optional)
- Same validation rules as Current Address
- Supports multi-line input
- Max length: 500 characters
## 📂 Project Structure
```demoqa-selenium-automation
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── com.demoqa.locators
│   │   │   ├── com.demoqa.pages
│   │   │   └── com.demoqa.utils
│   │   └── resources
│   └── test
│       ├── java
│       │   ├── com.demoqa.base
│       │   ├── com.demoqa.listeners
│       │   └── com.demoqa.tests
│       └── resources
│           └── Test Case Report.xlsx
├── allure-report
│   └── index.html
├── pom.xml
├── testng.xml
└── README.md
```
## 📊 Reporting
Test execution uses **Allure Reports** for step-by-step results, pass/fail summaries, and **automatic screenshots on failure** for quick debugging.

## ⚙️ Prerequisites
Before running the project, make sure you have:
- **JDK 21** installed and `JAVA_HOME` set
- **Apache Maven** installed and added to your system `PATH` (verify with `mvn -version`)
- **Allure Commandline** installed (to view reports — verify with `allure --version`)
- Firefox  (or your configured browser) installed, matching the WebDriver setup in the project

## 🧰 Tools & Dependency Versions

| Tool / Library | Version |
|---|---|
| Java (JDK) | 21 |
| Maven Compiler Plugin | 3.15.0 |
| Maven Surefire Plugin | 3.1.2 |
| Selenium Java | 4.44.0 |
| WebDriverManager | 6.3.0 |
| TestNG | 7.12.0 |
| Apache POI (poi-ooxml) | 5.4.1 |
| Log4j API | 2.25.2 |
| Log4j Core | 2.25.2 |
| Log4j SLF4J2 Bridge | 2.25.2 |
| Allure TestNG | 2.25.0 |
| Allure Maven Plugin | 2.12.0 |
| AspectJ Weaver | 1.9.20 |

## 🚀 How to Run
```bash
git clone https://github.com/doda-git/Demoqa-selenium-Web-automation.git
cd demoqa-selenium-automation
mvn clean test
```

To generate and view the Allure report after execution:
```bash
allure generate target/allure-results --clean -o allure-report
```