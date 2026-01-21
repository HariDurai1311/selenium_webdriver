package day22;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment1 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https:www.demoblaze.com/index.html");
		
		driver.manage().window().maximize();
		
		List<WebElement> links=driver.findElements(By.className("list-group-item"));
		System.out.println("Number of Links:" +links.size());
		
		List<WebElement> Images=driver.findElements(By.tagName("img"));
		System.out.println("Number of Images:" +Images.size());

		List<WebElement> CarouselImages=driver.findElements(By.className("carousel-item"));
		System.out.println("Number of Carousel Images:" +CarouselImages.size());
	}

}
