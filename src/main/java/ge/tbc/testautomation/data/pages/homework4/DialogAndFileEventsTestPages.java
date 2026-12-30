package ge.tbc.testautomation.data.pages.homework4;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import ge.tbc.testautomation.data.pages.BasePage;

public class DialogAndFileEventsTestPages extends BasePage {
public final Locator confirm;
public final Locator confirmResult;
public final Locator prompt;
public final Locator promptResult;

//Task2

    public final Locator download;
    public final Locator upload;
    public final Locator uploadPath;

    public DialogAndFileEventsTestPages(Page page) {
        super(page);

this.confirm = page.locator("#confirmButton");
this.confirmResult = page.locator("#confirmResult");
this.prompt = page.locator("#promtButton");
this.promptResult = page.locator("#promptResult");

//Task2

        this.download = page.locator("#downloadButton");
        this.upload= page.locator("#uploadFile");
        this.uploadPath = page.locator("#uploadedFilePath");

    }
}
