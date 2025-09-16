package com.qkart;

import java.io.IOException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
	@Test
	public void login() throws Exception {
		//driverInitialization();
		driver.get("https://crio-qkart-frontend-qa.vercel.app/login");
		String username=RegisterTest.username;
		WebElement usernameFeild=driver.findElement(By.id("username"));
		usernameFeild.sendKeys(username);
		WebElement passwordFeild=driver.findElement(By.id("password"));
		passwordFeild.sendKeys("TEST@123t");
		WebElement clickElement= driver.findElement(By.xpath("//button[contains(text(), 'Login to QKart')]"));
		clickElement.click();
	}
}
