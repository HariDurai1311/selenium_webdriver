package day41;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FDCalculator {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html?classic=true");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@id='wzrk-cancel']")).click();
		
		String filepath= System.getProperty("user.dir")+"\\testdata\\AutomationTestData.xlsx"; 
		
		int row=ExcelUtils.getRowCount(filepath, "Sheet1");
		System.out.println(row);
		
		for (int i=1; i<=row; i++)
		{
			//Read data from excel
			String principle=ExcelUtils.getCellData(filepath, "Sheet1",i, 0);
			String rateofinterest=ExcelUtils.getCellData(filepath, "Sheet1",i, 1);
			String period1=ExcelUtils.getCellData(filepath, "Sheet1",i, 2);
			String period2=ExcelUtils.getCellData(filepath, "Sheet1",i, 3);
			String frequency=ExcelUtils.getCellData(filepath, "Sheet1",i, 4);
			String exp_result=ExcelUtils.getCellData(filepath, "Sheet1",i, 5);
				
			//pass above data into application
			driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(principle);
			driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(rateofinterest);
			driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(period1);
			
			Select perdrp= new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
			perdrp.selectByVisibleText(period2);
			
			Select fredrp= new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			fredrp.selectByVisibleText(frequency);
			
			driver.findElement(By.xpath("//div[@class='cal_div']//a[1]")).click();//Click on Calculate 
			
			
			//Validation
			String act_result=driver.findElement(By.xpath("//span[@class='gL_27']//strong")).getText();
			ExcelUtils.setCellData(filepath, "Sheet1", i , 7, act_result);
			System.out.println(act_result);
			if(Double.parseDouble(exp_result)==Double.parseDouble(act_result))
					{
				System.out.println("Test Passed");
				ExcelUtils.setCellData(filepath, "Sheet1", i , 8, "Passed");
				ExcelUtils.fillGreenColor(filepath, "Sheet1", i , 8);
				
					}
			else
			{
				System.out.println("Test Failed");
				ExcelUtils.setCellData(filepath, "Sheet1", i , 8, "Failed");
				ExcelUtils.fillRedColor(filepath, "Sheet1", i , 8);
			}
			
			driver.findElement(By.xpath("//img[@class='PL5']")).click();//Clicked on clear button
			
		}
		driver.quit();
		
	}

}
