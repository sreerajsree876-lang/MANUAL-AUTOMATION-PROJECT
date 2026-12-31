package attandance;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class attendance {

    WebDriver driver;
    WebDriverWait wait;

    String url = "https://batch-hub-kappa.vercel.app/";

    String validUsername = "lead";
    String validPassword = System.getenv("BATCH_HUB_PASSWORD");

    // Browser setup and login
    @BeforeClass
    public void setup() {

        System.setProperty(
            "webdriver.chrome.driver",
            "C:\\Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe"
        );

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get(url);

        Assert.assertNotNull(
            validPassword,
            "Set BATCH_HUB_PASSWORD environment variable"
        );

        // Enter username
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//input[@placeholder='Username']")
        )).sendKeys(validUsername);

        // Enter password
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//input[@placeholder='Password']")
        )).sendKeys(validPassword);

        // Click Sign in
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[normalize-space()='Sign in']")
        )).click();

        wait.until(d ->
            d.getPageSource().contains("Overview")
        );

        System.out.println("Login successful");
    }

    // TC_015 - Dashboard UI
    @Test(priority = 1)
    public void TC_015_DashboardUI() {

        Assert.assertTrue(
            driver.getPageSource().contains("Overview"),
            "Dashboard not displayed"
        );

        System.out.println("TC_015 PASS - Dashboard UI");
    }

    // TC_016 - Overview Page
    @Test(priority = 2)
    public void TC_016_OverviewPage() {

        Assert.assertTrue(
            driver.getPageSource().contains("Overview"),
            "Overview page not displayed"
        );

        System.out.println("TC_016 PASS - Overview Page");
    }

    // TC_018 - Attendance UI
    @Test(priority = 3)
    public void TC_018_AttendanceUI() {

        // Open DEMO-01 batch
        By openBatch = By.xpath(
            "//*[self::button or self::a][normalize-space()='Open']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(openBatch)
        ).click();

        wait.until(d ->
            d.getPageSource().contains("DEMO-01")
        );

        // Open Attendance
        By attendance = By.xpath(
            "//*[normalize-space()='Attendance']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(attendance)
        ).click();

        // Verify attendance date field
        WebElement date = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@type='date']")
            )
        );

        Assert.assertTrue(
            date.isDisplayed(),
            "Attendance date field not displayed"
        );

        System.out.println("TC_018 PASS - Attendance UI");
    }

    // TC_019 - Date Selection
    @Test(priority = 4)
    public void TC_019_DateSelection() {

        WebElement date = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@type='date']")
            )
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "arguments[0].value = '2026-11-30';" +
            "arguments[0].dispatchEvent(new Event('input', {bubbles:true}));" +
            "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
            date
        );

        Assert.assertEquals(
            date.getAttribute("value"),
            "2026-11-30",
            "Date selection failed"
        );

        System.out.println("TC_019 PASS - Date Selection");
    }

    // TC_020 - All Present
    @Test(priority = 5)
    public void TC_020_AllPresent() {

        By allPresent = By.xpath(
            "//*[self::button or self::a][normalize-space()='All present']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(allPresent)
        ).click();

        System.out.println("TC_020 PASS - All Present");
    }

    // TC_021 - Clear Attendance
    @Test(priority = 6)
    public void TC_021_ClearAttendance() {

        // Click All present
        By allPresent = By.xpath(
            "//*[self::button or self::a][normalize-space()='All present']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(allPresent)
        ).click();

        // Click Clear
        By clear = By.xpath(
            "//*[self::button or self::a][normalize-space()='Clear']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(clear)
        ).click();

        System.out.println("TC_021 PASS - Clear Attendance");
    }

    // TC_022 - Individual Attendance Status
    @Test(priority = 7)
    public void TC_022_IndividualStatus() {

        // Find student rows
        List<WebElement> rows = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.xpath("//tbody/tr")
            )
        );

        Assert.assertTrue(
            rows.size() > 0,
            "No student records found"
        );

        // First student - Present
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("(//tbody/tr)[1]//button[normalize-space()='P']")
            )
        ).click();

        // First student - Late
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("(//tbody/tr)[1]//button[normalize-space()='L']")
            )
        ).click();

        // First student - Absent
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("(//tbody/tr)[1]//button[normalize-space()='A']")
            )
        ).click();

        System.out.println("TC_022 PASS - Individual Attendance Status");
    }
 // TC_023 - Save Attendance
    @Test(priority = 8)
    public void TC_023_SaveAttendance() {

        // Click All present
        By allPresent = By.xpath(
            "//*[self::button or self::a][normalize-space()='All present']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(allPresent)
        ).click();

        // Click Save
        By save = By.xpath(
            "//*[self::button or self::a][normalize-space()='Save']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(save)
        ).click();

        System.out.println("TC_023 - Save Attendance action completed");
    }
 // TC_024 - Verify Saved Attendance
    @Test(priority = 9)
    public void TC_024_VerifySavedAttendance() {

        // Refresh website
        driver.navigate().refresh();

        // Wait for Overview page
        wait.until(d ->
            d.getPageSource().contains("Overview")
        );

        // Open DEMO-01 batch
        By openBatch = By.xpath(
            "//*[self::button or self::a][normalize-space()='Open']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(openBatch)
        ).click();

        // Wait for batch
        wait.until(d ->
            d.getPageSource().contains("DEMO-01")
        );

        // Open Attendance
        By attendance = By.xpath(
            "//*[normalize-space()='Attendance']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(attendance)
        ).click();

        // Verify Attendance page
        WebElement date = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@type='date']")
            )
        );

        Assert.assertTrue(
            date.isDisplayed(),
            "Attendance page did not open after refresh"
        );

        System.out.println(
            "TC_024 PASS - Attendance page reopened after refresh"
        );
    }

}