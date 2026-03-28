package saucV456;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;


public class TC001_ValidLogin extends BaseClass{

	
	@Test(groups = {"Master", "Regression"})
    public void valid_login_test() {

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        Assert.assertTrue(
               driver.getCurrentUrl().contains("inventory"),
                "Login Failed");
     
       
    }
}



