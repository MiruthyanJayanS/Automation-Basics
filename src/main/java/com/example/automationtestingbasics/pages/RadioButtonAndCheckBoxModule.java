package com.example.automationtestingbasics.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RadioButtonAndCheckBoxModule {
	WebDriver driver;
    WebDriverWait wait;
	
	@FindBy(id = "male")
    WebElement genderMaleRadio;
    
    @FindBy(id = "female")
    WebElement genderFemaleRadio;
    
    @FindBy(css = "input.form-check-input[type='checkbox']")
    List<WebElement> dayCheckboxes;

    public RadioButtonAndCheckBoxModule(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    
    public void selectGender(String gender) {
    	
        if (gender.equalsIgnoreCase("male")){
        	wait.until(ExpectedConditions.elementToBeClickable(genderMaleRadio)).click();
        } else if (gender.equalsIgnoreCase("female")) {
        	wait.until(ExpectedConditions.elementToBeClickable(genderFemaleRadio)).click();
        } else {
            throw new IllegalArgumentException("Invalid gender option: " + gender);
        }
    }
    
    public void selectCheckboxesByIds(List<String> idsToSelect) {
        for (WebElement checkbox : dayCheckboxes) {
            String id = checkbox.getAttribute("id");
            if (idsToSelect.contains(id) && !checkbox.isSelected()) {
            	wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
            }
        }
    }
}
