package ge.tbc.testautomation.oldtests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import ge.tbc.testautomation.data.Constants;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public  class NavigationTest {
    private Playwright playwright;
    private Browser browser;
    @BeforeClass
    public void beforeClass(){
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(200)
                        .setArgs(List.of("--window-size=1280,800"))
        );
    }
    @Test
    public void navigationTest(){
        Page page = browser.newPage();
        try {
            page.navigate(Constants.NAVIGATIONTEST);
            page.navigate(Constants.NAVIGATIONTESTLOGIN);
            Assert.assertEquals(page.url(), Constants.NAVIGATIONTESTLOGIN);
            page.goBack();
            Assert.assertEquals(page.url(), Constants.NAVIGATIONTEST);
            page.goForward();
            Assert.assertEquals(page.url(), Constants.NAVIGATIONTESTLOGIN);
        }finally {
            browser.close();
        }
    }
    @AfterClass
    public void afterClass(){
        if(browser != null){
            browser.close();
        }
        if (playwright != null){
            playwright.close();
        }
    }
}
