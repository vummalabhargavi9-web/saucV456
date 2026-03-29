package saucV456;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.bouncycastle.math.ec.ECFieldElement.Fp;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;

public class BaseClass {

    public static WebDriver driver;
    public Properties p;
 //   public Logger logger;
    
	@SuppressWarnings("deprecation")
	@BeforeMethod(groups= {"Sanity","Regression","Master","DataDriven"})
	@Parameters({"os","browser"})
    public void setup(String os, String br) throws IOException 
	{
		//loading conf.properties file
		FileReader file=new FileReader("./src//test//resources//conf.properties");
		p=new Properties();
		p.load(file);
			
		//	logger=(Logger) LogManager.getLogger(this.getClass());
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			DesiredCapabilities capabilities=new DesiredCapabilities();
			
			//os
			if(os.equalsIgnoreCase("windows"))
			{
				capabilities.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("mac"))
			{
				capabilities.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("no matching os");
				return;
			}
			
			//browser
			switch(br.toLowerCase())
			{
			case "chrome": capabilities.setBrowserName("chrome");break;
			case "edge": capabilities.setBrowserName("microsoftEdge");break;
			default:System.out.println("no matching browser"); return;
			}
		
		driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),capabilities);
		
		}
		
		if(p.getProperty("execution_env").equalsIgnoreCase("local"))
		{
		switch(br.toLowerCase())
		{
		case "chrome":driver=new ChromeDriver();break;
		case "edge":driver=new EdgeDriver();break;
		case "firefox":driver=new FirefoxDriver();break;
		default:System.out.println("invalid browser name..");return;
		}
	}
        driver = new ChromeDriver();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

   public static String captureScreenshot(String testName) throws IOException {
       String screenshotpath="screenshot/"+ testName + " "+System.currentTimeMillis()+".png";
	   
       try {
    	   File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
    	   FileUtils.copyFile(src, new File(screenshotpath));
    	   return screenshotpath;
       } catch(IOException e) {
    	   System.out.println(e.getMessage());
    	   return null;
       }
   }
       
       
	 /*  TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        String path = "screenshots/" + testName + ".png";
        FileUtils.copyFile(src, new File(path));
        return path; 
        
    /*    public static String captureScreenshot(String testName) {
            try {
                TakesScreenshot ts = (TakesScreenshot) driver;
                File src = ts.getScreenshotAs(OutputType.FILE);

                File dest = new File(
                    System.getProperty("user.dir") +
                    "/screenshots/" + testName + ".png"
                );

                FileUtils.copyFile(src, dest);
                System.out.println("Screenshot taken: " + dest.getAbsolutePath());

            } catch (IOException e) {
                e.printStackTrace();
            }
			return testName;
    */
}

