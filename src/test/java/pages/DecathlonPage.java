package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseClass;

public class DecathlonPage extends BaseClass {

    WebDriver driver;
    WebDriverWait wait;

    public DecathlonPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    }

    // ================= SEARCH =================

    @FindBy(xpath = "//input[@type='search']")
    WebElement searchBox;

    // ================= CART =================

    @FindBy(xpath = "//a[@data-test-id='header-desktop:cart-link']")
    WebElement cartIcon;

    // ================= QUANTITY =================

    @FindBy(xpath = "//button[@data-test-id='qty-increase-button']")
    WebElement increaseQty;

    @FindBy(xpath = "//button[@data-test-id='qty-decrease-button']")
    WebElement decreaseQty;

    // ================= DELETE =================

    @FindBy(xpath = "//button[.//*[name()='svg' and @data-test-id='button:delete-button']]")
    WebElement deleteButton;

    @FindBy(xpath = "//button[.//span[text()='Delete']]")
    WebElement confirmDelete;

    // ===========================================================
    // SEARCH PRODUCT
    // ===========================================================

    public void searchProduct(String product) {

        wait.until(ExpectedConditions.visibilityOf(searchBox));

        wait.until(ExpectedConditions.elementToBeClickable(searchBox));

        searchBox.click();

        wait.until(ExpectedConditions.attributeToBe(searchBox, "value", ""));

        searchBox.sendKeys(Keys.CONTROL + "a");
        searchBox.sendKeys(Keys.DELETE);

        searchBox.sendKeys(product);

        waitFor5Seconds();

        searchBox.sendKeys(Keys.ENTER);

        waitFor5Seconds();

    }

    // ===========================================================
    // ADD TO CART
    // ===========================================================

    public void addToCart() {

        WebElement addButton = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("(//button[@data-test-id='add-to-cart-button'])[1]")));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", addButton);

        wait.until(ExpectedConditions.visibilityOf(addButton));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", addButton);

        waitFor5Seconds();

    }

    // ===========================================================
    // OPEN CART
    // ===========================================================

    public void openCart() {

        wait.until(ExpectedConditions.visibilityOf(cartIcon));

        ((JavascriptExecutor) driver).executeScript(
                "window.scrollTo(0,0);");

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", cartIcon);

        waitFor5Seconds();

    }

    // ===========================================================
    // INCREASE QUANTITY
    // ===========================================================

    public void increaseQuantity() {

        wait.until(ExpectedConditions.elementToBeClickable(increaseQty));

        increaseQty.click();

        waitFor5Seconds();

    }

    // ===========================================================
    // DECREASE QUANTITY
    // ===========================================================

    public void decreaseQuantity() {

        wait.until(ExpectedConditions.elementToBeClickable(decreaseQty));

        decreaseQty.click();

        waitFor5Seconds();

    }

    // ===========================================================
    // REMOVE PRODUCT
    // ===========================================================

    public void removeProduct() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement deleteIcon = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[name()='svg' and @data-test-id='button:delete-button']")));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", deleteIcon);

        wait.until(ExpectedConditions.visibilityOf(deleteIcon));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].dispatchEvent(new MouseEvent('click',{bubbles:true}));",
                deleteIcon);

        WebElement confirmDelete = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[@data-test-id='button:delete-item']")));

        confirmDelete.click();

    }
}