package ge.tbc.testautomation.oldtests;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import ge.tbc.testautomation.data.Constants;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrowserContextTest extends CommandTest {
    BrowserContext context1 = null;
    BrowserContext context2 = null;
    @Test
    public void multipleContextsTest() {
        try {
            context1= browser.newContext();
            context2= browser.newContext();

            Page page1 = context1.newPage();
            Page page2 = context2.newPage();

            page1.navigate(Constants.EXAMPLE_URL);
            page2.navigate(Constants.EXAMPLE_URL);

            Assert.assertEquals(page1.title(), Constants.EXAMPLE_TITLE);
            Assert.assertEquals(page2.title(), Constants.EXAMPLE_TITLE);

            Assert.assertNotEquals(page1.context(), page2.context());
        }finally {
            browser.close();
        }

    }
}
