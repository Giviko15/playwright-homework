package ge.tbc.testautomation.testng1.zephyrtests;

import ge.tbc.testautomation.BaseTest2;
import ge.tbc.testautomation.data.steps.zephyrtests.RemoveLastCartItemTestSteps;
import io.qameta.allure.*;
import jdk.jfr.Description;
import org.testng.annotations.Test;

//ZephyrScenario(KAN-T24)
@Epic("E-Commerce")
@Feature("კალათის მართვა")
@Story("ZephyrScenario(KAN-T24)")
@Severity(SeverityLevel.CRITICAL)
@Description("კალათაში პროდუქტის წაშლა და ცარიელი კალათის შეტყობინების გადამოწმება")
public class RemoveLastCartItemTest extends BaseTest2 {
    @Test
    public void openPage(){
    new RemoveLastCartItemTestSteps(page)
            .openPage();
}
    @Test(dependsOnMethods = "openPage")
    public void searchProduct(){
    new RemoveLastCartItemTestSteps(page)
            .searchProduct();
    }
    @Test(dependsOnMethods = "searchProduct")
    public void addProduct() {

        new RemoveLastCartItemTestSteps(page)
                .addProduct();
    }
    @Test(dependsOnMethods = "addProduct")
    public void basket() {

        new RemoveLastCartItemTestSteps(page)
                .basket();
    }
    @Test(dependsOnMethods = "basket")
    public void remove(){
    new RemoveLastCartItemTestSteps(page)
            .remove();
    }
    @Test(dependsOnMethods = "remove")
    public void checkBasket(){
    new RemoveLastCartItemTestSteps(page)
            .checkBasket();
    }
}
