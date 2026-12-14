package ge.tbc.testautomation;

import ge.tbc.testautomation.data.Constants;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Tests extends CommandTest {
    @Test
    public void pageTitleTest() {
           try {
            page.navigate(Constants.TESTING_URL);
               String title = page.title();
               Assert.assertTrue(title.contains(Constants.CONTAINS));
           } finally {
               page.close();
        }
    }
    @Test
    public void searchTest() {
        try {
            page.navigate(Constants.TESTING_URL);
            page.locator("[placeholder='Search']").fill("Pliers");
            page.locator("button:has-text('Search')").click();
            int products = page.locator(".card-title").count();
            Assert.assertTrue(products > 0);
        }finally {
            browser.close();
        }

    }
}
