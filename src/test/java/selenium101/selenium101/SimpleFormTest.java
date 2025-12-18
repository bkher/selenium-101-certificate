package selenium101.selenium101;

import org.testng.annotations.Test;

import pages.HomePage;
import pages.SimpleFormPage;

public class SimpleFormTest extends BaseTest{

	
	 @Test(description = "Scenario 1: Simple Form Demo message echo")
	    public void simpleFormMessageEcho() {

	        HomePage home = new HomePage(driver);
	        SimpleFormPage simple = new SimpleFormPage(driver);

	        home.openHomePage();
	        home.openSimpleFormDemo();

	        String message = "Welcome to LambdaTest";

	        simple.enterMessage(message);
	        simple.showMessage();
	        simple.expectMessage(message);
	    }
}
