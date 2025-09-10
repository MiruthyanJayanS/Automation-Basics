package com.example.automationtestingbasics.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class DropDownMenuModule {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "country")
    WebElement countryDropdown;

    @FindBy(id = "colors")
    WebElement colorsDropdown;

    @FindBy(id = "animals")
    WebElement animalsDropdown;

    public DropDownMenuModule(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void selectCountryByVisibleText(String countryName) {
        wait.until(ExpectedConditions.visibilityOf(countryDropdown));
        Select select = new Select(countryDropdown);
        select.selectByVisibleText(countryName);
    }

    public void selectCountryByValue(String value) {
        wait.until(ExpectedConditions.visibilityOf(countryDropdown));
        Select select = new Select(countryDropdown);
        select.selectByValue(value);
    }

    public void selectColorsByVisibleText(List<String> colors) {
        wait.until(ExpectedConditions.visibilityOf(colorsDropdown));
        Select select = new Select(colorsDropdown);
        for (String color : colors) {
            select.selectByVisibleText(color);
        }
    }

    public void deselectAllColors() {
        wait.until(ExpectedConditions.visibilityOf(colorsDropdown));
        Select select = new Select(colorsDropdown);
        select.deselectAll();
    }

    public void selectAnimalsByVisibleText(List<String> animals) {
        wait.until(ExpectedConditions.visibilityOf(animalsDropdown));
        Select select = new Select(animalsDropdown);
        for (String animal : animals) {
            select.selectByVisibleText(animal);
        }
    }

    public void deselectAllAnimals() {
        wait.until(ExpectedConditions.visibilityOf(animalsDropdown));
        Select select = new Select(animalsDropdown);
        select.deselectAll();
    }
}
