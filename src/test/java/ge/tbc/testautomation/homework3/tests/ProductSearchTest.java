package ge.tbc.testautomation.homework3.tests;

import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.steps.homework3.ProductSearchTestSteps;
import io.qameta.allure.*;
import org.testng.annotations.Test;

public class ProductSearchTest extends BaseTest {
    @Epic("E-commerce Store")
    @Feature("Product Details")
    @Description("Verify that searching for an existing product displays results.")
    @Severity(SeverityLevel.NORMAL)
@Test
    public void ProductSearchTest1(){
        new ProductSearchTestSteps(page)
                .open()
                .search("iPhone")
                .Assert("iPhone")
                .clickButton()
                .verifyResult();

    }
    @Epic("E-commerce Store")
    @Feature("Product Details")
    @Description("Verify that searching for a non-existing product displays no results.")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void ProductSearchTest2(){
        new ProductSearchTestSteps(page)
                .open()
                .search("TBC-NoSuchProduct-84721")
                .clickButton()
                .verifyNoResult();



    }

}
