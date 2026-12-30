package ge.tbc.testautomation.homework4;

import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.steps.homework4.DialogAndFileEventsTestSteps;
import io.qameta.allure.*;
import org.testng.annotations.Test;

public class DialogAndFileEventsTest extends BaseTest {
    @Epic("DemoQA")
    @Feature("Dialogs and File Events")
    @Severity(SeverityLevel.NORMAL)
    @Description("Dismisses and accepts a confirm dialog," +
            " then fills and accepts a prompt dialog with 'Mia' and verifies the results.")
    @Test
    public void DialogAndFileEventsTest(){

        new DialogAndFileEventsTestSteps(page)
                .dialogDismiss()
                .dialogOk()
                .acceptWithMia();


    }
//Task2
    @Epic("DemoQA")
    @Feature("Dialogs and File Events")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Captures the download of sampleFile.jpeg, verifies it exists" +
            " and is non-empty in target/downloads, re-uploads it," +
            " and verifies the displayed path contains sampleFile.jpeg.")
    @Test
    public void DialogAndFileEventsTest2(){
        new DialogAndFileEventsTestSteps(page)
                .download()
                .upload();
    }
}
