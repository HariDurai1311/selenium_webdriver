package day36;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		driver.manage().window().maximize();
		
		Actions act=new Actions(driver);
		
		//Min Slider
	    WebElement min_slider = driver.findElement(By.xpath("//span[@tabindex='0'][1]"));
	    System.out.println("Default Location of an Min Slider: " +min_slider.getLocation().getX());
	    
	   act.dragAndDropBy(min_slider,100 , 0).perform();
	   
	   System.out.println("Current Location of an Min Slider: " +min_slider.getLocation().getX());
	   
	   //Max Slider
	   WebElement max_slider = driver.findElement(By.xpath("//span[@tabindex='0'][2]"));
	   System.out.println("Default Location of an Max Slider: " +max_slider.getLocation().getX());
	    
	   act.dragAndDropBy(max_slider,-100 , 0).perform();
	   
	  System.out.println("Current Location of an Max Slider: " +max_slider.getLocation().getX());
	   
	   
		

	}

}
