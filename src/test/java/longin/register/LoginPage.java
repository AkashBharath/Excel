package longin.register;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration; 
import java.util.Date;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {
	@Test
	
	public  void validateLogin(){
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://tutorialsninja.com/demo/");
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		driver.findElement(By.id("input-firstname")).sendKeys("Arun");
		driver.findElement(By.id("input-lastname")).sendKeys("kumar");
		driver.findElement(By.id("input-email")).sendKeys( email());
		driver.findElement(By.id("input-telephone")).sendKeys("123345669");
		driver.findElement(By.id("input-password")).sendKeys("Ar122334un");
		driver.findElement(By.id("input-confirm")).sendKeys("Ar122334un");
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();
		driver.findElement(By.xpath("//a[text()='Continue']")).click();
		
		Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());
		
		String actualRe = "Your Account Has Been Created!";
		
		Assert.assertEquals(driver.findElement(By.xpath("//div[@id='content']/h1")).getText(),"actualRe");
		 
		String actualresultone = "Congratulations! Your new account has been successfully created!";
		String actualresulttwo = "You can now take advantage of member privileges to enhance your online shopping experience with us.";
		String actualresultthree = "If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
		String actualresultfour = " contact us";
		 
		String expectedresult = driver.findElement(By.xpath("//div[@id ='common-success']")).getText();
		
		Assert.assertTrue( expectedresult.contains(actualresultone));
		Assert.assertTrue( expectedresult.contains(actualresulttwo));
		Assert.assertTrue( expectedresult.contains(actualresultthree));
		Assert.assertTrue( expectedresult.contains(actualresultfour));
		
		                driver.quit();
	}
	
	public static String email() {	
		   Date date = new Date();
	       String emailadd = date.toString().replaceAll("\\s", "").replaceAll("\\:", "")+"@gmail.com";
	       return emailadd;
	  
			
	}

	
	
	}
	
	
	

	
	
	


