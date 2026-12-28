package ge.tbc.testautomation.data.pages.TestNG;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.data.pages.BasePage;

public class CategorySortingScenarioTestPages extends BasePage {
public final Locator shopByCategory;
public final Locator software;
public final Locator productList;
public final Locator productNames;
public final Locator productPrices;
public final Locator filter;
public final Locator newPrices;
public final Locator mobileSoftware;

    public CategorySortingScenarioTestPages(Page page) {
        super(page);
        this.shopByCategory=page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Shop by Category"));
        this.software=page.getByRole(AriaRole.NAVIGATION).getByRole(AriaRole.LINK, new Locator.GetByRoleOptions()
                .setName("Software"));
        this.productList=page.locator("#product-list");
        this.productNames = page.locator(".caption h4.title");
        this.productPrices = page.locator(".caption .price");
        this.filter = page.locator("#input-sort");
        this.newPrices = page.locator("#product-list .price-new");
        this.mobileSoftware = page.locator(".pg-cat-grid")
                .getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Software"));
    }
}
