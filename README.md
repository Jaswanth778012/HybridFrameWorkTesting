# 🛒 TutorialNinja Automation Framework

A robust Selenium Automation Framework built using:

- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)
- Data Driven Testing (DDT)
- Apache POI
- Extent Reports
- Log4j2
- Cross Browser Testing
- Parallel Execution

Application Under Test:

https://tutorialsninja.com/demo/index.php?route=common/home

---

# 🚀 Features

✅ Page Object Model Design Pattern  
✅ Cross Browser Testing  
✅ Parallel Execution  
✅ TestNG Grouping  
✅ Data Driven Testing using Excel  
✅ Screenshot Capture on Failure  
✅ Extent HTML Reports  
✅ Log4j2 Logging  
✅ Failed Test Re-Execution  
✅ Reusable Utility Methods  
✅ Configurable Framework using Properties File  

---

# 📁 Project Structure

```text
HDFTestingProject
│
├── src/test/java
│   │
│   ├── pageObjects
│   │   ├── BasePage.java
│   │   ├── HomePage.java
│   │   ├── RegistrationPage.java
│   │   ├── LoginPage.java
│   │   └── MyAccountPage.java
│   │
│   ├── testBase
│   │   └── BaseClass.java
│   │
│   ├── testCases
│   │   ├── AccountRegistrationTest.java
│   │   ├── LoginTest.java
│   │   └── LoginDataDrivenTest.java
│   │
│   └── utilities
│       ├── ExcelUtility.java
│       ├── DataProviders.java
│       └── ExtentReportUtility.java
│
├── src/test/resources
│   ├── config.properties
│   ├── log4j2.xml
│   ├── groups.xml
│   ├── testng.xml
│   └── crossBrowser.xml
│
├── testData
│   └── LoginData.xlsx
│
├── reports
├── screenshots
└── logs
```

---

# ⚙️ Technologies Used

| Technology | Version |
|---|---|
| Java | 17+ |
| Selenium | 4.3.9 |
| TestNG | 7.10.2 |
| Maven | Latest |
| Apache POI | 5.4.1 |
| Extent Reports | 5.0.9 |
| Log4j2 | 2.25.4 |

---

# 🔧 Maven Dependencies

Add these dependencies in `pom.xml`

```xml
<dependencies>

    <!-- Selenium -->

     <dependency>
    	<groupId>org.seleniumhq.selenium</groupId>
    	<artifactId>selenium-java</artifactId>
    	<version>4.39.0</version>
    	<scope>compile</scope>
	</dependency>

    <!-- TestNG -->

    <dependency>
    	<groupId>org.testng</groupId>
    	<artifactId>testng</artifactId>
    	<version>7.10.2</version>
    	<scope>test</scope>
	</dependency>

    <!-- Log4j -->

    <dependency>
    	<groupId>org.apache.logging.log4j</groupId>
    	<artifactId>log4j-api</artifactId>
    	<version>2.25.4</version>
    	<scope>compile</scope>
	</dependency>
	<dependency>
    	<groupId>org.apache.logging.log4j</groupId>
    	<artifactId>log4j-core</artifactId>
    	<version>2.25.4</version>
    	<scope>compile</scope>
	</dependency>

    <!-- Apache POI -->

    <dependency>
    	<groupId>org.apache.poi</groupId>
    	<artifactId>poi</artifactId>
    	<version>5.4.1</version>
    	<scope>compile</scope>
	</dependency>
	<dependency>
    	<groupId>org.apache.poi</groupId>
    	<artifactId>poi-ooxml</artifactId>
    	<version>5.4.1</version>
    	<scope>compile</scope>
	</dependency>

    <!-- Extent Reports -->

    <dependency>
    	<groupId>com.aventstack</groupId>
    	<artifactId>extentreports</artifactId>
    	<version>5.0.9</version>
    	<scope>compile</scope>
	</dependency>

    <!-- Commons IO -->

    <dependency>
        <groupId>commons-io</groupId>
        <artifactId>commons-io</artifactId>
        <version>2.16.1</version>
    </dependency>

</dependencies>
```

---

# ▶️ How To Run Tests

## Run Complete Suite

Run:

```text
testng.xml
```
---

## Run Parallel Cross Browser Tests

Run:

```text
crossBrowser.xml
```

---

## Run Groups File

Run:

```text
groups.xml
```
---

# 🧪 Test Scenarios Covered

## Account Registration Test

- Navigate to Registration Page
- Fill Registration Form
- Submit Form
- Validate Account Creation

---

## Login Test

- Navigate to Login Page
- Enter Credentials
- Validate Successful Login

---

## Data Driven Login Test

- Read Multiple Login Credentials from Excel
- Execute Login Test
- Validate Expected Results

---

# 📊 Reports

After execution:

```text
/reports/myReport.html
```

Extent Report contains:

- Passed Tests
- Failed Tests
- Skipped Tests
- Screenshots
- Execution Time
- Categories/Groups

---

# 📸 Screenshot Capture

Screenshots are automatically captured on test failure.

Location:

```text
/screenshots
```

---

# 📝 Logging

Framework uses Log4j2 for logging.

Log file location:

```text
/logs/automation.log
```

---

# 🔁 Failed Test Execution

Failed tests are automatically stored in:

```text
/test-output/testng-failed.xml
```

To rerun failed tests:

Right Click → Run As → TestNG Suite

---

# 📂 Data Driven Testing

Excel test data stored inside:

```text
/testData/LoginData.xlsx
```

Example:

| email | password | expected |
|---|---|---|
| valid@gmail.com | test123 | Valid |
| invalid@gmail.com | wrong123 | Invalid |

---

# 🌐 Cross Browser Testing

Supported Browsers:

- Chrome
- Firefox
- Edge

Configured using TestNG Parameters.

---

# ⚡ Parallel Execution

Framework supports parallel execution using:

```xml
parallel="tests"
thread-count="3"
```

---

# 🧩 TestNG Groups

Available Groups:

- sanity
- regression
- master

Example:

```java
@Test(groups={"sanity","master"})
```

---

# 🔐 Configuration Management

Common values are stored in:

```text
config.properties
```

Example:

```properties
appURL=https://tutorialsninja.com/demo/index.php?route=common/home
email=test@gmail.com
password=test123
```

---

# 🏗️ Framework Design Pattern

This framework follows:

✅ Page Object Model (POM)  
✅ Reusable Utilities  
✅ Modular Architecture  
✅ Separation of Concerns  

---

# 👨‍💻 Author

Jaswanth

---

# ⭐ Future Enhancements

- Jenkins CI/CD Integration
- Docker Execution
- API Testing Integration
- Database Validation
- GitHub Actions

---

# 📜 License

This project is created for learning and automation practice purposes.
