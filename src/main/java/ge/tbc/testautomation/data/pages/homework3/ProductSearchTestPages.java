package ge.tbc.testautomation.data.pages.homework3;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.data.pages.BasePage;

public class ProductSearchTestPages extends BasePage {
    public final Locator searchPage;
    public final Locator searchButton;
    public final Locator productList;
    public final Locator noResult;


    public ProductSearchTestPages(Page page) {
        super(page);
        this.searchPage = page.getByPlaceholder("Search For Product");
        this.searchButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search"));
        this.productList = page.locator("#product-list")
                .filter(new Locator.FilterOptions().setHasText("iPhone"));
        this.noResult = page.getByText("There is no product that matches the search criteria.");

    }
}
