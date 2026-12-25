package com.syedirfan.base;
import com.syedirfan.utils.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.*;
import java.net.URL; import java.time.Duration;
public class BaseTest {
 protected AndroidDriver driver;
 @BeforeClass public void setUp() throws Exception {
  UiAutomator2Options o=new UiAutomator2Options()
   .setPlatformName(ConfigReader.get("platform.name"))
   .setDeviceName(ConfigReader.get("device.name"))
   .setApp(ConfigReader.get("app.path"))
   .setAppPackage(ConfigReader.get("app.package"))
   .setAppActivity(ConfigReader.get("app.activity"))
   .setAutomationName("UiAutomator2")
   .setNewCommandTimeout(Duration.ofSeconds(120));
  driver=new AndroidDriver(new URL(ConfigReader.get("appium.server.url")),o);
  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
 }
 @AfterClass public void tearDown(){ if(driver!=null) driver.quit(); }
}
