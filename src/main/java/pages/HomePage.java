package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Instant;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

public class HomePage extends BasePage {

    public HomePage(){
    }


    @FindBy(xpath="//section[contains(@class,'home-products_section__AWyCC')]")
    private WebElement productsSection;

    @FindBy(xpath="//span[@class='home-products_more__91z2V' and text()='Daha çox']")
    private WebElement productsLink;

    @FindBy(xpath="//a[@href='/az/products/13' and .//div[contains(@class,'products-item_name') and normalize-space()='Xərc Hesabatları']]")
    private WebElement productsCard;

    @FindBy(xpath="//li[contains(@class,'products-tab_item__')][.//span[normalize-space()='Gözlənilən məhsullar']]")
    private WebElement productsTab;

    @FindBy(xpath = "//a[contains(@class,'products-item_linkEl__')]")
    private List<WebElement> cards;



    public void scrollToSection() {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", productsSection);
    }

    public void clickMoreBtn(){
   waitAndClick(productsLink);

    }

    public void clickProduct(){

        productsCard.click();
    }

    public void goBackPage() {

        driver.navigate().back();
    }


    public void clickProductTab(String tabName){
    waitAndClick(productsTab);
    }


    //Hər dəfə fərqli carda klik edir
    public void clickAnyCard() {

        if (cards.isEmpty()) {
            throw new NoSuchElementException("No product cards found!");
        }
        cards.get(new Random().nextInt(cards.size())).click();

    }


    public void goToHomePage() {

        super.goToHomePage();
    }


}

