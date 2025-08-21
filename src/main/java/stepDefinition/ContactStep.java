package stepDefinition;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.BlogPage;
import pages.ContactPage;

public class ContactStep {
    public ContactPage contactPage;

    public ContactStep() {

        contactPage = new ContactPage();
    }

    @Given("The user is on the Contact page")
    public void userOnContactPage() {
        ExtentManager.getTest().log(Status.INFO, "The user is on the Contact page");


    }

    @When("User enters {string}")
    public void userEnters(String email) {
    contactPage.enterEmail(email);
        ExtentManager.getTest().log(Status.INFO, "User enters {string}");

    }


    @When("The user clicks the Subscribe button")
    public void clickSubscribeButton() {
      contactPage.clickSubmitButton();
        ExtentManager.getTest().log(Status.INFO, "The user clicks the Subscribe button");

    }


    @Then("The User close modal")
    public void theUserCloseModal() {
        contactPage.closeModalButton();
        ExtentManager.getTest().log(Status.INFO, "The User close modal");

    }

    @Then("The User goes to the HomePage")
    public void userGoesToTheHomePage() {
        contactPage.goToHomePage();
        ExtentManager.getTest().log(Status.INFO, "User goes to the HomePage");

    }

    @When("The user clicks the Person button")
    public void theUserClicksThePersonButton() {
        contactPage.clickPersonButton();
        ExtentManager.getTest().log(Status.INFO, "The user clicks the Person button");

    }



    @When("The user clicks Logout")
    public void theUserClicksLogout() {
        contactPage.clickLogOut();
        ExtentManager.getTest().log(Status.INFO, "The user clicks Logout");

    }
}
