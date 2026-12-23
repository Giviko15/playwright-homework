package ge.tbc.testautomation.data.steps.homework4;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.data.pages.homework4.BrowserContextsTestPages;

import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BrowserContextsTestSteps {
    private final Page page;
    private final BrowserContextsTestPages browsercontexts;
    public BrowserContextsTestSteps(Page page){
        this.page=page;
        browsercontexts = new BrowserContextsTestPages(page);
    }
    @Step("Open And Verify Headings")
    public BrowserContextsTestSteps verify(){
page.navigate(Constants.FRAMES_URL);
        assertThat(browsercontexts.frame1).hasText("This is a sample page");
        assertThat(browsercontexts.frame2).hasText("This is a sample page");
        return this;
    }

    //Task2

    @Step("Open Page, Click New Tab And Check Pages")
    public BrowserContextsTestSteps newTab(){
        page.navigate(Constants.BROWSERWINDOWS_URL);
        Page tab = page.context().waitForPage(() -> browsercontexts.newTab.click());
        assertThat(tab).hasURL(Constants.DEMOQABASE_URL + "sample");
        tab.close();
        assertThat(page.locator("#tabButton")).isVisible();
        return this;
    }
}
