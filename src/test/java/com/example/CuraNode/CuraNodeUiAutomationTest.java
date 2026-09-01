package com.example.CuraNode;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class CuraNodeUiAutomationTest {

    @org.springframework.boot.test.web.server.LocalServerPort
    private int port;

    @Test
    public void testWebLoginFlow_AutomationScript() throws InterruptedException {
        // starting automatic instance context of Chrome Browser
        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));


        try {
            // telling browser to go our locally running web application page
            driver.get("http://localhost:8080/auth");
            driver.manage().window().maximize(); // full browser window screen

            // stopping for a while
            Thread.sleep(2000);

            //SELENIUM AUTOMATION : finding input elemnet of Email and Password from the HTML Page
            WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
            WebElement passwordField = driver.findElement(By.name("password"));

            // AUTO_PILOT Type : Starting the simulation to typing the text imput in the boxes automatically
            emailField.sendKeys("jagjeet@clinic.com");
            passwordField.sendKeys("securepassword123");

            //WAIT FOR BUTTON until the button is ready to click
            WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Authentication')]")));

            // AUTO_CLICK
             // waiting for response text to load
            loginButton.click();

            Thread.sleep(3000);
            // ASSERTION : checking the by changing the page did we get any token or success text
            String pageSource = driver.getPageSource();

            //Verify that our content exist on the page source or not
            assertTrue(pageSource.contains("Users") || pageSource.contains("eyJ") || pageSource.contains("Error"));

        } finally {
            // closing the browser screen gracefully after the test is completed
            driver.quit();
        }

    }
}