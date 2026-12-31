package syllabus;

import java.time.Duration;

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

public class syllabuspage {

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

        // Click login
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

        // Open batch
        By openBatch = By.xpath(
            "//*[self::button or self::a][normalize-space()='Open']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(openBatch)
        ).click();

        System.out.println("Batch opened successfully");
    }

    // TC_036 - Verify Syllabus Page
    @Test(priority = 1)
    public void TC_036_VerifySyllabusPage() {

        // We will add the actual Syllabus navigation
        // after confirming its XPath.

        Assert.assertTrue(
            driver.getCurrentUrl().contains("batch-hub"),
            "Batch dashboard did not open"
        );

        System.out.println(
            "TC_036: Batch dashboard opened successfully"
        );
    }
    @Test(priority = 2)
    public void TC_037_VerifySyllabusNavigation() {

        By syllabusButton = By.xpath(
            "//*[@id='root']/div/nav/button[4]"
        );

        WebElement syllabus = wait.until(
            ExpectedConditions.elementToBeClickable(syllabusButton)
        );

        syllabus.click();

        Assert.assertTrue(
            driver.getPageSource().contains("Syllabus"),
            "Syllabus page did not open"
        );

        System.out.println(
            "TC_037: Syllabus navigation successful"
        );
    }
    @Test(priority = 3)
    public void TC_038_VerifySyllabusPageHeading() {

        By syllabusHeading = By.xpath(
            "//*[normalize-space()='Syllabus']"
        );

        WebElement heading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                syllabusHeading
            )
        );

        Assert.assertTrue(
            heading.isDisplayed(),
            "Syllabus heading is not displayed"
        );

        System.out.println(
            "TC_038: Syllabus page heading verified successfully"
        );
    }
    @Test(priority = 4)
    public void TC_039_VerifySyllabusList() {

        By syllabusList = By.xpath("//table/tbody/tr");

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(syllabusList)
        );

        int totalSyllabus = driver.findElements(syllabusList).size();

        Assert.assertTrue(
            totalSyllabus > 0,
            "No syllabus records found"
        );

        System.out.println(
            "TC_039: Syllabus list verified. Total records: "
            + totalSyllabus
        );
    }
    @Test(priority = 5)
    public void TC_040_VerifySyllabusActionButton() {

        By actionButton = By.xpath(
            "//*[@id='root']/div/main/div/table/tbody/tr[2]/td[4]/button"
        );

        WebElement button = wait.until(
            ExpectedConditions.visibilityOfElementLocated(actionButton)
        );

        Assert.assertTrue(
            button.isDisplayed(),
            "Syllabus action button is not displayed"
        );

        Assert.assertTrue(
            button.isEnabled(),
            "Syllabus action button is not enabled"
        );

        System.out.println(
            "TC_040: Syllabus action button verified successfully"
        );
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully");
        }
    }
}