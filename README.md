MissionQA – Test Automation Project

This repository contains a structured UI and API automation framework developed for a technical assessment.
It demonstrates best practices for building maintainable and scalable automated tests.

Tech Stack

Java
Maven
Selenium WebDriver
TestNG
Cucumber (BDD)
Rest-Assured (API Testing)
Page Object Model (POM)

Project Structure

src/main/java
Base Classes
Page Objects
API Clients
Utilities

src/test/java
Step Definitions
Test Runners
API Tests
UI Tests (Cucumber Feature Files)

How to Execute Tests

Run the entire test suite:
mvn clean test

Run only API or UI tests using the appropriate runner inside:
src/test/java/AutomationTest/mission

Handling Chrome “Change Password / Password Leak Detection” Popup

During test execution, I encountered Chrome’s “Change Password / Password Leak Detection” popup.
Chrome triggers this when it detects password fields on a page—even if no credentials are being saved.

While helpful for real users, it interfered with automation by:

Blocking UI elements
Causing inconsistent failures
Interrupting WebDriver actions

I attempted to disable Chrome’s password manager, credential service, and leak detection using ChromeOptions.
This reduced the popup but did not completely eliminate it.

For full stability, I ran the tests in Incognito mode, which uses a clean temporary browser profile:

No saved passwords
No autofill
No browsing history

This completely removed the popup and ensured consistent automation runs.

In a real team environment, I would also log this as a UI/UX defect because the popup disrupts automated testing.
Another workaround is running tests in Firefox or Edge, which do not trigger this Chrome-specific alert.

Why IntelliJ Shows “Step Not Mapped” for Angle Brackets

Example step:
And I type "<EC1A 9JU>" for ZIP/Postal Code

Step definition:
@Given("I type <{string}> for ZIP\/Postal Code")

IntelliJ interprets anything inside < > as a Scenario Outline placeholder, which expects an Examples table.

This causes IntelliJ to display:

“Step not mapped”
Yellow highlight

However, this is only an IntelliJ inspection and not a real Cucumber issue.

Cucumber behaves correctly:

The test passes
The step is mapped
Angle brackets are treated as a normal string

The warning simply reflects IntelliJ’s suggestion to use Scenario Outline formatting.

Notes

This project was created as part of a QA Automation Engineer technical assessment.
It reflects industry-standard architecture and clean, maintainable automation practices.

Author

Jonathan Habibi
Sr. QA Automation Engineer
