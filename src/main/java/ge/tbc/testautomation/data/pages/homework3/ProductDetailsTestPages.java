package ge.tbc.testautomation.data.pages.homework3;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.data.pages.BasePage;

public class ProductDetailsTestPages extends BasePage {
public final Locator search;
public final Locator searchButton;
public final Locator header;
public final Locator price;
public final Locator checkProduct;
public final Locator addToCart;

    public ProductDetailsTestPages(Page page){
        super(page);
this.search = page.getByPlaceholder("Search For Product");
this.searchButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search"));
this.header = page.locator("#product-list");
this.price = page.locator("#product-list > div:nth-child(1) > form > div > div.caption > div > span");
this.checkProduct = page.locator("#mz-product-grid-image-40 > div > div.carousel-item.active > img");
this.addToCart = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("ADD TO CART"));

    }
}
