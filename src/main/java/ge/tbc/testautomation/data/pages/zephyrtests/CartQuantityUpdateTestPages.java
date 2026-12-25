package ge.tbc.testautomation.data.pages.zephyrtests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.data.pages.BasePage;

public class CartQuantityUpdateTestPages extends BasePage {
    public final Locator addToCart;
    public final Locator buttonAdd;
    public final Locator basket;
    public final Locator checkProduct;
    public final Locator price;
    public final Locator inputQuantity;
    public final Locator update;
    public final Locator totalPrice;


    public CartQuantityUpdateTestPages(Page page){
        super(page);
        this.addToCart = page.locator("div.pg-prod-body")
                .filter(new Locator.FilterOptions().setHasText("iPhone"))
                .getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Add to Cart").setExact(false))
                .first();
        this.buttonAdd = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("ADD TO CART"));
        this.basket = page.locator("body > header > div.pg-main-header > div > div > div > a.pg-cart > i");
        this.checkProduct = page.locator("#output-cart > table")
                .filter(new Locator.FilterOptions().setHasText("iPhone"));
        this.price = page.locator("#output-cart tbody tr td:nth-child(5)");
        this.inputQuantity = page.locator("#output-cart input.form-control");
        this.update = page.locator("#output-cart > table > tbody > tr > td:nth-child(3) > form > div > button > i");
        this.totalPrice = page.locator("#checkout-total > tr:nth-child(4) > td:nth-child(2)");

    }
}
