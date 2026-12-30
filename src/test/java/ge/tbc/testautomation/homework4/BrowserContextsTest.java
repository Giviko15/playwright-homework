package ge.tbc.testautomation.homework4;

import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.steps.homework4.BrowserContextsTestSteps;
import io.qameta.allure.*;
import org.testng.annotations.Test;

public class BrowserContextsTest extends BaseTest {
    @Epic("DemoQA")
    @Feature("Browser Contexts")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verifies #sampleHeading inside #frame1 and #frame2 using frameLocator()")
    @Test
    public void BrowserContextsTest(){

        new BrowserContextsTestSteps(page)
                .verify();
    }

    //Task2


    @Epic("DemoQA")
    @Feature("Browser Contexts")
    @Severity(SeverityLevel.NORMAL)
    @Description("Clicks New Tab, asserts the new page URL ends with /sample " +
            "and shows the sample heading, closes it, and verifies the original button.")
        @Test
        public void BrowserContextsTest2(){

            new BrowserContextsTestSteps(page)
                    .newTab();
        }
}
