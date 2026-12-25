package com.syedirfan.pages;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
public class ViewsPage {
 private final WebDriver driver; private final WebDriverWait wait;
 public ViewsPage(WebDriver d){driver=d;wait=new WebDriverWait(d,Duration.ofSeconds(10));}
 public void openButtons(){ wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Buttons"))).click(); }
 public boolean buttonsScreenShown(){ return wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Normal"))).isDisplayed(); }
}
