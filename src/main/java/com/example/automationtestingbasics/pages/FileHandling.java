package com.example.automationtestingbasics.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class FileHandling {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "singleFileInput")
    WebElement singleFileInput;

    @FindBy(css = "#singleFileForm button[type='submit']")
    WebElement singleFileUploadButton;

    @FindBy(id = "multipleFilesInput")
    WebElement multipleFilesInput;

    @FindBy(css = "#multipleFilesForm button[type='submit']")
    WebElement multipleFilesUploadButton;

    public FileHandling(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Upload single file with explicit waits
    public void uploadSingleFile(String filePath) {
        wait.until(ExpectedConditions.visibilityOf(singleFileInput));
        singleFileInput.sendKeys(filePath);
    }

    public void clickSingleFileUploadButton() {
        wait.until(ExpectedConditions.elementToBeClickable(singleFileUploadButton));
        singleFileUploadButton.click();
    }

    // Upload multiple files with explicit waits
    public void uploadMultipleFiles(List<String> filePaths) {
        wait.until(ExpectedConditions.visibilityOf(multipleFilesInput));
        String files = String.join("\n", filePaths);
        multipleFilesInput.sendKeys(files);
    }

    public void clickMultipleFilesUploadButton() {
        wait.until(ExpectedConditions.elementToBeClickable(multipleFilesUploadButton));
        multipleFilesUploadButton.click();
    }
}
