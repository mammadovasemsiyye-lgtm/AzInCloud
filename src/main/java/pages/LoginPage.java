package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage  extends BasePage{

    public  LoginPage(){

    }


 @FindBy(xpath="//li[@class='login_active__tzRp8' and text()='Daxil ol']")
 private WebElement loginButton;

 @FindBy(id="sign-in_email")
 private WebElement emailField;

 @FindBy(id="sign-in_password")
 private WebElement passwordField;

 @FindBy(xpath="//button[@class='button_button__uSBSW sign-in_btn__QMSLq button_button_primary__rUZLl' and text()='Daxil ol']")
 private WebElement signInButton;

 @FindBy(xpath="//p[@class='header_btn__7eGpF' and text()='Şəmsiyyə Məmmədova']")
 private WebElement informationButton;

@FindBy(xpath="//li//a[@class='header_first__dhRHf' and contains(@href, 'https://auth.azincloud.az/login/jwt')]")
private WebElement  cloudButton;








public void clickLoginBtn(){
    loginButton.click();
}

public void enterEmail(String email){
    waitAndClick(emailField);
    emailField.sendKeys(email);
}

public void enterPassword(String password){
    waitAndClick(passwordField);
    passwordField.sendKeys(password);
}

public void clickSubmitBtn(){
    signInButton.click();
}

public void clickUserBtn(){

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    wait.until(ExpectedConditions.elementToBeClickable(informationButton)).click();
}

public void clickCloudBtn() throws InterruptedException {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    wait.until(ExpectedConditions.elementToBeClickable(cloudButton)).click();
    Thread.sleep(3000);
    closeNewTabAndReturn();


}


    public void goToHomePage() {
        super.goToHomePage();
    }
}
