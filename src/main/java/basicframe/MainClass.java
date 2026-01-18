package basicframe;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MainClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver d=new ChromeDriver();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		
		POM p=new POM(d);
		
		p.username.sendKeys("Admin");
		Thread.sleep(2000);
		
		p.password.sendKeys("admin123");
		Thread.sleep(2000);
		
		p.login.click();
		Thread.sleep(5000);
		
		p.pIM.click();
		Thread.sleep(2000);
		
		p.add.click();
		Thread.sleep(2000);
		
		File f=new File ("C:\\Users\\91913\\Desktop\\SE.png");
		p.imageupload.sendKeys(f.getAbsolutePath());
		
		p.FirstName.sendKeys("Krishna");
		Thread.sleep(2000);
		
		p.MiddleName.sendKeys("R");
		Thread.sleep(2000);
		
		p.LastName.sendKeys("Yadav");
		Thread.sleep(2000);
		
		p.Save.click();
		Thread.sleep(2000);
		
		
	}

}