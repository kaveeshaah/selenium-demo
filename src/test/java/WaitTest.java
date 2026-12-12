import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class WaitTest {
    WebDriver driver;

    @BeforeMethod
    public void beforeMethod() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");
    }

    @Test
    public void withoutWait() {
        driver.findElement(By.cssSelector("#start button")).click();
        String text = driver.findElement(By.id("finish")).getText();
        Assert.assertEquals(text, "Hello World!");
    }

    @Test
    public void withWait() {
        driver.findElement(By.cssSelector("#start button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement finish = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
        Assert.assertEquals(finish.getText(), "Hello World!");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
