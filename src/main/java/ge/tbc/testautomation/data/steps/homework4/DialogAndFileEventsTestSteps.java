package ge.tbc.testautomation.data.steps.homework4;

import com.microsoft.playwright.Dialog;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.data.pages.homework4.DialogAndFileEventsTestPages;
import io.qameta.allure.Step;

import java.nio.file.Path;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static ge.tbc.testautomation.data.steps.homework4.PracticeSite.SAMPLE_FILE;

public class DialogAndFileEventsTestSteps {

    private final Page page;
    private final DialogAndFileEventsTestPages files;
    public DialogAndFileEventsTestSteps(Page page){
        this.page=page;
        files = new DialogAndFileEventsTestPages(page);
    }
    @Step("Open Page And Get Dialog Dismiss")
    public DialogAndFileEventsTestSteps dialogDismiss(){
        page.navigate(Constants.ALERTS_URL);
        page.onceDialog(Dialog::dismiss);
        files.confirm.click();
        assertThat(files.confirmResult).hasText("You selected Cancel");
        return this;
}
@Step("Get Dialog Accept")
public DialogAndFileEventsTestSteps dialogOk(){
        page.onceDialog(Dialog::accept);
        files.confirm.click();
        assertThat(files.confirmResult).hasText("You selected Ok");
        return this;
    }
    @Step("Trigger The Prompt, Accept It With Mia And Verify")
    public DialogAndFileEventsTestSteps acceptWithMia(){
        page.onceDialog(Dialog->Dialog.accept("Mia"));
        files.prompt.click();
        assertThat(files.promptResult).hasText("You entered Mia");
        return this;
    }

    //Task2

    @Step("Open Page And Download File")
    public DialogAndFileEventsTestSteps download(){
        page.navigate(Constants.DOWNLOADS_URL);
        Download download = page.waitForDownload(()->files.download.click());
        Path target = Path.of("target/downloads", download.suggestedFilename());

        download.saveAs(target);



        return this;
    }
    @Step("Upload File")
    public DialogAndFileEventsTestSteps upload(){
        files.upload.setInputFiles(SAMPLE_FILE);
        assertThat(files.uploadPath).containsText(SAMPLE_FILE.getFileName().toString());



        return this;
    }
}
