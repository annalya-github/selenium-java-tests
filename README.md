### README for Automated Testing Project

#### 🚀 **About Me: Anna Lyashutina - QA Automation Engineer**

Hi! I'm Anna, a passionate **QA Automation Engineer** with a strong focus on delivering high-quality automated test solutions. With expertise in **Selenium WebDriver**, **TestNG**, **Maven**, and **Allure**, I specialize in automating web applications and creating efficient, maintainable test frameworks. Here's a sneak peek into one of my projects aimed at testing the functionalities of the [demoqa.com](https://demoqa.com/) website.

---

### 🛠 **Skills Highlight**:
- **Automation Tools**: Selenium WebDriver
- **Test Frameworks**: TestNG
- **Reporting**: Allure for detailed reporting and test insights
- **Build Tools**: Maven for managing dependencies and builds
- **Version Control**: Git & GitHub for source code management
- **CI/CD**: Familiar with Jenkins pipelines to integrate test execution in deployment pipelines
- **Page Object Model (POM)**: Efficiently designing scalable test architecture
- **Cross-Browser Testing**: Expertise in validating responsiveness and cross-browser compatibility
- **API Testing**: Integration with tools like Postman and RestAssured

---

### 📊 **Project Summary: Automation of DemoQA Website**

This project focuses on automating critical functionalities of [demoqa.com](https://demoqa.com/). It covers key areas such as navigation, forms, widgets, alerts, and responsiveness testing. The goal is to ensure that the website functions correctly on different devices and browsers while offering a smooth user experience.

---

### ✅ **Why This Project Stands Out:**
1. **Real-World Use Case**: Testing a public-facing demo site that covers many typical UI elements (forms, widgets, alerts).
2. **Efficient Test Framework**: Created with modularity and reusability in mind using **Page Object Model (POM)**.
3. **Detailed Reporting**: Integrated **Allure** for generating insightful test reports, providing clear visibility into test outcomes and execution flow.
4. **Cross-Browser & Device Testing**: Ensuring the website is responsive across mobile, tablet, and desktop.

---

### **Project Overview:**

#### **Completed**:
1. **Basic Navigation Tests**: Automated navigation across key sections of the website (e.g., Forms, Alerts, Widgets).
2. **Forms Testing**: Validated text input, form submission, and field validation (in progress).
3. **Allure Integration**: Integrated Allure to capture test results with step-by-step reports, attachments, and logs.
4. **DriverFactory**: Implemented a factory pattern to manage WebDriver instances efficiently for browser tests.

#### **In Progress**:
- **Widget Interactions**: Automating tests for dropdowns, calendars, sliders, and progress bars.
- **Drag and Drop Testing**: Ensuring smooth drag-and-drop functionality.
- **Modal and Alerts Testing**: Validating the appearance and behavior of popups, modals, and alerts.

---

### 📋 **Current Test Coverage**:

1. **Navigation**:
    - **Test 1**: Main page opens successfully and contains expected elements.
        - **Status**: ✅ Completed
    - **Test 2**: Correct navigation to the "Forms" page.
        - **Status**: ✅ Completed
    - **Test 3**: Navigating to "Alerts, Frame & Windows" from the homepage.
        - **Status**: 🚧 In Progress
    - **Test 4**: Navigating to "Widgets" from the homepage.
        - **Status**: 🚧 In Progress

2. **Forms Testing**:
    - **Test 5**: Input fields ("Full Name", "Email") validation.
        - **Status**: 🕗 Planned
    - **Test 6**: Checkbox and radio button selection.
        - **Status**: 🕗 Planned
    - **Test 7**: Field validation for email and phone number.
        - **Status**: 🕗 Planned
    - **Test 8**: Successful form submission with valid data.
        - **Status**: 🕗 Planned

3. **Widgets & Interactions** (Planned):
    - Dropdowns, Date Picker, Slider, Progress Bar, Drag & Drop functionality.

4. **Alerts and Modals** (Planned):
    - Validate alert boxes, confirm alerts, modal windows, and alerts with timers.

5. **Responsiveness**:
    - Ensuring the website adapts properly across mobile, tablet, and desktop.

---

### 🌟 **How I Built This Project:**
1. **Page Object Model**: To separate the logic of web pages from the tests and keep the project maintainable and scalable.
2. **Selenium WebDriver**: For automating browser interactions.
3. **TestNG**: For test execution, assertions, and parallel test runs.
4. **Allure**: For beautiful, detailed test reports with step-by-step execution details.
5. **Maven**: For managing dependencies and running tests efficiently.
6. **Git**: Version control to keep the project organized and track progress.

---

### 🚀 **How to Run the Project**:

1. **Clone the repository**:
   ```bash
   git clone https://annlyashutina@bitbucket.org/annlyashutina/selenium-autotests.git
   ```

2. **Navigate to the project folder**:
   ```bash
   cd selenium-autotests
   ```

3. **Install dependencies**:
   ```bash
   mvn clean install
   ```

4. **Run tests**:
   ```bash
   mvn test
   ```

5. **Generate Allure Report**:
   ```bash
   mvn allure:serve
   ```

6. **View Report**: Allure will generate a local server and automatically open the detailed test report in your browser.

---

### 🌱 **Next Steps**:
- Expand test coverage for interactions and widgets.
- Refactor test code for better reusability and maintainability.
- Add cross-browser testing with BrowserStack or Selenium Grid.
- Integrate the project into a CI pipeline (e.g., Jenkins).

---

### 📋 **Current Tasks and Progress:**

1. **Navigation Tests** (In Progress)
    - **Test 1**: Validate the main page opens successfully and contains the expected header, text, and list elements.
        - **Status**: ✅ Completed
    - **Test 2**: Verify navigation to the "Forms" page from the main page.
        - **Status**: ✅ Completed
    - **Test 3**: Verify navigation to the "Alerts, Frame & Windows" page from the main page.
        - **Status**: 🚧 In Progress
    - **Test 4**: Verify navigation to the "Widgets" page from the main page.
        - **Status**: 🚧 In Progress

2. **Forms Testing** (Pending)
    - **Test 5**: Verify the ability to input text in "Full Name" and "Email" fields on the forms page.
        - **Status**: 🕗 Planned
    - **Test 6**: Validate the ability to select gender and hobbies via checkboxes.
        - **Status**: 🕗 Planned
    - **Test 7**: Verify validation rules for the "Email" and "Phone Number" fields.
        - **Status**: 🕗 Planned
    - **Test 8**: Validate successful form submission and confirmation message.
        - **Status**: 🕗 Planned

3. **Widget Testing** (Pending)
    - **Test 9**: Validate the functionality of the dropdown menu and date picker widget.
        - **Status**: 🕗 Planned
    - **Test 10**: Verify the functionality of the slider and progress bar.
        - **Status**: 🕗 Planned
    - **Test 11**: Test the "Auto Complete" text field functionality.
        - **Status**: 🕗 Planned

4. **Interactions Testing** (Pending)
    - **Test 12**: Validate the drag-and-drop functionality.
        - **Status**: 🕗 Planned
    - **Test 13**: Test the selectable and sortable lists functionality.
        - **Status**: 🕗 Planned
    - **Test 14**: Verify the resizable element functionality.
        - **Status**: 🕗 Planned

5. **Modal Windows and Alerts Testing** (Pending)
    - **Test 15**: Validate alert boxes and confirmation popups.
        - **Status**: 🕗 Planned
    - **Test 16**: Verify modal window display and functionality.
        - **Status**: 🕗 Planned
    - **Test 17**: Test the alert with a timer.
        - **Status**: 🕗 Planned

6. **Responsiveness Testing** (Pending)
    - **Test 18**: Check correct display of the main page, "Forms" page, and "Widgets" page on mobile, tablet, and desktop.
        - **Status**: 🕗 Planned

---

**Contact Me**: If you want to see more examples of my work or discuss this project, feel free to reach out via [LinkedIn](https://www.linkedin.com/in/anna-lyashutina-ba770b237/) or [Bitbucket](https://bitbucket.org/annlyashutina/selenium-autotests/src/master/).

Let’s bring quality automation to the next level together!

---

This `README` will be regularly updated as more features and test cases are automated. Stay tuned!

---
Финальная версия статьи выглядит хорошо, но есть несколько небольших улучшений, которые можно внести для ясности и точности. Вот исправленная версия с добавленными пояснениями:

---

## 📋 Пост: Как Создать Проект Автоматизированного Тестирования с Нуля

Привет! В этом посте я расскажу, как создать проект для автоматизированного тестирования веб-приложения с нуля. Мы пройдем через все шаги: начиная с планирования тестов, создания структуры проекта, написания автотестов, настройки отчетности, и до завершения тестирования с проверкой на различных устройствах и браузерах.

---

### 🛠 Шаг 1: Определение Целей и Планирование Тестов

Первый шаг в создании проекта автоматизированного тестирования — это определить цель. Например, уменьшение времени на рутинные проверки после релиза с помощью автоматизации смоук-тестов (Smoke Tests). Такие тесты быстро проверяют критически важные функциональности приложения и помогают выявить серьезные проблемы на ранних стадиях.

#### Планирование тестов
Перед началом разработки тестов нужно составить чеклист, который охватывает ключевые функции приложения. Он должен быть достаточно гибким, чтобы подходить и для других проектов.

Пример чеклиста для тестового проекта:

1. **Навигация:**

- Test 1: Главная страница открывается и содержит необходимые элементы.
- Test 2: Переход на другие страницы приложения (например, формы, виджеты).

2. **Тестирование форм:**

- Test 3: Проверка полей ввода (например, "Full Name", "Email").
- Test 4: Выбор опций через dropdown и радиокнопки.
- Test 5: Проверка валидации полей.
- Test 6: Успешная отправка формы.

3. **Виджеты и взаимодействие:**

- Test 7: Тестирование dropdown, date picker, ползунков и прогресс-баров.

4. **Модальные окна и уведомления:**

- Test 8: Проверка алертов, всплывающих окон и таймеров.

5. **Отзывчивость интерфейса:**

- Test 9: Проверка отображения на различных устройствах (мобильные, планшеты, десктопы).

Такое планирование позволит точно определить, что будет проверено, и сократит время на тестирование вручную.

---

### 🛠 Шаг 2: Создание Структуры Проекта

После того как вы определили сценарии тестов, необходимо настроить структуру проекта. Мы будем использовать **Selenium** с Java, **Maven** и **TestNG**. Стандартная структура выглядит следующим образом:

```
src
 └── main
      └── java
           └── pages   // Page Object классы
 └── test
      └── java
           └── tests   // Тесты
      └── resources    // Файлы конфигурации (allure.properties, testng.xml)
```

#### Page Object Model (POM)

Мы используем паттерн **Page Object Model (POM)** для организации страниц сайта, что помогает разделить логику работы с элементами страниц и тесты. Этот паттерн делает тесты более поддерживаемыми и повторно используемыми.

---

### 🛠 Шаг 3: Базовые Методы для Page Object

Создадим базовый класс `BasePage`, который будет содержать общие методы, такие как открытие страницы или взаимодействие с элементами:

```java
package pages.BasePage;

import org.openqa.selenium.WebDriver;

public abstract class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToBaseUrl() {
        driver.get("https://yourwebsite.com/");
    }
}
```

Теперь для каждой страницы (например, `HomePage`) создаем отдельные классы с методами для работы с элементами этой страницы.

---

### 🛠 Шаг 4: Написание Первого Теста

Создадим класс для базовых тестов `BaseTests`, который будет отвечать за инициализацию и завершение работы WebDriver.

```java
package tests.BaseTests;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.BasePage.BasePage;

public class BaseTests {
    protected WebDriver driver;

    @BeforeMethod
    @Step("Инициализация WebDriver и переход к базовому URL")
    public void setUp() {
        driver = DriverFactory.getInstance().getDriver();
        BasePage basePage = new BasePage(driver) {};
        basePage.navigateToBaseUrl();
    }

    @AfterMethod
    @Step("Закрытие браузера после теста")
    public void tearDown() {
        DriverFactory.getInstance().removeDriver();
    }
}
```

---

### 🛠 Шаг 5: Настройка TestNG

Создадим файл `testng.xml`, который будет управлять запуском тестов.

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "http://testng.org/testng-1.0.dtd">
<suite name="All Test Suite">
    <listeners>
        <listener class-name="io.qameta.allure.testng.AllureTestNg"/>
    </listeners>
    <test name="HomePage Test Suite">
        <classes>
            <class name="tests.HomePageTests.HomePageTests"/>
        </classes>
    </test>
</suite>
```

---

### 🛠 Шаг 6: Настройка Зависимостей в POM

Настроим файл `pom.xml`, чтобы подключить необходимые библиотеки: Selenium, TestNG и Allure.

```xml
<dependencies>
    <!-- Зависимость для Selenium -->
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.17.0</version>
    </dependency>

    <!-- Зависимость для TestNG -->
    <dependency>
        <groupId>org.testng</groupId>
        <artifactId>testng</artifactId>
        <version>7.7.0</version>
        <scope>test</scope>
    </dependency>

    <!-- Зависимость для Allure TestNG -->
    <dependency>
        <groupId>io.qameta.allure</groupId>
        <artifactId>allure-testng</artifactId>
        <version>2.13.0</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

---

### 🛠 Шаг 7: Подключение Allure для Отчетов

Настраиваем **Allure** для визуализации результатов тестов.

1. Добавляем зависимости для Allure в `pom.xml`.
2. Создаем файл `allure.properties` в директории `src/test/resources`:

```properties
allure.results.directory=target/allure-results
```

---

### 🛠 Шаг 8: DriverFactory

Используем **DriverFactory** для управления экземплярами WebDriver. Это позволит легко переключаться между браузерами и минимизировать дублирование кода.

```java
package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
    private static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
        return driver;
    }

    public static void removeDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
```

Теперь тесты будут использовать **DriverFactory** для инициализации WebDriver.

---

### 🛠 Шаг 9: Создание Тестов и Настройка Скриншотов

Добавляем тесты для всех секций из плана. Чтобы фиксировать ошибки, добавляем скриншоты в отчеты Allure:

```java
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

@Attachment(value = "Screenshot", type = "image/png")
public byte[] saveScreenshot(WebDriver driver) {
    return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
}
```

Теперь, при возникновении ошибки, Allure автоматически добавит скриншот в отчет.

---

### 🛠 Шаг 10: Использование Аннотаций для Улучшения Отчетности и Читабельности Тестов

Аннотации помогают структурировать тесты и улучшить отчетность. В нашем проекте используются аннотации от Allure и TestNG.

#### Основные аннотации Allure:

- **@Step**: Для описания каждого шага теста в отчете.
- **@Attachment**: Для прикрепления файлов (скриншотов, логов) к отчету.
- **@Severity**: Обозначает важность теста (Critical, Blocker и т.д.).
- **@Description**: Добавляет описание теста в отчет.

#### Аннотации TestNG:

- **@BeforeMethod** — метод

выполняется перед каждым тестом.
- **@AfterMethod** — метод выполняется после каждого теста.
- **@Test** — обозначает метод как тест.
- **@DataProvider** — позволяет передавать данные в тесты.

Пример использования аннотации **@Step**:

```java
@Step("Переход на страницу с формами")
public void navigateToFormsPage() {
    // Логика перехода на страницу с формами
}
```

Пример использования **@Attachment** для скриншотов:

```java
@Attachment(value = "Screenshot", type = "image/png")
public byte[] captureScreenshot(WebDriver driver) {
    return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
}
```

---

### Финальные Шаги

После настройки проекта:

1. Продолжаем расширять тестовое покрытие.
2. Добавляем новые сценарии.
3. Настраиваем CI для интеграции с Jenkins или другим инструментом.
4. Запускаем тесты на разных браузерах и устройствах.

---

Такой проект позволит вам легко автоматизировать рутинные проверки и сократить время на пострелизное тестирование.

---
