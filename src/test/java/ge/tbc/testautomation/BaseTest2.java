package ge.tbc.testautomation;

import com.microsoft.playwright.*;
import io.qameta.allure.Allure;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.io.ByteArrayInputStream;
import java.util.List;

public class BaseTest2 {

        protected Playwright playwright;
        protected Browser browser;
        protected BrowserContext context;
        protected Page page;

        @BeforeClass
        public void setUpClass() {
            playwright = Playwright.create();
            browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
                            .setSlowMo(200)
                            .setArgs(List.of("--window-size=1280,800"))
            );
            context = browser.newContext();
            page = context.newPage();
        }

        @AfterMethod(alwaysRun = true)
        public void attachScreenshotOnFailure(ITestResult result) {
            if (result.getStatus() == ITestResult.FAILURE && page != null && !page.isClosed()) {
                try {
                    byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
                    Allure.addAttachment(
                            "Failure Screenshot - " + result.getName(),
                            "image/png",
                            new ByteArrayInputStream(screenshot),
                            ".png"
                    );
                } catch (PlaywrightException ignored) {
                }
            }
        }

        @AfterClass(alwaysRun = true)
        public void tearDownClass() {
            closeQuietly(page, Page::close);
            closeQuietly(context, BrowserContext::close);
            closeQuietly(browser, Browser::close);
            closeQuietly(playwright, Playwright::close);
        }

        private <T> void closeQuietly(T resource, java.util.function.Consumer<T> closer) {
            if (resource != null) {
                try {
                    closer.accept(resource);
                } catch (Exception ignored) {
                }
            }
        }
    }

