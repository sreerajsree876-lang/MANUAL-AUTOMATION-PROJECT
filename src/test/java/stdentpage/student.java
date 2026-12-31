package stdentpage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class student {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {

        System.setProperty(
            "webdriver.chrome.driver",
            "C:\\Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe"
        );

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://batch-hub-kappa.vercel.app/");

        // Username
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[@id='root']/form/input[1]")
        )).sendKeys("lead");

        // Password
        String password = System.getenv("BATCH_HUB_PASSWORD");

        Assert.assertNotNull(password, "Password environment variable missing");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[@id='root']/form/input[2]")
        )).sendKeys(password);

        // Login
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[normalize-space()='Sign in']")
        )).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[contains(text(),'Overview')]")
        ));

        System.out.println("Login successful");
    }

    // Open DEMO-01 and Students page
    public void openStudentsPage() {

        By openBatch = By.xpath(
            "//*[self::button or self::a][normalize-space()='Open']"
        );

        wait.until(ExpectedConditions.elementToBeClickable(openBatch)).click();

        wait.until(d -> d.getPageSource().contains("DEMO-01"));

        By studentsButton = By.xpath(
            "//*[normalize-space()='Students']"
        );

        wait.until(ExpectedConditions.elementToBeClickable(studentsButton)).click();
    }

    // TC_025 - Verify Students Page
    @Test(priority = 1)
    public void TC_025_VerifyStudentsPage() {

        openStudentsPage();

        WebElement heading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space()='Students']")
            )
        );

        Assert.assertTrue(heading.isDisplayed());

        System.out.println("TC_025 PASS - Students page displayed");
    }

    // TC_026 - Verify Student List
    @Test(priority = 2)
    public void TC_026_VerifyStudentList() {

        List<WebElement> rows = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.xpath("//tbody/tr")
            )
        );

        Assert.assertTrue(
            rows.size() > 0,
            "Student list is empty"
        );

        System.out.println(
            "TC_026 PASS - Student records found: " + rows.size()
        );
    }

    @Test(priority = 3)
    public void TC_027_AddNewStudent() {

        By addStudent = By.xpath("//*[@id='root']/div/main/div[1]/form/button");

        wait.until(ExpectedConditions.elementToBeClickable(addStudent)).click();

        System.out.println("TC_027: Add Student button clicked successfully");
     }

    @Test(priority = 4)
    public void TC_028_VerifyAddStudentForm() {

        // Verify student form is displayed
        boolean formDisplayed = driver.findElement(
            By.xpath("//*[@id='root']/div/main/div[1]/form")
        ).isDisplayed();

        Assert.assertTrue(formDisplayed,
                "Add Student form is not displayed");

        System.out.println("TC_028: Add Student form displayed successfully");
    }
    @Test(priority = 5)
    public void TC_029_VerifyStudentNameField() {

        By studentName = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/input[1]"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(studentName)
        );

        Assert.assertTrue(nameField.isDisplayed(),
                "Student Name field is not displayed");

        Assert.assertTrue(nameField.isEnabled(),
                "Student Name field is not enabled");

        System.out.println(
            "TC_029: Student Name field verified successfully"
        );
    }
    @Test(priority = 6)
    public void TC_030_EnterStudentName() {

        By studentName = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/input[1]"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(studentName)
        );

        nameField.clear();
        nameField.sendKeys("Sree");

        Assert.assertEquals(
            nameField.getAttribute("value"),
            "Sree",
            "Student name was not entered correctly"
        );

        System.out.println(
            "TC_030: Student name Sree entered successfully"
        );
    }
    @Test(priority = 7)
    public void TC_031_VerifyStudentNameInput() {

        By studentName = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/input[1]"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(studentName)
        );

        String actualName = nameField.getAttribute("value");

        Assert.assertEquals(
            actualName,
            "Sree",
            "Student name does not match"
        );

        System.out.println(
            "TC_031: Student name verified successfully"
        );
    }
    @Test(priority = 8)
    public void TC_032_ClearStudentNameField() {

        By studentName = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/input[1]"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(studentName)
        );

        nameField.clear();

        Assert.assertEquals(
            nameField.getAttribute("value"),
            "",
            "Student name field was not cleared"
        );

        System.out.println(
            "TC_032: Student name field cleared successfully"
        );
    }
    @Test(priority = 9)
    public void TC_033_EmptyStudentNameSubmission() {

        By studentName = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/input[1]"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(studentName)
        );

        nameField.clear();

        Assert.assertEquals(
            nameField.getAttribute("value"),
            "",
            "Student name field is not empty"
        );

        System.out.println(
            "TC_033: Empty student name submission precondition verified"
        );
    }
    @Test(priority = 10)
    public void TC_034_VerifySpecialCharactersInStudentName() {

        By studentName = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/input[1]"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(studentName)
        );

        String testName = "SreeSree@123";

        nameField.clear();
        nameField.sendKeys(testName);

        Assert.assertEquals(
            nameField.getAttribute("value"),
            testName,
            "Special characters were not entered correctly"
        );

        System.out.println(
            "TC_034: Special characters input verified successfully"
        );
    }
    @Test(priority = 11)
    public void TC_035_VerifyNumericInputInStudentName() {

        By studentName = By.xpath(
            "//*[@id='root']/div/main/div[1]/form/input[1]"
        );

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(studentName)
        );

        String testName = "123456";

        nameField.clear();
        nameField.sendKeys(testName);

        Assert.assertEquals(
            nameField.getAttribute("value"),
            testName,
            "Numeric input was not entered correctly"
        );

        System.out.println(
            "TC_035: Numeric input verified successfully"
        );
    }
    // Close browser
    @AfterClass(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            driver = null;

            System.out.println("Browser closed successfully");
        }
    }
}