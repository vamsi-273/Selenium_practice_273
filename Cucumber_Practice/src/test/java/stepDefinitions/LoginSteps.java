package stepDefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;

import java.io.BufferedReader;
import java.io.FileReader;

public class LoginSteps {

    LoginPage loginPage;

    @Given("user is on SauceDemo login page")
    public void user_is_on_login_page() {
        Hooks.driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(Hooks.driver);
    }

    @When("user enters username {string} and password {string}")
    public void user_enters_credentials(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @And("user clicks login button")
    public void user_clicks_login() {
        loginPage.clickLogin();
    }

    @Then("user should see {string}")
    public void user_should_see(String result) {

        if(result.equals("success")) {
            Assert.assertTrue(Hooks.driver.getCurrentUrl().contains("inventory"));
        } else {
            Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface"));
        }
    }

    @When("user logs in using data from CSV")
    public void user_logs_in_using_data_from_csv() throws Exception {

        String path = "src/test/resources/testData/loinTestData.csv";

        BufferedReader br = new BufferedReader(new FileReader(path));
        String line;

        // Skip header
        br.readLine();

        while ((line = br.readLine()) != null) {

            Hooks.driver.get("https://www.saucedemo.com/");

            String[] data = line.split(",");

            String username = data[0];
            String password = data[1];
            String result = data[2];

            loginPage.enterUsername(username);
            loginPage.enterPassword(password);
            loginPage.clickLogin();

            if(result.equals("success")) {
                Assert.assertTrue(Hooks.driver.getCurrentUrl().contains("inventory"));
            } else {
                Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface"));
            }

            Hooks.driver.navigate().back(); // return to login page
        }

        br.close();
    }

}
