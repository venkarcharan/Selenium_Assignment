package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.DecathlonPage;

public class DecathlonTest extends BaseClass {

    @Test
    public void shoppingFlowTest() {

        DecathlonPage page = new DecathlonPage(driver);

        System.out.println("Searching Tent...");
        page.searchProduct("Tent");

        System.out.println("Adding Tent...");
        page.addToCart();

        System.out.println("Searching Yoga Mat...");
        page.searchProduct("Yoga Mat");

        System.out.println("Adding Yoga Mat...");
        page.addToCart();

        System.out.println("Opening Cart...");
        page.openCart();

        System.out.println("Increasing Quantity...");
        page.increaseQuantity();

        System.out.println("Decreasing Quantity...");
        page.decreaseQuantity();

        System.out.println("Removing Product...");
        page.removeProduct();

        System.out.println("Test Completed Successfully");

    }
}