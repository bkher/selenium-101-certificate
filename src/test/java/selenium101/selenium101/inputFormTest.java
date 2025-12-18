package selenium101.selenium101;

import org.testng.annotations.Test;

import pages.HomePage;
import pages.InputFormPage;

public class inputFormTest extends BaseTest {

	@Test(description = "Scenario 3: Input Form Submit end-to-end")
	public void inputFormEndToEnd() {

		HomePage home = new HomePage(driver);
		InputFormPage form = new InputFormPage(driver);

		home.openHomePage();
		home.openInputFormSubmit();
		form.submitEmptyAndExpectValidation();

		form.fillForm("John Doe", "john.doe@example.com", "Secret!234", "Acme Inc.", "acme.example", "United States",
				"New York", "1 Main St", "Suite 100", "NY", "10001");

		form.submitAndExpectSuccess();
	}

}
