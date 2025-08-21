package stepDefinition;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.BlogPage;

public class BlogStep {
    public BlogPage blogPage;

    public BlogStep() {

        blogPage = new BlogPage();
    }

    @When("User scrolls  section")
    public void userScrollsSection() {
        blogPage.scrollSelector();
        ExtentManager.getTest().log(Status.INFO, "User scrolls  section");


    }

    @And("User clicks selector")
    public void clickSelector() {
        blogPage.clickSelector();
        ExtentManager.getTest().log(Status.INFO, "User clicks selector");

    }

    @Then("User clicks and chooses Blog option")
    public void clickBlog() {
        blogPage.clickBlogOption();
        ExtentManager.getTest().log(Status.INFO, "User clicks and chooses Blog option");

    }



    @When("User clicks a random blog card")
    public void clickRandomCard() {
        blogPage.clickRandomBlog();
        ExtentManager.getTest().log(Status.INFO, "User clicks a random blog card");


    }



    @And("Scrolls Blog card Detail")
    public void blogDetail() {
    blogPage.blogDetail();
        ExtentManager.getTest().log(Status.INFO, "Scrolls Blog card Detail");

    }

    @Then("User goes HomePage")
    public void userGoesHomePage() {
        blogPage.goToHomePage();
        ExtentManager.getTest().log(Status.INFO, "User goes HomePage");

    }
}
