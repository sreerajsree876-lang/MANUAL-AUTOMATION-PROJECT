package exampage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class exam {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {

        // Chrome Driver
        System.setProperty(
            "webdriver.chrome.driver",
            "C:\\Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe"
        );

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(20)
        );

        // Open website
        driver.get("https://batch-hub-kappa.vercel.app/");

        // Enter username
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id='root']/form/input[1]")
            )
        ).sendKeys("lead");

        // Enter password
        String password = System.getenv("BATCH_HUB_PASSWORD");

        if (password == null || password.isEmpty()) {
            throw new IllegalStateException(
                "BATCH_HUB_PASSWORD environment variable is missing"
            );
        }

        driver.findElement(
            By.xpath("//*[@id='root']/form/input[2]")
        ).sendKeys(password);

        // Login
        driver.findElement(
            By.xpath("//button[normalize-space()='Sign in']")
        ).click();

        // Wait for Overview
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space()='Overview']")
            )
        );

        System.out.println("Login successful");

        // Open first batch
        By openBatch = By.xpath(
            "//*[self::button or self::a][normalize-space()='Open']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(openBatch)
        ).click();

        System.out.println("Batch opened successfully");
    }

    // TC_041 - Verify Exam Page
    @Test(priority = 1)
    public void TC_041_VerifyExamPage() {

        // Click Exams navigation
        By examsButton = By.xpath(
            "//*[@id='root']/div/nav/button[5]"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(examsButton)
        ).click();

        // Verify Exam page heading
        By examHeading = By.xpath(
            "//main//h2[normalize-space()='New exam']"
        );

        WebElement heading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(examHeading)
        );

        Assert.assertTrue(
            heading.isDisplayed(),
            "Exam page is not displayed"
        );

        System.out.println(
            "TC_041: Exam page verified successfully"
        );
    }

    // TC_042 - Verify Exam Page Content
    @Test(priority = 2)
    public void TC_042_VerifyExamPageContent() {

        By examPage = By.xpath("//*[@id='root']/div/main");

        WebElement page = wait.until(
            ExpectedConditions.visibilityOfElementLocated(examPage)
        );

        Assert.assertTrue(
            page.isDisplayed(),
            "Exam page content is not displayed"
        );

        Assert.assertTrue(
            page.getText().trim().length() > 0,
            "Exam page content is empty"
        );

        System.out.println(
            "TC_042: Exam page content verified successfully"
        );
    }

    // TC_043 - Verify Exam Type Dropdown
    @Test(priority = 3)
    public void TC_043_VerifyExamTypeDropdown() {

        // Find dropdowns inside main
        By dropdownLocator = By.xpath("//main//select");

        List<WebElement> dropdowns = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(
                dropdownLocator
            )
        );

        System.out.println(
            "Total dropdowns found: " + dropdowns.size()
        );

        Assert.assertTrue(
            dropdowns.size() > 0,
            "Exam Type dropdown not found"
        );

        WebElement examType = dropdowns.get(0);

        Assert.assertTrue(
            examType.isDisplayed(),
            "Exam Type dropdown is not displayed"
        );

        Assert.assertTrue(
            examType.isEnabled(),
            "Exam Type dropdown is not enabled"
        );

        Select select = new Select(examType);

        Assert.assertTrue(
            select.getOptions().size() >= 2,
            "Exam Type options are missing"
        );

        System.out.println(
            "TC_043: Exam Type dropdown verified successfully"
        );
    }
    @Test(priority = 4)
    public void TC_044_VerifyWeeklyExamSelection() {

        By examType = By.xpath("//main//select");

        WebElement dropdown = wait.until(
            ExpectedConditions.visibilityOfElementLocated(examType)
        );

        Select select = new Select(dropdown);

        select.selectByVisibleText("Weekly exam");

        String selectedValue = select
            .getFirstSelectedOption()
            .getText();

        Assert.assertEquals(
            selectedValue.trim(),
            "Weekly exam",
            "Weekly exam was not selected"
        );

        System.out.println(
            "TC_044: Weekly exam selected successfully"
        );
    }
    @Test(priority = 5)
    public void TC_045_VerifyMockInterviewSelection() {

        By examType = By.xpath("//main//select");

        WebElement dropdown = wait.until(
            ExpectedConditions.visibilityOfElementLocated(examType)
        );

        Select select = new Select(dropdown);

        select.selectByVisibleText("Mock interview");

        String selectedValue = select
            .getFirstSelectedOption()
            .getText();

        Assert.assertEquals(
            selectedValue.trim(),
            "Mock interview",
            "Mock interview was not selected"
        );

        System.out.println(
            "TC_045: Mock interview selected successfully"
        );
    }
    @Test(priority = 6)
    public void TC_046_VerifyExamNameField() {

        By examName = By.xpath("//main//input[@placeholder='Exam name']");

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(examName)
        );

        Assert.assertTrue(
            nameField.isDisplayed(),
            "Exam Name field is not displayed"
        );

        Assert.assertTrue(
            nameField.isEnabled(),
            "Exam Name field is not enabled"
        );

        System.out.println(
            "TC_046: Exam Name field verified successfully"
        );
    }
    @Test(priority = 7)
    public void TC_047_EnterExamName() {

        By examName = By.xpath("//main//input[@placeholder='Exam name']");

        WebElement nameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(examName)
        );

        nameField.clear();
        nameField.sendKeys("Weekly Test 047");

        Assert.assertEquals(
            nameField.getAttribute("value"),
            "Weekly Test 047",
            "Exam name was not entered correctly"
        );

        System.out.println(
            "TC_047: Exam name entered successfully"
        );
    }
    @Test(priority = 9)
    public void TC_048_VerifyMonthlyReportPageNavigation() {

        // Click Monthly Report
        By monthlyReport = By.xpath(
            "//nav//button[contains(normalize-space(),'Monthly')]"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(monthlyReport)
        ).click();

        // Verify Master Report content
        By masterReport = By.xpath(
            "//main//*[contains(normalize-space(),'Master report')]"
        );

        WebElement report = wait.until(
            ExpectedConditions.visibilityOfElementLocated(masterReport)
        );

        Assert.assertTrue(
            report.isDisplayed(),
            "Monthly Report page did not open"
        );

        System.out.println(
            "TC_048: Monthly Report navigation verified successfully"
        );
    }
    @Test(priority = 10)
    public void TC_049_VerifyAdminPageNavigation() {

        // Click Admin button
        By adminButton = By.xpath(
            "//nav//button[normalize-space()='Admin']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(adminButton)
        ).click();

        // Verify Admin page
        By mainContent = By.xpath(
            "//*[@id='root']/div/main"
        );

        WebElement adminPage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(mainContent)
        );

        Assert.assertTrue(adminPage.isDisplayed());

        Assert.assertFalse(
            adminPage.getText().trim().isEmpty(),
            "Admin page content is empty"
        );

        System.out.println(
            "TC_049: Admin page navigation verified successfully"
        );
    }
    @Test(priority = 11)
    public void TC_050_VerifySignOutFunctionality() {

        // Locate Sign out button
        By signOut = By.xpath(
            "//header//button[normalize-space()='Sign out']"
        );

        // Wait and click
        WebElement signOutButton = wait.until(
            ExpectedConditions.elementToBeClickable(signOut)
        );

        signOutButton.click();

        // Verify login page
        By loginField = By.xpath(
            "//*[@id='root']/form/input[1]"
        );

        WebElement loginPage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(loginField)
        );

        Assert.assertTrue(
            loginPage.isDisplayed(),
            "Login page not displayed after sign out"
        );

        System.out.println(
            "TC_050: Sign out functionality verified successfully"
        );
    }
    // Close browser
    @AfterClass(alwaysRun = true)
    public void closeBrowser() {

        if (driver != null) {

            driver.quit();

            System.out.println(
                "Browser closed successfully"
            );
        }
    }
}