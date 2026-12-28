package ge.tbc.testautomation.data.steps.TestNG;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.SelectOption;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.data.pages.TestNG.CategorySortingScenarioTestPages;
import io.qameta.allure.Step;
import org.assertj.core.api.Assertions;
import org.testng.Assert;

import java.util.List;

public class CategorySortingScenarioTestSteps {
    private final Page page;
    private final CategorySortingScenarioTestPages categorysorting;
    private int getScreenWidth() {
        return page.viewportSize().width;
    }
    public CategorySortingScenarioTestSteps(Page page){
        this.page=page;
        categorysorting = new CategorySortingScenarioTestPages(page);
    }
    @Step("მთავარი გვერდიდან Software კატეგორიაში გადასვლა")
    public CategorySortingScenarioTestSteps openSoftware(){

        page.navigate(Constants.LAMBDATEST);
        if (getScreenWidth()<768){
            categorysorting.mobileSoftware.click();
        }
        else if (getScreenWidth()<1024){
            categorysorting.mobileSoftware.click();
        }
        else {
            categorysorting.shopByCategory.click();
            categorysorting.software.click();
        }
        PlaywrightAssertions.assertThat(page).hasTitle("Software");
        if (categorysorting.productList.count()<2 && categorysorting.productList.textContent().isEmpty()){
            throw new AssertionError("The product quantity is less than 2");
        }
        Assert.assertTrue(categorysorting.productNames.first().isVisible());
        Assert.assertTrue(categorysorting.productPrices.first().isVisible());
        return this;
    }
    @Step("Software კატეგორიაში ფასების ზრდადობით დალაგება")
    public CategorySortingScenarioTestSteps lowToHigh(){
        categorysorting.filter.click();
        page.waitForNavigation(() ->
                categorysorting.filter.selectOption(
                        new SelectOption().setLabel("Price (Low > High)")
                )
        );
        List<Double> prices = categorysorting.newPrices.allInnerTexts()
                .stream()
                .map(p -> Double.parseDouble(p.replaceAll("[^0-9.]", "")))
                .toList();
        Assertions.assertThat(prices).isSorted();
        return this;
    }

}
