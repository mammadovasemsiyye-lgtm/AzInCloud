package stepDefinition;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.*;
import pages.HomePage;


public class HomeStep {
    public HomePage homePage;

    public HomeStep(){
        homePage = new HomePage();
    }


    @Given("User is in the Home Page")
    public void onHomePage() {
        homePage.goToHomePage();
        ExtentManager.getTest().log(Status.INFO, "User is in the Home Page");

    }


    @When("User scrolls down the page")
    public void scrollsDown() {
        homePage.scrollToSection();
        ExtentManager.getTest().log(Status.INFO, "User scrolls down the page");


    }

    @Then("User clicks \"See More\"button")
    public void user_clicks_see_more_button() {
      homePage.clickMoreBtn();
      homePage.waitOneSeconds();
        ExtentManager.getTest().log(Status.INFO, "User clicks \"See More\"button");

    }

    @When("User clicks on one of the product cards")
    public void clickProductCards() {
       homePage.clickProduct();
       homePage.waitOneSeconds();
        ExtentManager.getTest().log(Status.INFO, "User clicks on one of the product cards");


    }

    @When("User navigates back to the previous page")
    public void goBackPage() {
      homePage.goBackPage();
      homePage.waitOneSeconds();
        ExtentManager.getTest().log(Status.INFO, "User navigates back to the previous page");

    }

    @When("User clicks the {string} button")
    public void clickUpcoming(String tabName) {
        homePage.clickProductTab(tabName);
        ExtentManager.getTest().log(Status.INFO, "User clicks the {string} button");

    }

    //Hər dəfə fərqli carda klik edir
    @When("User clicks any product card")
    public void clicksAnyProductCard() {
        homePage.clickAnyCard();
        homePage.waitOneSeconds();
        ExtentManager.getTest().log(Status.INFO, "User clicks any product card");

    }

    @When("User returns to the homepage")
    public void goHomepage() {
        homePage.goToHomePage();
        ExtentManager.getTest().log(Status.INFO, "User returns to the homepage");

    }


}
