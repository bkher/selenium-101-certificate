package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SimpleFormPage extends BasePage {

    private final By userMessageInput = By.cssSelector("#user-message");
    private final By showMessageButton = By.xpath("//button[normalize-space()='Get Checked Value']");
    private final By resultMessageText = By.cssSelector("#message");

    // -----------------------------
    // Constructor
    // -----------------------------
    public SimpleFormPage(WebDriver driver) {
        super(driver);
    }


    /** enterMessage(message: string) */
    public void enterMessage(String message) {
        driver.findElement(userMessageInput).clear();
        driver.findElement(userMessageInput).sendKeys(message);
    }

    /** showMessage() */
    public void showMessage() {
        driver.findElement(showMessageButton).click();
    }

    /** expectMessage(message: string) */
    public void expectMessage(String message) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(resultMessageText));

        String actual = driver.findElement(resultMessageText).getText();
        if (!actual.equals(message)) {
            throw new AssertionError("Expected message: " + message + " but found: " + actual);
        }
    }
}
