package baseTest;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

@Test
public class baseClass {

	public WebDriver driver; 
	
	@Parameters({"os", "browser"})
	public void setup(String os, String br) throws IOException {
		FileReader file=new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties");
		//Loading properties file
		    Properties prop=new Properties();
		    prop.load(file);
		    
			if(prop.getProperty("execution_env").equalsIgnoreCase("remote")) {
				DesiredCapabilities caps = new DesiredCapabilities(); 	
					if(os.equalsIgnoreCase("windows")) {
						caps.setPlatform(Platform.WIN11); 
					}
					else if(os.equalsIgnoreCase("mac")) {
						caps.setPlatform(Platform.MAC); 
					}
					else {
						System.out.println("No matching OS found");
						return;
					}
			
				switch (br.toLowerCase()) {
				case "chrome": 	caps.setBrowserName("chrome"); 	 break; 	
				case "edge": 	caps.setBrowserName("MicrosoftEdge");  break;	
				default: System.out.println("No matching browser"); return;
				}
				
			 driver = new RemoteWebDriver(new URL ("http://172.17.12.139:4444/wd/hub"), caps);  
			 // after selenium 4.11 adding Webdriver hub(wd/hub) isn't required
			}
			
			if(prop.getProperty("execution_env").equalsIgnoreCase("local")) {
				switch (br.toLowerCase()) {
				case "chrome": 	driver = new ChromeDriver(); break; 	
				case "edge": 	driver = new EdgeDriver(); 	 break;	
				case "firefox": driver = new FirefoxDriver(); 	 break;	
				default: System.out.println("Invalid browser Name"); return;
				} 
			}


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
