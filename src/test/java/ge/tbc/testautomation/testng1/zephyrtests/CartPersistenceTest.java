package ge.tbc.testautomation.testng1.zephyrtests;

import ge.tbc.testautomation.BaseTest2;
import ge.tbc.testautomation.data.steps.zephyrtests.CartPersistenceTestSteps;
import io.qameta.allure.*;
import jdk.jfr.Description;
import org.testng.annotations.Test;

//ZephyrScenario(KAN-T22)
@Epic("E-Commerce")
@Feature("კალათის მართვა")
@Story("ZephyrScenario(KAN-T22)")
@Severity(SeverityLevel.CRITICAL)
@Description("დამატებული პროდუქტის შენარჩუნება გვერდის გადატვირთვის შემდეგ")
public class CartPersistenceTest extends BaseTest2 {
    @Test
    public void openPage(){

        new CartPersistenceTestSteps(page)
                .open();
    }
    @Test(dependsOnMethods = "openPage")
    public void searchProduct(){
        new CartPersistenceTestSteps(page)
                .searchProduct();
    }
    @Test(dependsOnMethods = "searchProduct")
    public void addProduct(){
        new CartPersistenceTestSteps(page)
                .addProduct();
    }
    @Test(dependsOnMethods = "addProduct")
    public void openBasket(){
        new CartPersistenceTestSteps(page)
                .basket();
    }
    @Test(dependsOnMethods = "openBasket")
    public void reloadPage(){
        new CartPersistenceTestSteps(page)
                .reload();
    }
    @Test(dependsOnMethods = "reloadPage")
    public void checkProducts(){
        new CartPersistenceTestSteps(page)
                .check();
    }

}
