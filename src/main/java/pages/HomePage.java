package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

	// -----------------------------
	// Locators (inside the class)
	// -----------------------------
	private final String HOME_URL = "https://www.lambdatest.com/selenium-playground/";

	private final By simpleFormDemoLink = By.linkText("Simple Form Demo");

	private final By dragDropSlidersLink = By.linkText("Drag & Drop Sliders");

	private final By inputFormSubmitLink = By.linkText("Input Form Submit");

	// -----------------------------
	// Constructor
	// -----------------------------
	public HomePage(WebDriver driver) {
		super(driver);
	}

	// -----------------------------
	// Page Actions
	// -----------------------------
	public void openHomePage() {
		driver.get(HOME_URL);
		wait.until(ExpectedConditions.urlContains("/selenium-playground"));
	}

	public void openSimpleFormDemo() {
		driver.findElement(simpleFormDemoLink).click();
		wait.until(ExpectedConditions.urlContains("/simple-form-demo"));
	}

	public void openDragDropSliders() {
		driver.findElement(dragDropSlidersLink).click();
		wait.until(ExpectedConditions.urlContains("/drag-drop-range-sliders-demo"));
	}

	public void openInputFormSubmit() {
		driver.findElement(inputFormSubmitLink).click();
		wait.until(ExpectedConditions.urlContains("/input-form-demo"));
	}
}
