package com.automation.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePageObject {
    
    protected AndroidDriver driver;
    protected WebDriverWait wait;
    private static final int TIMEOUT = 10;
    
    public BasePageObject(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
    }
    
    public WebElement findByResourceId(String resourceId) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(By.id(resourceId)));
    }
    
    public WebElement findByXPath(String xpath) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
    }
    
    public String getElementText(WebElement element) {
        return element.getText().trim();
    }
    
    public void clickElement(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }
    
    public void enterText(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
    }
}
