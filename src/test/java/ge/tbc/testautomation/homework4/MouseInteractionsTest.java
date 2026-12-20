package ge.tbc.testautomation.homework4;

import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.steps.homework4.MouseInteractionsTestSteps;
import io.qameta.allure.*;
import org.testng.annotations.Test;

public class MouseInteractionsTest extends BaseTest {
         @Epic("DemoQA")
         @Feature("Mouse Interactions")
         @Severity(SeverityLevel.NORMAL)
         @Description("Opens the Buttons page and verifies double-click and right-click interactions.")
    @Test
    public void MouseInteractionsTest(){
        new MouseInteractionsTestSteps(page)
                .open()
                .doubleClick()
                .rightClick();
    }

    //Task 2

        @Epic("DemoQA")
        @Feature("Mouse Interactions")
        @Severity(SeverityLevel.NORMAL)
        @Description("Opens the Droppable page, checks the initial state, and drags the element into the drop target.")
    @Test
    public void MouseInteractionsTest2(){
        new MouseInteractionsTestSteps(page)
                .openAndCheck()
                .dragAndDrop();
    }
}
