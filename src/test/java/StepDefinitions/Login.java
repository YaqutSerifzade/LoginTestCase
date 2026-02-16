package StepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import static ConditionsType.ConditionsType.VISIBLE;
import static DriverConfig.DriverConfig.getDriver;
import static Locator.LoginLocator.*;

public class Login extends BaseMetods {

    @Given("the user navigate to the {string}")
    public void theUserNavigateToTheUrl(String url){
        getDriver().get(url);
    }

    @When("the user fill the {string}")
    public void theUserFillThe(String arg0) {
        getWebElement(username).sendKeys(arg0);
    }

    @And("the user create a new {string}")
    public void theUserCreateANew(String arg0) {
        getWebElement(password).sendKeys(arg0);
    }

    @And("user click the signUpBtn")
    public void userClickTheSignUpBtn() {
        getWebElement(loginButton).click();
    }

    @Then("Verify the errorMsj text is {string}")
    public void verifyTheErrorMsjTextIs(String arg0) {
    }
}

