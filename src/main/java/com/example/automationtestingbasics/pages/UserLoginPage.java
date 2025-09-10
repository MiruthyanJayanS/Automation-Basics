package com.example.automationtestingbasics.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UserLoginPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "name")
    WebElement nameInput;

    @FindBy(id = "email")
    WebElement emailInput;
    
    @FindBy(id ="phone")
    WebElement phoneInput;
    
    @FindBy(id ="textarea")
    WebElement addressInput;
  
    public UserLoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void enterName(String name) {
    	wait.until(ExpectedConditions.visibilityOf(nameInput));
        nameInput.clear();
        nameInput.sendKeys(name);
    }

    public void enterEmail(String email) {
    	wait.until(ExpectedConditions.visibilityOf(emailInput));
        emailInput.clear();
        emailInput.sendKeys(email);
    }
    
    public void enterPhone(String phone) {
    	wait.until(ExpectedConditions.visibilityOf(phoneInput));
        phoneInput.clear();
        phoneInput.sendKeys(phone);
    }
    
    public void enterAddress(String address) {
    	wait.until(ExpectedConditions.visibilityOf(addressInput));
        addressInput.clear();
        addressInput.sendKeys(address);
    }

}
