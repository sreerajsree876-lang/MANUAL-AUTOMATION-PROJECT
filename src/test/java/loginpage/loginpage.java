package loginpage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class loginpage {

    WebDriver driver;

    
    @BeforeMethod
    public void setup() throws InterruptedException {

        System.setProperty("webdriver.chrome.driver",
        "C:\\Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://batch-hub-kappa.vercel.app/");

        Thread.sleep(3000);
    }
@Test
    public void login() throws InterruptedException {

        WebElement username = driver.findElement(
            By.xpath("//input[@placeholder='Username']")
        );
        username.sendKeys("lead");

        WebElement password = driver.findElement(
            By.xpath("//input[@placeholder='Password']")
        );
        password.sendKeys("1234567890!@");

        WebElement signin = driver.findElement(
            By.xpath("//button[text()='Sign in']")
        );
        signin.click();

        Thread.sleep(3000);
    }
// TC-001: Verify login page title
@Test
public void verifyLoginTitle() {

Assert.assertEquals(
    driver.getTitle(),
    "Camerin Batch Hub",
    "Login page title is incorrect"
);




}

// TC-002: Verify username field
@Test
public void verifyUsernameField() {

    WebElement username = driver.findElement(
        By.xpath("//input[@placeholder='Username']")
    );

    Assert.assertTrue(username.isDisplayed());
    
}

// TC-003: Verify password field
@Test
public void verifyPasswordField() {

    WebElement password = driver.findElement(
        By.xpath("//input[@placeholder='Password']")
    );

    Assert.assertTrue(password.isDisplayed());
}

// TC-004: Verify password is masked
@Test
public void verifyPasswordMasking() {

    WebElement password = driver.findElement(
        By.xpath("//input[@placeholder='Password']")
    );

    Assert.assertEquals(
        password.getAttribute("type"),
        "password"
    );
}

// TC-005: Verify Sign in button
@Test
public void verifySignInButton() {

    WebElement button = driver.findElement(
        By.xpath("//button[text()='Sign in']")
    );

    Assert.assertTrue(button.isDisplayed());
    Assert.assertTrue(button.isEnabled());
}

// TC-006: Verify valid login
@Test
public void verifyValidLogin() throws InterruptedException {

	String usernameValue = "lead";
	String passwordValue = "1234567890!@";

    Assert.assertNotNull(usernameValue, "Set test.username");
    Assert.assertNotNull(passwordValue, "Set test.password");

    driver.findElement(
        By.xpath("//input[@placeholder='Username']")
    ).sendKeys(usernameValue);

    driver.findElement(
        By.xpath("//input[@placeholder='Password']")
    ).sendKeys(passwordValue);

    driver.findElement(
        By.xpath("//button[text()='Sign in']")
    ).click();

    
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    boolean loginPageClosed = wait.until(
        ExpectedConditions.invisibilityOfElementLocated(
            By.xpath("//input[@placeholder='Username']")
        )
    );

    Assert.assertTrue(loginPageClosed, "Login failed");
}

// TC-007: Verify invalid username
@Test
public void verifyInvalidUsername() throws InterruptedException {

    driver.findElement(
        By.xpath("//input[@placeholder='Username']")
    ).sendKeys("demo");

    driver.findElement(
        By.xpath("//input[@placeholder='Password']")
    ).sendKeys("1234567890!@");

    driver.findElement(
        By.xpath("//button[text()='Sign in']")
    ).click();

    Thread.sleep(2000);

    Assert.assertTrue(
        driver.getPageSource().contains("Sign in")
    );
}

// TC-008: Verify invalid password
@Test
public void verifyInvalidPassword() throws InterruptedException {

    driver.findElement(
        By.xpath("//input[@placeholder='Username']")
    ).sendKeys("lead");

    driver.findElement(
        By.xpath("//input[@placeholder='Password']")
    ).sendKeys("WrongPassword123");

    driver.findElement(
        By.xpath("//button[text()='Sign in']")
    ).click();

    Thread.sleep(2000);

    Assert.assertTrue(
        driver.getPageSource().contains("Sign in")
    );
}

// TC-009: Verify blank login
@Test
public void verifyBlankLogin() {

    driver.findElement(
        By.xpath("//button[text()='Sign in']")
    ).click();

    WebElement username = driver.findElement(
        By.xpath("//input[@placeholder='Username']")
    );

    Assert.assertTrue(username.isDisplayed());
}

// TC-010: Verify blank username
@Test
public void verifyBlankUsername() {

    driver.findElement(
        By.xpath("//input[@placeholder='Password']")
    ).sendKeys("1234567890!@");

    driver.findElement(
        By.xpath("//button[text()='Sign in']")
    ).click();

    Assert.assertTrue(
        driver.getPageSource().contains("Sign in")
    );
}

// TC-011: Verify blank password
@Test
public void verifyBlankPassword() {

    driver.findElement(
        By.xpath("//input[@placeholder='Username']")
    ).sendKeys("lead");

    driver.findElement(
        By.xpath("//button[text()='Sign in']")
    ).click();

    Assert.assertTrue(
        driver.getPageSource().contains("Sign in")
    );
}

// TC-012: Verify Forgot password link
@Test
public void verifyForgotPassword() {

    driver.findElement(
        By.xpath("//button[text()='Forgot password?']")
    ).click();

    Assert.assertTrue(
        driver.getPageSource().contains("Forgot password")
    );
}
//TC_013: Back to Sign In
@Test
public void TC_013() throws InterruptedException {

 driver.findElement(By.xpath("//button[text()='Forgot password?']")).click();

 Thread.sleep(2000);

 driver.findElement(By.xpath("//*[contains(text(),'Back to sign in')]")).click();

 Thread.sleep(2000);
}


    @AfterMethod
    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
        }
    }
}