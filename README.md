<div align="center">

# 🧪 OpenCart Test Automation

**Automated & Manual Testing Project — Selenium + Cucumber BDD**

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://java.com)
[![Selenium](https://img.shields.io/badge/Selenium-43B02A?style=for-the-badge&logo=selenium&logoColor=white)](https://selenium.dev)
[![Cucumber](https://img.shields.io/badge/Cucumber-23D96C?style=for-the-badge&logo=cucumber&logoColor=white)](https://cucumber.io)
[![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org)
[![Jira](https://img.shields.io/badge/Jira-0052CC?style=for-the-badge&logo=jira&logoColor=white)](https://atlassian.com/jira)

</div>

---

## 📌 About

Testing project completed during an internship, covering both **manual** and **automated** testing of the [OpenCart](https://awesomeqa.com/ui/index.php?route=common/home) e-commerce platform. Automated tests are written in Java using Selenium WebDriver and Cucumber BDD with the Page Factory design pattern.

---

## 🖼️ Preview

<img width="1895" height="870" alt="image" src="https://github.com/user-attachments/assets/cab5f627-f34a-4d25-b1c5-bdc4562056d4" />



---

## ✅ What Was Tested

- 🔐 **Login** — valid credentials, invalid credentials, data-driven login
- 📝 **Registration** — new user account creation
- 🛒 **Add to Cart** — adding products to the shopping cart
- 💳 **Checkout** — completing the purchase flow

---

## 🛠️ Built With

| Tool | Purpose |
|---|---|
| Java | Programming language |
| Selenium WebDriver | Browser automation |
| Cucumber BDD | Writing tests in Gherkin (Given/When/Then) |
| Page Factory | Page Object Model design pattern |
| Maven | Project build and dependency management |
| TestLink | Manual test case management |
| Jira | Bug tracking and test reporting |

---

## 📁 Project Structure
src/test/java/
├── Features/          ← Gherkin test scenarios (.feature files)
│   ├── Login.feature
│   ├── Inscription.feature
│   ├── AddToCart.feature
│   ├── CheckOut.feature
│   └── LoginDataDriven.feature
├── PageFactory/       ← Page Object Model classes
│   ├── LoginPage.java
│   ├── RegisterPage.java
│   ├── AddToCartPage.java
│   └── CheckOutPage.java
├── StepDefinitions/   ← Step implementation in Java
│   ├── Login.java
│   ├── Inscription.java
│   ├── AddToCart.java
│   ├── CheckOut.java
│   └── LoginDataDriven.java
└── TestRunner.java    ← Runs all Cucumber tests

---

## ▶️ How to Run

```bash
# Clone the project
git clone https://github.com/Ines-Amami/your-repo-name.git

# Run all tests with Maven
mvn test
```

> Make sure you have **Java JDK 25**, **Maven**, and **ChromeDriver** installed.

---

## 🧪 Testing Approach

**Manual Testing** — Test cases were written and tracked in **TestLink**.
Bugs and issues were reported and managed in **Jira**.

**Automated Testing** — Tests are written in **Gherkin** (human-readable language)
and implemented in Java using Selenium. Example scenario:

```gherkin
Feature: Login functionality

  Scenario: Login with valid credentials
    Given I am on the OpenCart site
    When I click on My Account button
    And I click the Login button
    And I enter my Email Address
    And I enter my password
    And I click the login button
    Then I am redirected to the home page
```

---

## 👩‍💻 Author

**Ines Amami**

[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Ines-Amami)
