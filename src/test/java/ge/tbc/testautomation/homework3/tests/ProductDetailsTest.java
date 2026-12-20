package ge.tbc.testautomation.homework3.tests;

import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.steps.homework3.ProductDetailsTestSteps;
import io.qameta.allure.*;
import org.testng.annotations.Test;

public class ProductDetailsTest extends BaseTest {
    @Epic("E-commerce Store")
    @Feature("Product Details")
    @Description("Verify that user can search for an iPhone, open product details and add the product to cart.")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void ProductDetailsTest(){
        new ProductDetailsTestSteps(page)
                .open()
                .fillSearch("iPhone")
                .clickButton()
                .compareHeading("iPhone")
                .checkPrice()
                .clickProduct()
                .addToCart();




    }

}
