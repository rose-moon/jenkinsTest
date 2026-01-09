package baseTest;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;


public class baseSeleniumTest {

	public WebDriver driver;

	public void setUp() {
		WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        
	}
	
	public void quit() {
		driver.quit();
	}
	
	public String getScreenshot(String testCaseName , WebDriver driver) throws IOException{
		
		String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
		TakesScreenshot ts = (TakesScreenshot) driver; 
		File source = ts.getScreenshotAs(OutputType.FILE);
		File target = new File(System.getProperty("user.dir")+ "\\src\\test\\Screenshots" + testCaseName + " - " + timeStamp + ".png");
		FileUtils.copyFile(source, target);
		return System.getProperty("user.dir")+ "\\src\\test\\Screenshots" + testCaseName + " - " + timeStamp + ".png" ;
	}
	
}
