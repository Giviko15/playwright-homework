package ge.tbc.testautomation.data.steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.data.pages.ProductSearchTestPages;
import ge.tbc.testautomation.data.pages.ShoppingCartTestPages;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ShoppingCartTestSteps {

    private final Page page;
    private final ShoppingCartTestPages shouldAddSelectedProductToCart;

    public ShoppingCartTestSteps(Page page) {
        this.page = page;
        shouldAddSelectedProductToCart = new ShoppingCartTestPages(page);
    }

    @Step("Open Page")
    public ShoppingCartTestSteps open() {
        page.navigate(Constants.ECOMMERCE_URL);
        return this;
    }

    @Step("Search Product")
    public ShoppingCartTestSteps fillSearch(String query) {
        shouldAddSelectedProductToCart.search.fill(query);

        return this;
    }

    @Step("Click Search")
    public ShoppingCartTestSteps clickButton() {
        shouldAddSelectedProductToCart.searchButton.click();
        return this;
    }
    @Step("Open The Product")
    public ShoppingCartTestSteps clickProduct(){
        shouldAddSelectedProductToCart.checkProduct.click();
        return this;
    }
    @Step("Add To Cart")
    public ShoppingCartTestSteps addToCart(){
        shouldAddSelectedProductToCart.addToCart.click();
        return this;
    }
    @Step("Check alert")
    public ShoppingCartTestSteps checkAlert(){
        assertThat(shouldAddSelectedProductToCart.successNotification).isVisible();
        return this;
    }
    @Step("Click Shopping Cart")
    public ShoppingCartTestSteps clickShoppingCart(){
        shouldAddSelectedProductToCart.shoppingCart.click();
        return this;
    }
    @Step("Check Added Product")
    public ShoppingCartTestSteps checkAdded(){
        assertThat(shouldAddSelectedProductToCart.addedProduct
                .filter(new Locator.FilterOptions().setHasText("iPhone")));
        return this;
    }
    @Step("Check Added Product")
    public ShoppingCartTestSteps quantity(String query){
        assertThat(shouldAddSelectedProductToCart.quantity).hasValue(query);
        return this;
    }
    @Step("Check Added Product")
    public ShoppingCartTestSteps remove(){
        shouldAddSelectedProductToCart.remove.click();
        return this;
    }
    @Step("Check Added Product")
    public ShoppingCartTestSteps afterRemove(){
        assertThat(shouldAddSelectedProductToCart.afterRemove).hasText("Your shopping cart is empty!");
        return this;
    }
}
