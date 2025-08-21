package pages;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.Instant;
import java.util.*;

import static io.opentelemetry.context.Context.root;

public class SliderPage extends BasePage{
    public SliderPage(){

    }

    @FindBy(xpath="//div[@class='heading_title__za7At' and normalize-space()='Xəbərlər və bloq']")
    private WebElement newsSection;

    @FindBy(xpath="(//div[contains(@class,'row') and .//div[contains(@class,'heading_title') and normalize-space()='Xəbərlər və bloq']]//div[contains(@class,'home-news_direction')])[1]")
    private WebElement rightArrow;

    @FindBy(xpath="(//div[contains(@class,'row') and .//div[contains(@class,'heading_title') and normalize-space()='Xəbərlər və bloq']]//div[contains(@class,'home-news_direction')])[2]")
    private WebElement leftArrow;

    @FindBy(xpath="//a[@class='home-news_more__w4gP8' and normalize-space()='Daha çox']")
    private WebElement seeMoreButton;



    public void scrollNews() {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", newsSection);
    }

    public void clickNext() {
       rightArrow.click();
    }

    public void clickPrev() {
       leftArrow.click();
    }

    public void clickSeeMore(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(seeMoreButton)).click();
    }


}
