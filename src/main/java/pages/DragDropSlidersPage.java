package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DragDropSlidersPage extends BasePage {

    public DragDropSlidersPage(WebDriver driver) {
        super(driver);
    }

    // --- Locators converted from Playwright ---
    private By sliderLocator(String labelText) {
        return By.xpath("//h4[contains(normalize-space(.), '" + labelText + "')]" +
                "/following-sibling::div//input[@type='range']");
    }

    private By sliderValueBoxLocator(String labelText) {
        return By.xpath("//h4[contains(normalize-space(.), '" + labelText + "')]" +
                "/following-sibling::div//output");
    }

    // --- Equivalent of Playwright setSliderTo ---
    public void setSliderTo(String labelText, int value) {
        WebElement slider = driver.findElement(sliderLocator(labelText));
        WebElement output = driver.findElement(sliderValueBoxLocator(labelText));

        // Ensure element is visible
        wait.until(d -> slider.isDisplayed());

        slider.click(); // focus the slider (like slider.focus() in Playwright)

        int currentVal = Integer.parseInt(output.getText());
        int tries = 0;

        while (currentVal != value && tries < 200) {
            if (currentVal < value) {
                slider.sendKeys(org.openqa.selenium.Keys.ARROW_RIGHT);
            } else {
                slider.sendKeys(org.openqa.selenium.Keys.ARROW_LEFT);
            }

            // Read updated value
            waitForSmallDelay();
            currentVal = Integer.parseInt(output.getText());
            tries++;
        }

        if (currentVal != value) {
            throw new RuntimeException("Slider value did not reach expected value " + value);
        }
    }

    private void waitForSmallDelay() {
        try { Thread.sleep(50); } catch (Exception e) {}
    }
}
