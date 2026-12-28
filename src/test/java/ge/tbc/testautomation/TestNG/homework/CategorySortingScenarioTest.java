package ge.tbc.testautomation.TestNG.homework;

import ge.tbc.testautomation.data.steps.TestNG.CategorySortingScenarioTestSteps;
import org.testng.annotations.Test;

public class CategorySortingScenarioTest extends BaseTest3 {
    @Test(description = "KAN-T25, Step 1 - Browse Software Category")
    public void CategorySortingScenarioTest(){
        new CategorySortingScenarioTestSteps(page)
                .openSoftware();


    }
    @Test(description = "KAN-T25, Step 2 - Sort Products by Price: Low to High",
            dependsOnMethods = "CategorySortingScenarioTest")
    public void CategorySortingScenarioTest2(){
        new CategorySortingScenarioTestSteps(page)
                .lowToHigh();
    }
}
