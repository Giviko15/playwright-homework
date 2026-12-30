package ge.tbc.testautomation.data.steps.zephyrtests;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.data.pages.zephyrtests.CartQuantityUpdateTestPages;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CartQuantityUpdateTestSteps {

    private final Page page;
    CartQuantityUpdateTestPages cartquantity;

    public CartQuantityUpdateTestSteps(Page page) {
        this.page = page;
        cartquantity = new CartQuantityUpdateTestPages(page);
    }

    @Step("საიტის გახსნა")
    public CartQuantityUpdateTestSteps openP() {
        page.navigate(Constants.LAMBDATEST);
        return this;
    }

    @Step("პროდუქტის დამატება")
    public CartQuantityUpdateTestSteps searchProduct() {
        cartquantity.addToCart.click();
        org.testng.Assert.assertTrue(
                page.title().toLowerCase().contains("iphone"));
        return this;
    }

    @Step("პროდუქტის დამატება")
    public CartQuantityUpdateTestSteps addProduct() {
        cartquantity.buttonAdd.click();
        return this;
    }

    @Step("კალათაში გადასვლა")
    public CartQuantityUpdateTestSteps basket() {
        cartquantity.basket.click();
        assertThat(cartquantity.checkProduct).isVisible();
        return this;
    }

    @Step("პროდუქტის რაოდენობის გაზრდა და შემოწმება")
    public CartQuantityUpdateTestSteps raiseQuantity() {
        String rawPrice = cartquantity.price.innerText().trim();
        double price1 = Double.parseDouble(rawPrice.replaceAll("[^0-9.]", ""));
        cartquantity.inputQuantity.fill(String.valueOf("2"));
        cartquantity.update.click();
        page.waitForTimeout(2000);// ვერ ასწრებს აფდეითს საიტი
        String totPrice = cartquantity.totalPrice.innerText().trim();
        double totPrice2 = Double.parseDouble(totPrice.replaceAll("[^0-9.]", ""));
        if (price1 * 2 != totPrice2) {
            throw new AssertionError(
                    "Expected: " + price1 * 2 + ", but was: " + totPrice2);
        }

       return this;
    }
}







