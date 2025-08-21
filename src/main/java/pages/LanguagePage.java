package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LanguagePage extends BasePage{
    public LanguagePage(){

    }

    @FindBy(xpath="//*[@id=\"__next\"]//ul/li[5]")
    private WebElement azLanguage;


    @FindBy(xpath="//*[@id=\"__next\"]//ul/li[5]//ul/li[2]")
    private WebElement enLanguage;

    @FindBy(xpath="//*[@id=\"__next\"]//ul/li[5]//ul/li[3]")
    private WebElement ruLanguage;


    @FindBy(xpath="//li[@class='header_menu_item__bcxDA']//a[@class='header_menu_link__BI7Cq' and @href='/en/contact' and text()='Contact']")
    private WebElement contactPage;




    public void clickAzBtn(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(azLanguage));
        waitAndClick(azLanguage);
    }

    public void clickEngBtn(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(enLanguage));
        waitAndClick(enLanguage);
    }

    public void clickRusBtn(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(ruLanguage));
        waitAndClick(ruLanguage);
    }



    public void clickContactPage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(contactPage));
        waitAndClick(contactPage);
    }




}
