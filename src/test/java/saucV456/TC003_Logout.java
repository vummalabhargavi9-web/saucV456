package saucV456;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Utils.Dataprovider;


public class TC003_Logout extends BaseClass{
	
	@Test(dataProvider="LoginData",dataProviderClass=Dataprovider.class,groups ="DataDriven")
    public void logout_test() {

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        driver.findElement(By.id("react-burger-menu-btn")).click();
        driver.findElement(By.id("logout_sidebar_link")).click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("saucedemo.com"),
                "Logout Failed");
    }


}
