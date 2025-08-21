package stepDefinition;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.*;
import pages.SliderPage;

import java.time.Duration;

public class SliderStep {
    public SliderPage sliderPage;

    public SliderStep(){
        sliderPage=new SliderPage();
    }


    @When("User scrolls {string}section")
    public void scrollsNewsSection(String arg0) {
        sliderPage.scrollNews();
        ExtentManager.getTest().log(Status.INFO, "User scrolls {string}section");
    }


    @When("User clicks the next button")
    public void clicksNextButton() {
        sliderPage.clickNext();
        sliderPage.waitOneSeconds();
        ExtentManager.getTest().log(Status.INFO, "User clicks the next button");


    }

    @And("User clicks the previous button")
    public void clicksPreviousButton() {
        sliderPage.clickPrev();
        sliderPage.waitOneSeconds();
        ExtentManager.getTest().log(Status.INFO, "User clicks the previous button");


    }


    @Then("User clicks \"See More\" button on this page")
    public void clickSeeMoreButton() {
        sliderPage.clickSeeMore();
        ExtentManager.getTest().log(Status.INFO, "User clicks \"See More\" button on this page");

    }

}
