package tests;

import org.openqa.selenium.By;
import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import org.testng.Assert;

public class LoginTest extends BaseTest {

    @Test
    public void loginSuccess(){

        driver.findElement(By.xpath("//*[@id=\"input-email-login\"] "))
                .sendKeys("angelica10072003@gmail.com");

        driver.findElement(By.xpath("//input[@id='input-password-login']"))
                .sendKeys("angel1");

        driver.findElement(By.xpath("//*[@id=\"btn-login\"]"))
                .click();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(
                driver.getPageSource().contains("Active Issue")
        );
    }

}