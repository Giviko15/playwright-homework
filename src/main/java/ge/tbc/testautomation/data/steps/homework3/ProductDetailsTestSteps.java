package ge.tbc.testautomation.data.steps.homework3;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.data.pages.homework3.ProductDetailsTestPages;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class ProductDetailsTestSteps {
    private final Page page;
    private final ProductDetailsTestPages shouldOpenSelectedProductDetails;
    public ProductDetailsTestSteps(Page page){
        this.page=page;
        shouldOpenSelectedProductDetails = new ProductDetailsTestPages(page);
    }
    @Step("Open Page")
    public ProductDetailsTestSteps open(){
        page.navigate(Constants.ECOMMERCE_URL);
        return this;
    }
    @Step("Search Product")
    public ProductDetailsTestSteps fillSearch(String query){
        shouldOpenSelectedProductDetails.search.fill(query);

        return this;
    }
    @Step("Click Search")
    public ProductDetailsTestSteps clickButton(){
shouldOpenSelectedProductDetails.searchButton.click();
        return this;
    }
    @Step("Compare Heading")
    public ProductDetailsTestSteps compareHeading(String query){
        assertThat(shouldOpenSelectedProductDetails.header
                .filter(new Locator.FilterOptions().setHasText(query)));
        return this;
    }
    @Step("Check Price")
    public ProductDetailsTestSteps checkPrice(){
        assertThat(shouldOpenSelectedProductDetails.price).isVisible();
        return this;
    }
    @Step("Click Product")
    public ProductDetailsTestSteps clickProduct(){
        shouldOpenSelectedProductDetails.checkProduct.click();
        return this;
    }
    @Step("Add To Cart")
    public ProductDetailsTestSteps addToCart(){
        shouldOpenSelectedProductDetails.addToCart.isVisible();
        shouldOpenSelectedProductDetails.addToCart.isEnabled();
        return this;

    }
    @Step("Press Add To Cart")
    public ProductDetailsTestSteps productAddToCart(){
        shouldOpenSelectedProductDetails.addToCart.click();
        return this;
    }


}
