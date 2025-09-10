//package com.example.automationtestingbasics.stepdefinitions;
//import com.example.automationtestingbasics.pages.UserLoginPage;
//import com.example.automationtestingbasics.utils.PropertiesUtil;
//import io.cucumber.java.en.*;
//import java.io.IOException;
//import static com.example.automationtestingbasics.stepdefinitions.Hooks.baseTest;
//
//public class UserLoginSteps {
//
//    private UserLoginPage userPage;
//    private PropertiesUtil propUtil;
//
//    @Given("I am on the user login page")
//    public void i_am_on_the_user_login_page() throws IOException {
//        baseTest.driver.get("https://testautomationpractice.blogspot.com/");
//        userPage = new UserLoginPage(baseTest.driver);
//        propUtil = new PropertiesUtil("src/test/resources/testdata/userlogin.properties");
//    }
//
//    @When("I enter the name")
//    public void i_enter_the_name() {
//        userPage.enterName(propUtil.getProperty("name"));
//    }
//
//    @When("I enter the email")
//    public void i_enter_the_email() {
//        userPage.enterEmail(propUtil.getProperty("email"));
//    }
//
//    @When("I enter the address")
//    public void i_enter_the_address() {
//        userPage.enterAddress(propUtil.getProperty("address"));
//    }
//
//    @When("I enter the phone")
//    public void i_enter_the_phone() {
//        userPage.enterPhone(propUtil.getProperty("phone"));
//    }
//
//    @Then("the user form submission should succeed")
//    public void the_user_form_submission_should_succeed() {
//        // Add assertions if applicable, e.g. check success message or page state
//    }
//}
