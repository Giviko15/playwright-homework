package ge.tbc.testautomation.homework4;

import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.steps.homework4.FormControlsTestSteps;
import io.qameta.allure.*;
import org.testng.annotations.Test;

public class FormControlsTest extends BaseTest {
        @Epic("DemoQA")
        @Feature("Form Controls")
        @Severity(SeverityLevel.NORMAL)
        @Description("Fills first/last names and email, performs checks and verifies" +
                " submitted/expected values.")
    @Test
    public void FormControlsTest(){
        new FormControlsTestSteps(page)
                .open()
                .fName("Mia")
                .lName("Tylor")
                .lName2("Taylor")
                .eMail("mia.taylor@example.com")
                .check()
                .asserts("mia.taylor@example.com","Taylor");

    }
    //Task2

        @Epic("DemoQA")
        @Feature("Form Controls")
        @Severity(SeverityLevel.NORMAL)
        @Description("Selects 'Green' in Old Style Select Menu, adds 'Blue' and 'Green' colors" +
                " in Auto Complete, removes 'Blue', and verifies only 'Green' remains.")
    @Test
    public void FormControlsTest2(){
        new FormControlsTestSteps(page)
                .open1()
                .chooseGreen("Green")
                .writeAndChoose("Blu")
                .chooseAnother("Gre")
                .checkColors("Blue","Green")
                .checkAfterDelete();

    }
}
