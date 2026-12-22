package ge.tbc.testautomation.data.pages.homework4;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.data.pages.BasePage;

public class BrowserContextsTestPages extends BasePage {
    public final Locator frame1;
    public final Locator frame2;

    //Task2

    public final Locator newTab;

    public BrowserContextsTestPages(Page page) {
        super(page);
        this.frame1 = page.frameLocator("#frame1").locator("#sampleHeading");
        this.frame2 = page.frameLocator("#frame2").locator("#sampleHeading");

        //Task2

        this.newTab = page.locator("#tabButton");

    }

}
