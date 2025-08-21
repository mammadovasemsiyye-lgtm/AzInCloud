package stepDefinition;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.LanguagePage;

public class LanguageStep {
    public LanguagePage languagePage;

    public LanguageStep() {

        languagePage = new LanguagePage();
    }

    @Given("The user is on the homepage")
    public void onTheHomepage() {

    }



    @When("The user clicks the language selection button")
    public void clickLanguageButton() {
        languagePage.clickAzBtn();
        ExtentManager.getTest().log(Status.INFO, "The user clicks the language selection button");

    }

    @When("The user selects Russian from the language options")
    public void selectRussianLanguage() {
        languagePage.clickRusBtn();
        ExtentManager.getTest().log(Status.INFO, "The user selects Russian from the language options");

    }

    @Then("The user selects English from the language options")
    public void selectEnglishLanguage() {
        languagePage.clickEngBtn();
        ExtentManager.getTest().log(Status.INFO, "The user selects English from the language options");

    }

    @Then("The User clicks Contact page")
    public void theUserClicksContactPage() {
        languagePage.clickContactPage();
        ExtentManager.getTest().log(Status.INFO, "The User clicks Contact page");

    }



}
