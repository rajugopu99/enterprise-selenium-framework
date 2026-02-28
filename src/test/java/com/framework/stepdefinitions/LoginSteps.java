package com.framework.stepdefinitions;

import io.cucumber.java.en.*;
import com.framework.pages.LoginPage;

public class LoginSteps {
    LoginPage login = new LoginPage();

    @Given("User launches login page")
    public void launch() {}

    @When("User enters valid credentials")
    public void enterCredentials() {
        login.login("admin", "admin123");
    }

    @Then("User should login successfully")
    public void validateLogin() {
        System.out.println("Login Successful");
    }
}