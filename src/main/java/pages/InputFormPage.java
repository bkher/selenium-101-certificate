package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class InputFormPage extends BasePage {

    // -----------------------------
    // Locators
    // -----------------------------

    private final By nameInput = By.cssSelector("#name");
    private final By emailInput = By.cssSelector("#inputEmail4");
    private final By passwordInput = By.cssSelector("#inputPassword4");
    private final By companyInput = By.cssSelector("#company");
    private final By websiteInput = By.cssSelector("#websitename");

    private final By countrySelect = By.xpath("//*[@name='country']");
    private final By cityInput = By.cssSelector("#inputCity");
    private final By address1Input = By.cssSelector("#inputAddress1");
    private final By address2Input = By.cssSelector("#inputAddress2");
    private final By stateInput = By.cssSelector("#inputState");
    private final By zipInput = By.cssSelector("#inputZip");

    private final By submitButton = By.xpath("//button[normalize-space()='Submit']");
    private final By successText =
            By.xpath("//*[contains(text(),'Thanks for contacting us')]");

    // -----------------------------
    // Constructor
    // -----------------------------
    public InputFormPage(WebDriver driver) {
        super(driver);
    }


    /** Equivalent to submitEmptyAndExpectValidation() */
    public void submitEmptyAndExpectValidation() {
    	
      //  driver.findElement(submitButton).click();
        JavascriptExecutor js1 = (JavascriptExecutor) driver;
        js1.executeScript("arguments[0].click();", driver.findElement(submitButton));

        WebElement firstName = driver.findElement(nameInput);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        String validationMessage = (String) js.executeScript(
                "return arguments[0].validationMessage;", firstName);

        if (!validationMessage.equals("Please fill out this field.")) {
            throw new AssertionError("Expected validation tooltip but got: " + validationMessage);
        }
    }


    /** Equivalent to fillForm(data) */
    public void fillForm(
            String name, String email, String password, String company,
            String website, String country, String city, String address1,
            String address2, String state, String zip) {

        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(companyInput).sendKeys(company);
        driver.findElement(websiteInput).sendKeys(website);

        // Select country dropdown
        WebElement countryDropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(countrySelect)
        );

        Select select = new Select(countryDropdown);
        select.selectByVisibleText(country);

        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(address1Input).sendKeys(address1);
        driver.findElement(address2Input).sendKeys(address2);
        driver.findElement(stateInput).sendKeys(state);
        driver.findElement(zipInput).sendKeys(zip);
    }

    /** Equivalent to submitAndExpectSuccess() */
    public void submitAndExpectSuccess() {
    	JavascriptExecutor js1 = (JavascriptExecutor) driver;
        js1.executeScript("arguments[0].click();", driver.findElement(submitButton));
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(successText));
    }
}
