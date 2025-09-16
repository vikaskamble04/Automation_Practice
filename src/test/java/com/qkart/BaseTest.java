package com.qkart;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	    
	    public WebDriver driver;
	    public Properties prop;

	    @BeforeClass
	    public void driverInitialization() throws IOException {
	        prop = new Properties();
	        FileInputStream fis = new FileInputStream("D:\\AutomationProjects\\InfosysInterviewPrep\\src\\test\\resources\\config.properties");
	        prop.load(fis);
	        String browser = System.getProperty("browser")!=null?System.getProperty("browser"):prop.getProperty("browser");
	        if (browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	        }else if(browser.equalsIgnoreCase("edge")) {
	        	 driver = new EdgeDriver();
	        }
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        
	    }

	    @AfterClass
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }

}
