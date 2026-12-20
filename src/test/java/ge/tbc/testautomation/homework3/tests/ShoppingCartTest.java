package ge.tbc.testautomation.homework3.tests;

import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.steps.homework3.ShoppingCartTestSteps;
import io.qameta.allure.*;
import org.testng.annotations.Test;

public class ShoppingCartTest extends BaseTest {
    @Epic("E-commerce Store")
    @Feature("Shopping Cart")
    @Description("Verify that user can successfully add an iPhone to the shopping cart, that a confirmation message is displayed, and that the product quantity is correct.")
    @Test
    public void ShoppingCartTest1 (){
        new ShoppingCartTestSteps(page)
                .open()
                .fillSearch("iPhone")
                .clickButton()
                .clickProduct()
                .addToCart()
                .checkAlert()
                .clickShoppingCart()
                .checkAdded()
                .quantity("1");





    }
    @Epic("E-commerce Store")
    @Feature("Shopping Cart")
    @Description("Verify that user can remove a product from the shopping cart and the message 'Your shopping cart is empty!' is displayed.")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void ShoppingCartTest2 () {
        new ShoppingCartTestSteps(page)
                .open()
                .fillSearch("iPhone")
                .clickButton()
                .clickProduct()
                .addToCart()
                .clickShoppingCart()
                .checkAdded()
                .remove()
                .afterRemove();

    }
}
