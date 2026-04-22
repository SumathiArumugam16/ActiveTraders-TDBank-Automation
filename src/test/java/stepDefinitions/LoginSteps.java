package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {

    LoginPage loginpage = new LoginPage();

   
@Given("the user open the Login page")
public void openWebsite(){
    System.out.println("Opening the login page...");
    loginpage.openWebsite();
}
  @When("the user enters valid username and password")
public void enterCredentials(){
    System.out.println("Enter the Credentials...");
    loginpage.credentials("test@gmail.com", "test123");
}  
    
@Then("the user should be redirected to the dashboard page")
public void openDashboard(){
    System.out.println("Opening the dashboard page...");
    
} 
    

    

}
