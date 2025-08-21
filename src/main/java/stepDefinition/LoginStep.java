package stepDefinition;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.*;
import lombok.extern.slf4j.Slf4j;
import pages.LoginPage;

@Slf4j
public class LoginStep {
    public LoginPage loginPage;

    public LoginStep(){
        loginPage=new LoginPage();

    }

    @Given("User navigate to  the homepage")
    public void goHomePage() {
        String firstPage = "https://azincloud.az/az/login";
        loginPage.driver.get(firstPage);
        loginPage.driver.manage().window().maximize();
        ExtentManager.getTest().log(Status.INFO, " User navigate to  the homepage");
    }

    @Given("User clicks on the login button")
    public void clickLoginButton() {
    loginPage.clickLoginBtn();
        ExtentManager.getTest().log(Status.INFO, " User clicks on the login button");

    }

    @When("User enters {string} and {string}")
    public void enterCredential(String email, String password) {
    loginPage.enterEmail(email);
    loginPage.enterPassword(password);
        ExtentManager.getTest().log(Status.INFO, "User enters {string} and {string}");


    }

    @Then("Clicks on the Daxil ol  button and proceeds to the homepage")
    public void clickSubmitButton() {
    loginPage.clickSubmitBtn();
        ExtentManager.getTest().log(Status.INFO, " Clicks on the Daxil ol  button and proceeds to the homepage");

    }


    @And("User clicks Məlumatlar button")
    public void clicksİnfoButton() {
        loginPage.clickUserBtn();
        ExtentManager.getTest().log(Status.INFO, " User clicks Məlumatlar button");

    }

    @Then("User clicks Bulud konsolu button")
    public void clickCloudButton() throws InterruptedException {
        loginPage.clickCloudBtn();
        ExtentManager.getTest().log(Status.INFO, " User clicks Bulud konsolu button");

    }

    @Then("User goes home page")
    public void userGoHomePage() {
        loginPage.goToHomePage();
        ExtentManager.getTest().log(Status.INFO, " User goes home page");

    }
}
