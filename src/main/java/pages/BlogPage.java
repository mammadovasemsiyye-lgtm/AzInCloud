package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.Instant;
import java.util.*;

public class BlogPage extends BasePage{


    public BlogPage(){

    }

    @FindBy(xpath="//div[@class='heading_title__za7At' and normalize-space()='Xəbərlər və bloq']")
    private WebElement blogTitle;

    @FindBy(xpath="//div[@class='ant-select-selector']//span[@class='ant-select-selection-item' and normalize-space()='Xəbərlər']")
    private WebElement clickSelector;

    @FindBy(xpath="//div[contains(@class,'ant-select-item-option-content') and normalize-space()='Bloq']")
    private WebElement blogOption;

    @FindBy(xpath="(//div[@class='row']//a[.//div[contains(@class,'news-card_card__')]])[1]")
    private WebElement blogCard;

    @FindBy(xpath="//div[contains(@class,'news-details_content__')]")
    private WebElement blogDetails;



    public void scrollSelector() {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", blogTitle);
    }


    public void clickSelector(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(clickSelector)).click();
    }


    public void clickBlogOption(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(blogOption)).click();
    }

    public void clickRandomBlog(){
    blogCard.click();
    }

        public void blogDetail(){
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", blogDetails);
        }


    public void goToHomePage() {
        super.goToHomePage();
    }


}
