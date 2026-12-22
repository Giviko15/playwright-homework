package ge.tbc.testautomation.data.pages.homework3;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.data.pages.BasePage;

public class ShoppingCartTestPages extends BasePage {

    public final Locator search;
    public final Locator searchButton;
    public final Locator checkProduct;
    public final Locator addToCart;
    public final Locator successNotification;
    public final Locator shoppingCart;
    public final Locator addedProduct;
    public final Locator quantity;
    public final Locator remove;
    public final Locator afterRemove;


    public  ShoppingCartTestPages(Page page){
        super(page);
        this.search = page.getByPlaceholder("Search For Product");
        this.searchButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search"));
        this.checkProduct = page.locator("#mz-product-grid-image-40 > div > div.carousel-item.active > img");
        this.addToCart = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("ADD TO CART"));
        this.successNotification = page.locator("#alert > div");
        this.shoppingCart = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Shopping Cart"));
        this.addedProduct = page.locator("#output-cart > table > tbody > tr");

        this.quantity = page.locator("#output-cart > table > tbody > tr > td:nth-child(3) > form > div > input.form-control");
        this.remove = page.getByRole(AriaRole.LINK,new Page.GetByRoleOptions().setName("Remove"));
        this.afterRemove = page.locator("#shopping-cart > p");

    }
}
