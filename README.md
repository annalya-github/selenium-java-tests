### README for Automated Testing Project

#### 🚀 **About Me: Anna Lyashutina - QA Automation Engineer**

Hi! I'm Anna, a passionate **[QA Automation Engineer](https://www.linkedin.com/in/anna-lyashutina/)** with a strong focus on delivering high-quality automated test solutions. With expertise in **Selenium WebDriver(Java)**, **TestNG**, **Maven**, and **Allure**, I specialize in automating web applications and creating efficient, maintainable test frameworks. Here's a sneak peek into one of my projects aimed at testing the functionalities of the [demoqa.com](https://demoqa.com/) website.

🌟 **For a deeper dive into my testing approach, check out my step-by-step guide on building automated tests: [Building an Automated Testing Project with Selenium Java - Step by Step Guide on Medium](https://medium.com/@annlyashutina/building-an-automated-testing-project-with-selenium-java-step-by-step-guide-21d967d10f6d).**

---

### 🛠 **Skills Highlight**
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

### 📋 **Test Coverage**:

1. **Navigation**:
    - **Test 1**: Main page opens successfully and contains expected elements.
    - **Test 2**: Correct navigation to the "Forms" page.
    - **Test 3**: Navigating to "Alerts, Frame & Windows" from the homepage.
    - **Test 4**: Navigating to "Widgets" from the homepage.

2. **Forms Testing**:
    - **Test 5**: Input fields ("Full Name", "Email") validation.
    - **Test 6**: Checkbox and radio button selection.
    - **Test 7**: Field validation for email and phone number.
    - **Test 8**: Successful form submission with valid data.

3. **Widgets & Interactions** :
    - Dropdowns, Date Picker, Slider, Progress Bar, Drag & Drop functionality.

4. **Alerts and Modals** :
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

1. **Navigation Tests** (Done)
    - **Test 1**: Validate the main page opens successfully and contains the expected header, text, and list elements.
        - **Status**: ✅ Completed
    - **Test 2**: Verify navigation to the "Elements" page from the main page.
        - **Status**: ✅ Completed
    - **Test 3**: Verify navigation to the "Forms" page from the main page.
        - **Status**: ✅ Completed
    - **Test 4**: Verify navigation to the "Alerts, Frame & Windows" page from the main page.
        - **Status**: ✅ Completed
   - **Test 5**: Verify navigation to the "Interactions" page from the main page.
      - **Status**: ✅ Completed
   - **Test 6**: Verify navigation to the "Book Store Application" page from the main page.
      - **Status**: ✅ Completed

2. **Forms Testing** (In Progress)
    - **Test 5**: Verify the ability to input text in "Full Name" and "Email" fields on the forms page. 
      - Tests implemented for validating correct input (positive test). 
      - Tests implemented for validating incorrect input (negative test). 
      - The issue with the "Submit" button being obscured by an ad banner was resolved by scrolling to the element before clicking.
          - **Status**: ✅ Completed
    - **Test 6**: Validate the ability to select gender and hobbies via checkboxes.
        - **Status**: 🚧 In Progress
    - **Test 7**: Verify validation rules for the "Email" and "Phone Number" fields.
        - **Status**: 🚧 In Progress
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
