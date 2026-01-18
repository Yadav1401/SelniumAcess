package bdd;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MultipleScenario {

	WebDriver d;
	String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	
	@Given("we are on login page")
	public void we_are_on_login_page() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	    d=new ChromeDriver();
	    d.get(url);
	    Thread.sleep(6000);
	}

	@When("we will enter a valid username in username field")
	public void we_will_enter_a_valid_username_in_username_field() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	    d.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
	    Thread.sleep(3000);
  
	}

	@And("we will enter a valid password in password field of OrangeHRM")
	public void we_will_enter_a_valid_password_in_password_field_of_orange_hrm() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	   d.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
	   Thread.sleep(2000);
	}

	@Then("will click on login button")
	public void will_click_on_login_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	   d.findElement(By.xpath("//button[contains(.,'Login')]")).click();
	   Thread.sleep(5000);
	}

	@When("we will mouse hover on Admin option")
	public void we_will_mouse_hover_on_admin_option() {
	    // Write code here that turns the phrase above into concrete actions
	    new Actions(d).moveToElement(d.findElement(By.xpath("//a[contains(.,'Admin')]"))).perform();
	}

	@When("we will mouse hover on PIM option")
	public void we_will_mouse_hover_on_pim_option() {
	    // Write code here that turns the phrase above into concrete actions
	    new Actions(d).moveToElement(d.findElement(By.xpath("//a[contains(.,'PIM')]"))).perform();
	}

	@When("we will mouse hover on Leave option")
	public void we_will_mouse_hover_on_leave_option() {
	    // Write code here that turns the phrase above into concrete actions
	    new Actions(d).moveToElement(d.findElement(By.xpath("//span[contains(.,'Leave')]"))).perform();
	}

	@When("we will mouse hover on Time option")
	public void we_will_mouse_hover_on_time_option() {
	    // Write code here that turns the phrase above into concrete actions
		new Actions(d).moveToElement(d.findElement(By.xpath("//a[contains(.,'Time')]"))).perform();
	}

	@When("we will mouse hover on Recruitment option")
	public void we_will_mouse_hover_on_recruitment_option() {
	    // Write code here that turns the phrase above into concrete actions
		new Actions(d).moveToElement(d.findElement(By.xpath("//span[contains(.,'Recruitment')]"))).perform();
	}

	@When("we will mouse hover on My Info option")
	public void we_will_mouse_hover_on_my_info_option() {
	    // Write code here that turns the phrase above into concrete actions
		new Actions(d).moveToElement(d.findElement(By.xpath("//span[contains(.,'My Info')]"))).perform();
	}

	@When("we will mouse hover on Performance option")
	public void we_will_mouse_hover_on_performance_option() {
	    // Write code here that turns the phrase above into concrete actions
		new Actions(d).moveToElement(d.findElement(By.xpath("//span[contains(.,'Performance')]"))).perform();
	}

	@When("we will mouse hover on Dashboard option")
	public void we_will_mouse_hover_on_dashboard_option() {
	    // Write code here that turns the phrase above into concrete actions
		new Actions(d).moveToElement(d.findElement(By.xpath("//span[contains(.,'Dashboard')]"))).perform();
	}

	@When("we will mouse hover on Directory option")
	public void we_will_mouse_hover_on_directory_option() {
	    // Write code here that turns the phrase above into concrete actions
		new Actions(d).moveToElement(d.findElement(By.xpath("//span[contains(.,'Directory')]"))).perform();
	}

	@When("we will mouse hover on Maintenance option")
	public void we_will_mouse_hover_on_maintenance_option() {
	    // Write code here that turns the phrase above into concrete actions
		new Actions(d).moveToElement(d.findElement(By.xpath("//span[contains(.,'Maintenance')]"))).perform();
	}

	@When("we will mouse hover on Claim option")
	public void we_will_mouse_hover_on_claim_option() {
	    // Write code here that turns the phrase above into concrete actions
		new Actions(d).moveToElement(d.findElement(By.xpath("//a[contains(.,'Claim')]"))).perform();
	}

	@Then("we will mouse hover on Buzz option")
	public void we_will_mouse_hover_on_buzz_option() {
	    // Write code here that turns the phrase above into concrete actions
		new Actions(d).moveToElement(d.findElement(By.xpath("//span[contains(.,'Buzz')]"))).perform();
	}

	@When("we will navigate to PIM option and click on add button")
	public void we_will_navigate_to_pim_option_and_click_on_add_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	    d.findElement(By.xpath("//a[contains(.,'PIM')]")).click();
	    Thread.sleep(2000);
	    d.findElement(By.xpath("//button[contains(.,'Add')]")).click();
	    Thread.sleep(2000);
	}

	@When("^we will enter (.*) in firstname field$")
	public void we_will_enter_rizwan_in_firstname_field(String fname) {
	    // Write code here that turns the phrase above into concrete actions
	    d.findElement(By.xpath("//input[@name='firstName']")).sendKeys(fname);
	}

	@And("^we will enter (.*) in middlename field$")
	public void we_will_enter_abcd_in_middlename_field(String mname) {
	    // Write code here that turns the phrase above into concrete actions
	    d.findElement(By.xpath("//input[@name='middleName']")).sendKeys(mname);
	}

	@When("^we will enter (.*) in lastname field$")
	public void we_will_enter_patel_in_lastname_field(String lname) {
	    // Write code here that turns the phrase above into concrete actions
	    d.findElement(By.xpath("//input[@name='lastName']")).sendKeys(lname);
	}

	@Then("we will click on save button")
	public void we_will_click_on_save_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	    d.findElement(By.xpath("//button[@type='submit']")).click();
	    Thread.sleep(2000);
	    d.findElement(By.xpath("//a[contains(.,'PIM')]")).click();
	    Thread.sleep(2000);
	    d.findElement(By.xpath("//button[contains(.,'Add')]")).click();
	}

	@When("^we will enter (.*) in firstname field$")
	public void we_will_enter_saloni_in_firstname_field(String fname) {
	    // Write code here that turns the phrase above into concrete actions
		d.findElement(By.xpath("//input[@name='firstName']")).sendKeys(fname);
	}

	@And("^we will enter (.*) in middlename field$")
	public void we_will_enter_tvs_in_middlename_field(String mname) {
	    // Write code here that turns the phrase above into concrete actions
		d.findElement(By.xpath("//input[@name='middleName']")).sendKeys(mname);
	}

	@When("^we will enter (.*) in lastname field$")
	public void we_will_enter_patil_in_lastname_field(String lname) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		d.findElement(By.xpath("//input[@name='lastName']")).sendKeys(lname);
		Thread.sleep(2000);
		d.findElement(By.xpath("//button[@type='submit']")).click();
	}

	
}
