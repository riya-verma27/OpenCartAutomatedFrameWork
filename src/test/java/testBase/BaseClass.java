package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import java.net.URL;
import org.openqa.selenium.remote.RemoteWebDriver;

import org.apache.commons.text.RandomStringGenerator;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.Parameters;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass {

public static WebDriver driver;
public Logger logger;
public Properties prop;
	
	@BeforeClass(groups={"Sanity", "Master","Regression"})
	//set up is required only once, therefore, before class is used
	@Parameters({"os","browser"})
	public void setUp(String os, String browser) throws IOException {
		//Loading config file
		FileReader file = new FileReader(System.getProperty("user.dir") + "/src/main/resources/config.properties");
		prop = new Properties();
		prop.load(file);
		
		logger = LogManager.getLogger(this.getClass());
		
		if(prop.getProperty("execution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities capabilities = new DesiredCapabilities();
			//os
			if(os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.MAC);
			}
			else if(os.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("linux")) {
				capabilities.setPlatform(Platform.LINUX);
			}
			else {
				System.out.println("No Matching OS");
				return;
			}
			//browser
			switch(browser.toLowerCase()) {
			case "chrome": capabilities.setBrowserName("chrome"); break;
			case "edge": capabilities.setBrowserName("edge"); break;
			case "firefox": capabilities.setBrowserName("firefox"); break;
			case "safari":capabilities.setBrowserName("safari"); break;
			default: System.out.println("No matching browser"); return;
			}
			URL gridUrl = new URL("http://localhost:4444");
			driver = new RemoteWebDriver(gridUrl, capabilities);
		}
		if(prop.getProperty("execution_env").equalsIgnoreCase("local")) {
			switch(browser.toLowerCase()) {

			case "chrome":
			    WebDriverManager.chromedriver().setup();
			    driver = new ChromeDriver();
			    break;

			case "edge":
			    WebDriverManager.edgedriver().setup();
			    driver = new EdgeDriver();
			    break;

			case "firefox":
			    WebDriverManager.firefoxdriver().setup();
			    driver = new FirefoxDriver();
			    break;

			case "safari":
			    driver = new SafariDriver();
			    break;
			}
		}

		driver.manage().deleteAllCookies();
		driver.get(prop.getProperty("appURL")); //Reading URL from properties file
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	}
	@AfterClass(groups={"Sanity", "Master","Regression"})
	public void tearDown() {
	    if(driver!=null) {
	        driver.quit();
	    }
	}
	public String randomString() {
		//This method is used to generate random strings, since we can't register with same data every time
		//RandomStringGenerator class is present under Apache Commons Text
		RandomStringGenerator generator = new RandomStringGenerator.Builder()
		        .withinRange('a', 'z')
		        .build();

		return generator.generate(5);
	}
	public String randomNumber() {
		RandomStringGenerator generator = new RandomStringGenerator.Builder()
		        .withinRange('0', '9')
		        .build();
		return generator.generate(10);
	}
	
	public String randomPassword() {

	    RandomStringGenerator generator = new RandomStringGenerator.Builder()
	            .withinRange('0', 'z') // covers digits + uppercase + lowercase
	            .filteredBy(Character::isLetterOrDigit)
	            .build();

	    return generator.generate(10);
	}
	
	public String captureScreen(String tname) throws IOException{
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath = System.getProperty("user.dir") + "/screenshots/" + tname + "_" + timeStamp + ".png";
		File targetFile = new File(targetFilePath);
		sourceFile.renameTo(targetFile);
		return targetFilePath;
	}
}
