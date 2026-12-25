package ge.tbc.testautomation.testng1.zephyrtests;

import ge.tbc.testautomation.BaseTest2;
import ge.tbc.testautomation.data.steps.zephyrtests.CartQuantityUpdateTestSteps;
import io.qameta.allure.*;
import jdk.jfr.Description;
import org.testng.annotations.Test;


//ZephyrScenario(KAN-T23)
@Epic("E-Commerce")
@Feature("კალათის მართვა")
@Story("ZephyrScenario(KAN-T23)")
@Severity(SeverityLevel.CRITICAL)
@Description("კალათაში პროდუქტის რაოდენობის გაზრდა 2-მდე და საბოლოო ჯამის გადამოწმება")
public class CartQuantityUpdateTest extends BaseTest2 {
    @Test
    public void openPage() {

        new CartQuantityUpdateTestSteps(page)
                .openP();
    }

    @Test(dependsOnMethods = "openPage")
    public void searchProduct() {

        new CartQuantityUpdateTestSteps(page)
                .searchProduct();
    }
    @Test(dependsOnMethods = "searchProduct")
    public void addProduct() {

        new CartQuantityUpdateTestSteps(page)
                .addProduct();
    }
    @Test(dependsOnMethods = "addProduct")
    public void basket() {

        new CartQuantityUpdateTestSteps(page)
                .basket();
    }
    @Test(dependsOnMethods = "basket")
    public void raiseQuantity() {

        new CartQuantityUpdateTestSteps(page)
                .raiseQuantity();
    }

}
