package ge.tbc.testautomation.data.steps.homework3;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.data.pages.homework3.ProductSearchTestPages;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ProductSearchTestSteps {
    private final Page page;
    private final ProductSearchTestPages shouldFindProductByNamePage;
    public ProductSearchTestSteps(Page page){
        this.page = page;
        shouldFindProductByNamePage = new ProductSearchTestPages(page);
    }
    @Step("Open Page")
    public ProductSearchTestSteps open() {
        page.navigate(Constants.ECOMMERCE_URL);
        return this;
    }
    @Step ("Search")
    public ProductSearchTestSteps search(String query){
      shouldFindProductByNamePage.searchPage.fill(query);
    return this;
    }
    @Step("Assert searching value")
    public ProductSearchTestSteps Assert(String expectedQuery){
      assertThat(shouldFindProductByNamePage.searchPage).hasValue(expectedQuery);
      return this;
    }
    @Step("Click Search")
    public ProductSearchTestSteps clickButton(){
        shouldFindProductByNamePage.searchButton.click();
        return this;
    }
    @Step("Verify Search Has Result")
    public ProductSearchTestSteps verifyResult(){
        assertThat(shouldFindProductByNamePage.productList).isVisible();
        return this;
    }
    @Step("Verify Search Has No Result")
    public ProductSearchTestSteps verifyNoResult(){
        assertThat(shouldFindProductByNamePage.noResult).isVisible();
        assertThat(shouldFindProductByNamePage.productList).hasCount(0);
        return this;
    }
}



