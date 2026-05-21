package com.mlp.AutomationProjectStructure.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.mlp.AutomationProjectStructure.utils.ConfigReader;

public class BaseTest {

    protected WebDriver driver;

    protected String url;

    @BeforeMethod
    public void setup() {

        ConfigReader.loadConfig();

        String browser =
                ConfigReader.getProperty("browser");

        url =
                ConfigReader.getProperty("url");

        int implicitWait =
                Integer.parseInt(
                        ConfigReader.getProperty(
                                "implicitwait"));

        if(browser.equalsIgnoreCase("chrome")) {

            ChromeOptions options =
                    new ChromeOptions();

            options.addArguments(
                    "--disable-notifications");

            options.addArguments(
                    "--disable-save-password-bubble");

            options.addArguments(
                    "--disable-popup-blocking");

            options.addArguments(
                    "--incognito");

            options.addArguments(
                    "--guest");

            options.addArguments(
                    "--disable-features=PasswordLeakDetection");

            options.addArguments(
                    "--disable-features=PasswordManagerOnboarding");

            options.addArguments(
                    "--disable-blink-features=AutomationControlled");

            driver =
                    new ChromeDriver(options);
        }

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(
                        Duration.ofSeconds(
                                implicitWait));

        driver.get(url);
    }

    @AfterMethod
    public void tearDown() {

        if(driver != null) {

            driver.quit();
        }
    }

    public WebDriver getDriver() {

        return driver;
    }
}

















































//package com.mlp.AutomationProjectStructure.base;
//
//import java.time.Duration;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
//
//import com.mlp.AutomationProjectStructure.utils.ConfigReader;
//
//
//public class BaseTest {
//	protected WebDriver driver;
//	protected String url;
//	
//	@BeforeMethod
//	public void setup() {
//		ConfigReader.loadConfig();
//		String browser=ConfigReader.getProperty("browser");
//		url=ConfigReader.getProperty("url");
//		int implicitWait=Integer.parseInt(ConfigReader.getProperty("implicitwait"));
//		
//		if(browser.equalsIgnoreCase("chrome")) {
//			driver=new ChromeDriver();
//		}
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
//		driver.get(url);
//	}
//	
//	@AfterMethod
//	public void tearDown() {
//		if(driver!=null) {
//			driver.quit();
//		}
//	}
//	
//	public WebDriver getDriver() {
//		return driver;
//	}
//}
