package com.syedirfan.tests;
import com.syedirfan.base.BaseTest;
import com.syedirfan.pages.*;
import io.appium.java_client.AppiumBy;
import org.testng.Assert; import org.testng.annotations.Test;
public class ApiDemosTest extends BaseTest {
 @Test(priority=1,groups="smoke") public void appLaunchesToHome(){
  Assert.assertTrue(new HomePage(driver).isDisplayed());
 }
 @Test(priority=2) public void navigateViewsToButtons(){
  new HomePage(driver).openViews();
  ViewsPage v=new ViewsPage(driver); v.openButtons();
  Assert.assertTrue(v.buttonsScreenShown());
  driver.navigate().back(); driver.navigate().back();
 }
 @Test(priority=3) public void alertDialogOpensAndDismisses(){
  new HomePage(driver).openApp();
  driver.findElement(AppiumBy.accessibilityId("Alert Dialogs")).click();
  driver.findElement(AppiumBy.accessibilityId("OK Cancel dialog with a message")).click();
  Assert.assertTrue(driver.findElement(AppiumBy.id("android:id/alertTitle")).isDisplayed());
  driver.findElement(AppiumBy.id("android:id/button1")).click();
 }
}
