# 🚀 OrangeHRM End-to-End QA Automation Framework

<div align="center">

### Enterprise-Level Software Testing Portfolio Project

**Selenium • TestNG • Cucumber • Jenkins • Excel Driven Testing • CI/CD**

![Java](https://img.shields.io/badge/Java-17-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.55.0-green)
![TestNG](https://img.shields.io/badge/TestNG-7.13.0-red)
![Cucumber](https://img.shields.io/badge/Cucumber-BDD-brightgreen)
![Maven](https://img.shields.io/badge/Maven-Build-blue)
![Jenkins](https://img.shields.io/badge/Jenkins-CI/CD-yellow)
![GitHub](https://img.shields.io/badge/GitHub-Version_Control-black)

</div>

---

# ▶️ Try the Demo

You need **Java 17 or newer** and **Google Chrome**. Maven downloads itself on the first run.

```bash
git clone https://github.com/ParthGawli37/Orangehrm-Automation.git
cd Orangehrm-Automation
./mvnw test          # Windows: mvnw.cmd test
```

Chrome opens and runs 10 scenarios, at least one from every module, in under a minute. Then open
`reports/extent/ExtentReport.html` to see each scenario with a screenshot.

| What to run | Command |
|---|---|
| Short demo (10 scenarios) | `./mvnw test` |
| All 40 scenarios (about a minute) | `./mvnw test -Pfull` |
| All 40 scenarios as Cucumber features | `./mvnw test -Pcucumber` |
| Without showing the browser | add `-Dheadless=true` |
| On the public OrangeHRM demo site | add `-Dsite=live` |
| In another browser | add `-Dbrowser=edge` or `-Dbrowser=firefox` |
| Only the scenarios you choose | add `-Dexecution.scenario=TS-LOGIN-001,TS-PIM-001` |
| Only critical scenarios | add `-Dexecution.scenario=all -Dexecution.priority=Critical` |

Every setting in `src/test/resources/config/config.properties` can be changed the same way.

### Built to keep working

- The tests run against a small practice site bundled in `src/test/resources/demo-site`, so they do not
  break when a public website changes, is down or is slow. The same page objects also run on the public site.
- The Maven version and every library version are fixed, so a later run uses the same code as today.
- Selenium finds the matching browser driver by itself. No driver path is stored in the project.
- A GitHub Actions workflow runs the demo on every change and once a month.

If a future Chrome is too new for the Selenium version used here, raise `selenium.version` in `pom.xml`.

Many scenarios check that the right page, form or table appears, not the whole workflow named in the
workbook. For example, TS-LEAVE-001 opens the leave list but does not submit a leave request.

---

# 📌 Project Overview

The OrangeHRM Automation Framework is a hybrid test automation framework developed using Java, Selenium WebDriver, TestNG, Cucumber BDD, Maven, Jenkins, and Excel-Driven Testing.

The framework was designed to simulate real-world QA Automation practices by covering the complete Software Testing Life Cycle (STLC) and Automation Testing Life Cycle (ATLC), including:

- Manual Testing
- Test Design & Documentation
- Selenium UI Automation
- Data-Driven Testing
- Cucumber BDD Automation
- Defect Management
- Reporting & Logging
- Jenkins CI/CD Integration
- GitHub Version Control

---

# 🎯 Project Objectives

- Perform End-to-End Testing of OrangeHRM
- Design and Execute Test Scenarios
- Create 120 Detailed Test Cases
- Implement Page Object Model (POM)
- Build Data-Driven Automation Framework
- Implement Cucumber BDD Framework
- Generate Professional Reports
- Integrate Automation with Jenkins
- Maintain Project using GitHub
- Demonstrate Industry QA Practices

---

# 🌐 Application Under Test

### OrangeHRM Demo Application

**URL**

https://opensource-demo.orangehrmlive.com (with `-Dsite=live`)

By default the tests use the bundled practice site, which has the same modules.

### Modules Automated

✅ Login

✅ Dashboard

✅ Admin

✅ PIM

✅ Leave

✅ Directory

✅ Recruitment

✅ Logout

---

# 🏗 Framework Architecture

```text
                     Jenkins CI/CD
                            │
                            ▼

                      Maven Build
                            │
                            ▼

                 Test Execution Layer
      ┌─────────────────┼─────────────────┐
      ▼                 ▼                 ▼

 Excel Runner      TestNG Suite      Cucumber BDD
      │                 │                 │
      └─────────────────┼─────────────────┘
                        ▼

                Scenario Executors
                        │
                        ▼

                 Page Object Model
                        │
                        ▼

                   UI Components
                        │
                        ▼

                  Utility Layer
      Config │ Excel │ Waits │ Retry │ Logs
                        │
                        ▼

                 Reporting Layer
      Extent Reports │ Screenshots │ Logs
```

---

# 📂 Project Structure

```text
OrangeHRM-Automation
│
├── src
│
├── src/test/java
│   │
│   ├── base
│   │   ├── BaseTest.java
│   │   └── DriverFactory.java
│   │
│   ├── components
│   │   └── LeftMenuComponent.java
│   │
│   ├── executor
│   │   ├── BaseExecutor.java
│   │   ├── LoginExecutor.java
│   │   ├── DashboardExecutor.java
│   │   ├── AdminExecutor.java
│   │   ├── PIMExecutor.java
│   │   ├── LeaveExecutor.java
│   │   ├── DirectoryExecutor.java
│   │   ├── RecruitmentExecutor.java
│   │   ├── LogoutExecutor.java
│   │   └── ScenarioExecutor.java
│   │
│   ├── listeners
│   │   ├── TestListener.java
│   │   ├── RetryAnalyzer.java
│   │   └── AnnotationTransformer.java
│   │
│   ├── models
│   │   ├── TestCase.java
│   │   ├── TestScenario.java
│   │   └── ScenarioResult.java
│   │
│   ├── pages
│   │   ├── LoginPage.java
│   │   ├── DashboardPage.java
│   │   ├── AdminPage.java
│   │   ├── PIMPage.java
│   │   ├── LeavePage.java
│   │   ├── DirectoryPage.java
│   │   └── RecruitmentPage.java
│   │
│   ├── reports
│   │   └── ExtentManager.java
│   │
│   ├── runners
│   │   └── TestRunner.java
│   │
│   ├── steps
│   │   ├── Hooks.java
│   │   ├── LoginSteps.java
│   │   ├── DashboardSteps.java
│   │   ├── AdminSteps.java
│   │   ├── PIMSteps.java
│   │   ├── LeaveSteps.java
│   │   ├── DirectorySteps.java
│   │   ├── RecruitmentSteps.java
│   │   └── LogoutSteps.java
│   │
│   ├── tests
│   │   ├── LoginTest.java
│   │   ├── PIMTest.java
│   │   └── ExcelDrivenRunner.java
│   │
│   └── utils
│       ├── ConfigReader.java
│       ├── DemoSite.java
│       ├── ExcelUtil.java
│       ├── TestCaseReader.java
│       ├── PriorityUtil.java
│       ├── ElementActions.java
│       ├── WaitUtil.java
│       ├── ScreenshotUtil.java
│       ├── FailureManager.java
│       └── RandomDataUtil.java
│
├── src/test/resources
│   │
│   ├── config
│   │   └── config.properties
│   │
│   ├── demo-site
│   │   └── index.html
│   │
│   ├── features
│   │   ├── Login.feature
│   │   ├── Dashboard.feature
│   │   ├── Admin.feature
│   │   ├── PIM.feature
│   │   ├── Leave.feature
│   │   ├── Directory.feature
│   │   ├── Recruitment.feature
│   │   └── Logout.feature
│   │
│   ├── testdata
│   │   └── OrangeHRM_QA_Testing_Workbook_120cases.xlsx
│   │
│   ├── log4j2.xml
│   ├── testng.xml
│   └── testng-cucumber.xml
│
├── reports
├── logs
├── target
├── test-output
│
├── Jenkinsfile
├── pom.xml
└── README.md
```

---

# 🛠 Technology Stack

| Category | Technology |
|-----------|------------|
| Programming Language | Java 17 |
| Build Tool | Maven |
| UI Automation | Selenium WebDriver |
| Framework | TestNG |
| BDD Framework | Cucumber |
| Reporting | Extent Reports |
| Logging | Log4j2 |
| Data Driven Testing | Apache POI |
| Version Control | Git |
| Repository Management | GitHub |
| CI/CD | Jenkins |

---

# 🧪 Framework Features

### Selenium Automation

- Page Object Model (POM)
- Reusable Components
- Explicit Wait Strategy
- Screenshot Capture
- Retry Mechanism
- Config Driven Execution

### Excel Driven Framework

- Scenario Selection via Excel
- Priority Based Execution
- Centralized Test Data Management
- Automated Scenario Mapping

### Cucumber BDD

- Feature Files
- Step Definitions
- Hooks
- Scenario Execution
- BDD Reporting

### TestNG Framework

- Suite Execution
- Listeners
- Retry Logic
- Test Reporting

### Reporting

- Extent Reports
- Execution Logs
- Screenshots
- Pass/Fail Summary

### CI/CD

- Jenkins Integration
- Automated Builds
- Scheduled Execution
- Report Publishing

---

# 📊 Test Coverage

| Metric | Count |
|----------|---------|
| Test Scenarios | 40 |
| Test Cases | 120 |
| Modules Covered | 8 |
| Automation Framework | Selenium + TestNG |
| BDD Framework | Cucumber |
| Reporting | Extent Reports |
| CI/CD Tool | Jenkins |

---

# 📈 Generated Reports

The framework automatically generates:

- Extent Report
- Execution Logs
- Failure Screenshots
- TestNG Reports
- Cucumber Reports

Report Locations:

```text
reports/
logs/
test-output/
target/
```

---

# 🔄 CI/CD Workflow

```text
Developer Commit
        │
        ▼

GitHub Repository
        │
        ▼

Jenkins Trigger
        │
        ▼

Checkout Source Code
        │
        ▼

Maven Build
        │
        ▼

Execute Test Suite
        │
        ▼

Generate Reports
        │
        ▼

Publish Results
```

---

# 🎓 QA Concepts Demonstrated

- Software Testing Life Cycle (STLC)
- Automation Testing Life Cycle (ATLC)
- Page Object Model (POM)
- Data-Driven Testing
- Hybrid Framework Design
- BDD Automation
- Defect Management
- Reporting & Analytics
- Continuous Integration
- Agile Testing Practices

---

# 👨‍💻 Author

## Parth Gawli

QA Automation Engineer

### Skills Demonstrated

- Manual Testing
- Selenium WebDriver
- Java
- TestNG
- Cucumber
- Maven
- Jenkins
- Git & GitHub
- Excel Driven Automation
- Framework Design

---

# ⭐ About This Repository

This project was developed as a complete QA Automation Portfolio Project to demonstrate real-world testing practices, framework design principles, and automation engineering skills expected from QA Engineers, Automation Test Engineers, and SDET professionals.

If you found this project useful, consider giving it a ⭐ on GitHub.
