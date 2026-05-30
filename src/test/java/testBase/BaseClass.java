package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	// Keeping it static so ExtentReportManager can safely interact with it
	// and captureScreen can capture screenshots using the active execution
	// instance.
	public static WebDriver driver;

	public Logger logger;
	public Properties p;

	@BeforeClass(groups = { "Sanity", "Regression", "Master" })
	@Parameters({ "os", "browser" })
	public void setup(String os, String br) throws IOException {

		// Loading config.properties file
		FileReader file = new FileReader(
				"C:\\Users\\Monther\\eclipse-workspace2027\\OpenCartPOM\\src\\main\\resources\\config.properties");
		p = new Properties();
		p.load(file);

		logger = LogManager.getLogger(this.getClass());

		if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {

			Platform platform;

			// Resolve Operating System Configuration
			if (os.equalsIgnoreCase("windows")) {
				platform = Platform.WIN11;
			} else if (os.equalsIgnoreCase("mac")) {
				platform = Platform.MAC;
			} 
			 else if (os.equalsIgnoreCase("linux")) {
					platform = Platform.LINUX;
				} 
			else {
				System.out.println("No Matching OS configured.");
				return;
			}

			// Handle execution via Modern Options classes instead of legacy
			// DesiredCapabilities
			switch (br.toLowerCase()) {
			case "chrome":
				ChromeOptions chromeOptions = new ChromeOptions();
				chromeOptions.setPlatformName(platform.toString());
				driver = new RemoteWebDriver(URI.create("http://192.168.1.102:4444/wd/hub").toURL(), chromeOptions);
				break;

			case "edge":
				EdgeOptions edgeOptions = new EdgeOptions();
				edgeOptions.setPlatformName(platform.toString());
				driver = new RemoteWebDriver(URI.create("http://192.168.1.102:4444/wd/hub").toURL(), edgeOptions);
				break;
			case "firefox":
			    FirefoxOptions firefoxOptions = new FirefoxOptions();
			    firefoxOptions.setPlatformName(platform.toString());
			    driver = new RemoteWebDriver(URI.create("http://192.168.1.102:4444/wd/hub").toURL(), firefoxOptions);
			    break;

			default:
				System.out.println("No Matching browser option configured for remote environment.");
				return;
			}
		}

		if (p.getProperty("execution_env").equalsIgnoreCase("local")) {
			switch (br.toLowerCase()) {
			case "chrome":
				driver = new ChromeDriver();
				break;
			case "edge":
				driver = new EdgeDriver();
				break;
			case "firefox":
				driver = new FirefoxDriver();
				break;
			default:
				System.out.println("Invalid browser");
				return;
			}
		}

		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get(p.getProperty("appURL")); // Reading url from properties file
		driver.manage().window().maximize();
	}

	@AfterClass(groups = { "Sanity", "Regression", "Master" })
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

	public String randomString() {
		return RandomStringUtils.secure().nextAlphabetic(5);
	}

	public String randomNumber() {
		return RandomStringUtils.secure().nextNumeric(10);
	}

	public String randomPassword() {
		String upper = RandomStringUtils.secure().nextAlphabetic(3).toUpperCase();
		String lower = RandomStringUtils.secure().nextAlphabetic(3).toLowerCase();
		String numbers = RandomStringUtils.secure().nextNumeric(3);
		String special = "!@#";

		return upper + lower + numbers + special;
	}

	// Made static so ExtentReportManager.java can call BaseClass.captureScreen()
	// without recreating a new instance that breaks the driver.
	public static String captureScreen(String tname) throws IOException {
		String timeStamp = new SimpleDateFormat("yyyyMMddhhss").format(new Date());
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile = new File(targetFilePath);
		sourceFile.renameTo(targetFile);

		return targetFilePath;
	}
}