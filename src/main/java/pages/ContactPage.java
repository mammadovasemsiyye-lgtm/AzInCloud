package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactPage extends BasePage{
    public ContactPage(){

    }



    @FindBy(xpath="//input[@placeholder='Email' and @class='ant-input css-1v5z42l ant-input-outlined' and @type='text']")
    private WebElement emailInput;

    @FindBy(xpath="//button[@type='submit' and text()='Subscribe']")
    private WebElement subscribeButton;

    @FindBy (xpath="//button[@class='modal_btnOk__DV3kG' and text()='Close']")
    private WebElement closeModal;

    @FindBy(xpath="//p[@class='header_btn__7eGpF' and text()='Şəmsiyyə Məmmədova']")
    private WebElement userButton;

    @FindBy(xpath="//*[@id=\"__next\"]/div[1]/header/div/div/div/div/div[3]/ul/li[6]/div/div/div/div/ul/li[4]")
    private WebElement logOut;




public void enterEmail(String email){
    scrollToElement(emailInput);
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.visibilityOf(emailInput));
    emailInput.sendKeys(email);
}

public void clickSubmitButton(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(subscribeButton));
        subscribeButton.click();
    }


    public void closeModalButton(){
    waitAndClick(closeModal);

    }

    public void goToHomePage(){

    }

    public void clickPersonButton(){
        waitAndClick(userButton);
    }

    public void clickLogOut(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(logOut));
        closeBrowser();
    }

}



