package bdd;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Loginformtest {
	
	WebDriver d;
	String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	
	@Given("we are on login page of OrangeHRM")
	public void we_are_on_login_page_of_orange_hrm() {
	    // Write code here that turns the phrase above into concrete actions
	    d=new ChromeDriver();
	    d.get(url);
	    d.manage().timeouts().implicitlyWait(Duration.ofMinutes(2));
	}

	@When("we will enter valid username in username field")
	public void we_will_enter_valid_username_in_username_field() {
	    // Write code here that turns the phrase above into concrete actions
	    d.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
	}

	@And("we will enter valid password in password field")
	public void we_will_enter_valid_password_in_password_field() {
	    // Write code here that turns the phrase above into concrete actions
	    d.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
	}

	@Then("we will click on login button")
	public void we_will_click_on_login_button() {
	    // Write code here that turns the phrase above into concrete action
	    d.findElement(By.xpath("//button[contains(.,'Login')]")).click();
		}
	@When("we click on PIM module")
	public void we_click_on_pim_module() {
	    // Write code here that turns the phrase above into concrete actions
	    d.findElement(By.xpath("//a[contains(.,'PIM')]")).click();
	}

	@When("we click on the Add button")
	public void we_click_on_the_add_button() {
	    // Write code here that turns the phrase above into concrete actions
	    d.findElement(By.xpath("//i[@class='oxd-icon bi-plus oxd-button-icon']")).click();
	}

	@When("we enter employee details")
	public void we_enter_employee_details() {
	    // Write code here that turns the phrase above into concrete actions
	    d.findElement(By.xpath("//input[@name='firstName']")).sendKeys("Rohit");
	    d.findElement(By.xpath("//input[@name='lastName']")).sendKeys("Yadav");
	}

	@When("we click on the save button")
	public void we_click_on_the_save_button() {
	    // Write code here that turns the phrase above into concrete actions
		d.findElement(By.xpath("//button[@type='submit']")).click();
	}

	@Then("the employee should be added successfully")
	public void the_employee_should_be_added_successfully() {
	    // Write code here that turns the phrase above into concrete actions
	    
	}

}
