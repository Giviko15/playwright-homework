package ge.tbc.testautomation.testng1;

import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;
import static org.testng.AssertJUnit.assertEquals;

public class CheckoutFlowTest {
    int cartCount = 0;
    String cartItem = null;
    double price = 19.99;
    @Test(groups = "preflight", description = "Check stock availability")
    public void checkStock() {
        System.out.println("Check stock");
        assertFalse(Boolean.getBoolean("demo.outOfStock"), "Simulated out of stock");
    }

    @Test(groups = "preflight", description = "Check price independently of stock")
    public void checkPrice() {
        System.out.println("Check price independently of stock");
        assertTrue(price > 0, "Price must be positive");
    }

    @Test(dependsOnGroups = "preflight")
    public void addToCart() {
        cartItem = "SampleProduct";
        cartCount = 1;
        assertEquals(cartCount, 1);
        System.out.println("Added 1 item; cart count = " + cartCount);
    }

    @Test(dependsOnMethods = "addToCart")
    public void viewCart() {
        assertEquals(cartItem, "SampleProduct");
        System.out.println("Cart contains: " + cartItem);
    }

    @Test(dependsOnMethods = "viewCart", alwaysRun = true)
    public void printSummary() {
        System.out.println("Cart count: " + cartCount);
    }
}

