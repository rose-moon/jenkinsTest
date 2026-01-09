package testScripts;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baseTest.baseSeleniumTest;

public class WebTables extends baseSeleniumTest{

	@BeforeSuite
	void createDriver() {
		setUp();
	}
	
	@BeforeTest()
	public void launch() {
		driver.get("https://demoqa.com/webtables");
	}
	
	@Test
	
	public void webTableValidations() throws InterruptedException {
		
		WebDriverWait  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='rt-table' and @role='grid']")));	
		
		JavascriptExecutor js = (JavascriptExecutor) driver; 
		WebElement table = driver.findElement(By.xpath("//div[@class='rt-table' and @role='grid']"));
		js.executeScript("window.scrollBy(0, 375);");
		Thread.sleep(2000);
		List<WebElement> rows = driver.findElements(By.xpath("//div[@class='rt-tr-group']"));
		for(int r =0 ;r<rows.size();r++) {
			
			List<WebElement> cells = rows.get(r).findElements(By.xpath(".//div[@class='rt-td']"));
			boolean hasData = false; 
			https://github.com/rose-moon/jenkinsTest.git
			for(int c = 0; c<cells.size(); c++) {
			
			String cellElement = cells.get(c).getText().trim(); 
			if(cellElement.isEmpty()) {
				continue;
			}
			hasData = true; 
			System.out.print(cellElement + " | ");
		}
			if(hasData) {
			System.out.println();
			}
		}
	
	}
	
	@AfterTest()
	void tearDown() {
		quit();
	}
}
