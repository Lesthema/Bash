# BASH Log In Test Automation
An automation testing framework built in Java and based on Selenium

---
# Getting Started
## Pre-requisites
You need the following installed:
1. Java 19 or later
2. Maven (latest version)
3. Chrome browser (version 141 recommended)
4. ChromeDriver for your Chrome version (manual download required)
5. Jetbrains IntelliJ IDEA (Community edition will work)
6. Document editor (Excel)

### ChromeDriver Setup (macOS)
- Download ChromeDriver for your Chrome version from [chromedriver.chromium.org/downloads](https://chromedriver.chromium.org/downloads)
- Extract and place the binary, e.g. at `/Users/lesetja/Documents/chromedriver-mac-arm64/chromedriver`
- Remove macOS quarantine:
  ```sh
  xattr -d com.apple.quarantine /Users/lesetja/Documents/chromedriver-mac-arm64/chromedriver
  ```
- The project is configured to use this path in `BrowserSetup.java`

### Test Data
- Place your Excel test data file at `src/main/java/TestData/TestData.xlsx`

---
# Test Execution
* Run tests using Maven:
  ```sh
  mvn test -DsuiteXmlFile=testng.xml
  ```
* Reports are generated in the `target/surefire-reports` directory
* Screenshots are saved in the Screenshots directory under Project Structure

---
# Troubleshooting
* If Chrome opens but is blank, ensure the URL in `BrowserSetup.java` is correct (`https://www.bash.com/`)
* If ChromeDriver is blocked, use the quarantine removal command above
* If you see `FileNotFoundException` for test data, ensure `TestData.xlsx` exists at the correct path
* For driver version errors, always match ChromeDriver to your installed Chrome version

---