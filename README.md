# Selenium Java Test Automation Framework
# Selenium Java Test Automation Framework

An enterprise-grade Selenium automation framework built using **Java, Selenium 4, TestNG, and Maven** following industry best practices. The framework is designed to be scalable, maintainable, thread-safe, and CI/CD ready.

---

## 🚀 Key Features

- Selenium WebDriver 4
- Java 21
- TestNG
- Maven
- Page Object Model (POM)
- Thread-safe execution using ThreadLocal WebDriver
- Cross-browser support (Chrome, Firefox, Edge)
- Headless execution
- Selenium Grid support
- Data-driven testing using Excel
- Extent Reports with screenshots
- SLF4J logging
- Configurable execution through `config.properties` or JVM parameters
- Screenshot capture on failure
- Parallel execution ready
- Jenkins & CI/CD ready
- Easily extensible architecture

---

## 🏗 Framework Architecture

```
src
├── main
│   └── java
│       ├── driver
│       │   ├── enums
│       │   ├── factory
│       │   └── options
│       │
│       ├── framework
│       │   ├── annotations
│       │   ├── constants
│       │   ├── listeners
│       │   └── utils
│       │
│       ├── pages
│       ├── reporting
│       └── base
│
└── test
    ├── java
    │   └── tests
    └── resources
        ├── config.properties
        └── testdata
```

---

# 🛠 Tech Stack

| Technology | Version |
|------------|---------|
| Java | 21+ |
| Selenium | 4.x |
| TestNG | Latest |
| Maven | 3.9+ |
| WebDriverManager | Latest |
| Extent Reports | Latest |
| SLF4J | Latest |

---

# 🌐 Supported Browsers

- Google Chrome
- Microsoft Edge
- Mozilla Firefox

---

# ⚙ Configuration

Framework execution is controlled using:

```
src/test/resources/config.properties
```

Example:

```properties
env=qa

execution=local

browser=chrome

headless=false

base.url=https://www.saucedemo.com/
```

---

# ▶ Running Tests

### Execute all tests

```bash
mvn clean test
```

---

### Execute on Chrome

```bash
mvn clean test -Dbrowser=chrome
```

---

### Execute on Edge

```bash
mvn clean test -Dbrowser=edge
```

---

### Execute on Firefox

```bash
mvn clean test -Dbrowser=firefox
```

---

### Execute in Headless Mode

```bash
mvn clean test -Dheadless=true
```

---

### Execute on Selenium Grid

```bash
mvn clean test -Dexecution=grid
```

---

### Execute on Stage Environment

```bash
mvn clean test -Denv=stage
```

---

### Execute Smoke Suite

```bash
mvn clean test -Dgroups=Smoke
```

---

### Execute Regression Suite

```bash
mvn clean test -Dgroups=Regression
```

---

# 📊 Reporting

After execution:

```
reports/
```

contains

- Extent HTML Report
- Failure Screenshots
- Execution Logs

Report includes

- Execution Summary
- Test Timeline
- Screenshots
- Categories
- Environment Information
- Browser Information
- Java Version
- OS Information

---

# 📁 Test Data

The framework supports data-driven testing using Excel.

```
src/test/resources/testdata
```

Each test class has its own Excel file.

---

# 🔄 Cross Browser Execution

Supported browsers:

- Chrome
- Firefox
- Edge

Browser selection is configurable using

```
-Dbrowser
```

---

# 🌍 Execution Modes

Supported execution modes

- Local
- Selenium Grid

Execution can be changed without modifying source code.

Example

```bash
mvn clean test -Dexecution=grid
```

---

# 📷 Screenshot Capture

Automatic screenshots are captured for failed tests and attached to the Extent Report.

---

# 📝 Logging

Framework uses SLF4J for logging.

Logs include

- Test execution
- Browser launch
- Page navigation
- User actions
- Failures
- Exceptions

---

# 📦 Design Patterns Used

- Page Object Model (POM)
- Factory Pattern
- Singleton Pattern
- ThreadLocal Pattern
- Builder Pattern
- Data Provider Pattern

---

# ✅ Best Practices

- No hardcoded test data
- Configurable execution
- Thread-safe WebDriver
- Reusable page objects
- Utility-based common functions
- Clean package structure
- Modular design
- CI/CD ready

---

# 🚧 Roadmap

- Docker Support
- GitHub Actions
- Jenkins Pipeline
- BrowserStack Integration
- Sauce Labs Integration
- Allure Reports
- API Automation Integration
- Playwright Module

---

# 👨‍💻 Author

**Sagar Kumar Dhal**

Lead Software Development Engineer in Test (Lead SDET)

**Skills**

- Java
- Selenium
- TestNG
- Playwright
- REST Assured
- API Automation
- CI/CD
- Jenkins
- Selenium Grid
- Test Automation Framework Design

---

# ⭐ If you found this project useful

Please consider giving the repository a ⭐ on GitHub.