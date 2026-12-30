package ge.tbc.testautomation.data.pages.homework5;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.data.pages.BasePage;

public class mockFruitListTestPages extends BasePage {
public final Locator mango;
public final Locator kiwi;
public final Locator items;
public final Locator items2;

    public mockFruitListTestPages (Page page){
        super(page);

        this.kiwi=page.locator("#root > div > div > div > ul > li:nth-child(6)");
        this.mango=page.locator("#root > div > div > div > ul > li:nth-child(13)");
        this.items=page.getByRole(AriaRole.LISTITEM);
        this.items2= page.locator("#root > div > div > div > ul > li:nth-child(1)");


    }
}
