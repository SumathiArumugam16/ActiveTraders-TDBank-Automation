package base;

import driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    
        @Before("@ui")
        public void setup()
    {
        System.out.println("Setting up the test environment for UI tests...");
        DriverFactory.initDriver();

    }
@After("@ui")
 public void tearDown()
    {
        System.out.println("Closing up the test environment for UI tests...");
        DriverFactory.initDriver();


}
}
