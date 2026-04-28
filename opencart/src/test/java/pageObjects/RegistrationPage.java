package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

	public RegistrationPage(WebDriver driver) {

		super(driver);
	}
	
	@FindBy (xpath = "//input[@id='Newsletter']") WebElement option;
	@FindBy (xpath = "//button[@id='register-button']") WebElement registerButton;

	public void genderButton(String GenderName) {

		driver.findElement(By.xpath("//label[text()='" +GenderName+ "']")).click();
	}


	public void firstName(String FirstName) {

		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys(FirstName);

	}
	public void lastName(String LastName) {
		driver.findElement(By.xpath("//input[@id='LastName']")).sendKeys(LastName);

	}

	public void email(String Email) {
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(Email);

	}
	public void optionButton() {
		option.click();

	}

	public void passWord(String Password) {
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(Password);
	}


	public void confirmPassWord(String ConfirmPassword) {
		driver.findElement(By.xpath("//input[@id='ConfirmPassword']")).sendKeys(ConfirmPassword);
	}


	public void registerButton () {
		registerButton.click();
	}


}
