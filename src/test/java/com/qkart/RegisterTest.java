package com.qkart;

import java.io.IOException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {
	public static String username;
	@Test
	public void register() throws Exception {
		//driverInitialization();
		driver.get(prop.getProperty("url"));
		Random random = new Random();
        int ra = random.nextInt(100);
		 username="Test"+ra;
		WebElement usernameFeild=driver.findElement(By.id("username"));
		usernameFeild.sendKeys(username);
		WebElement passwordFeild=driver.findElement(By.id("password"));
		passwordFeild.sendKeys("TEST@123t");
		WebElement cnfpassFeild=driver.findElement(By.id("confirmPassword"));
		cnfpassFeild.sendKeys("TEST@123t");
		WebElement clickElement= driver.findElement(By.xpath("//button[contains(text(), 'Register Now')]"));
		clickElement.click();
	}
}
