package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginService {
    public static void login(WebDriver driver , Info info)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));

        driver.get(info.getUrl());

        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txtLogin")));
        username.sendKeys(info.getId());
        WebElement pwd = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txtPassword")));
        pwd.sendKeys(info.getPassword());
        WebElement signIN = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Sign In']")));
        signIN.click();//click on signin button


    }
}
