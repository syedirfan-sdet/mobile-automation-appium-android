package com.syedirfan.pages;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
public class HomePage {
 private final WebDriver driver; private final WebDriverWait wait;
 public HomePage(WebDriver d){driver=d;wait=new WebDriverWait(d,Duration.ofSeconds(10));}
 public boolean isDisplayed(){ return wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Views"))).isDisplayed(); }
 public void openViews(){ driver.findElement(AppiumBy.accessibilityId("Views")).click(); }
 public void openApp(){ driver.findElement(AppiumBy.accessibilityId("App")).click(); }
}
