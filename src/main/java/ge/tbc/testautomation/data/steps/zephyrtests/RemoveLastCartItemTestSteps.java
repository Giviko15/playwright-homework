package ge.tbc.testautomation.data.steps.zephyrtests;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.data.pages.zephyrtests.RemoveLastCartItemTestPages;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class RemoveLastCartItemTestSteps {
    private final Page page;
    private final RemoveLastCartItemTestPages removeLast;

    public RemoveLastCartItemTestSteps(Page page){
        this.page=page;
        removeLast = new RemoveLastCartItemTestPages(page);
    }
    @Step("საიტის გახსნა")
    public RemoveLastCartItemTestSteps openPage(){
        page.navigate(Constants.LAMBDATEST);
        return this;
    }
    @Step("პროდუქტის დამატება")
    public RemoveLastCartItemTestSteps searchProduct(){
        removeLast.addToCart.click();
        org.testng.Assert.assertTrue(
                page.title().toLowerCase().contains("iphone"));
        return this;
    }
    @Step("პროდუქტის დამატება")
    public RemoveLastCartItemTestSteps addProduct(){
        removeLast.buttonAdd.click();
        return this;
    }
    @Step("კალათაში გადასვლა")
    public RemoveLastCartItemTestSteps basket(){
        removeLast.basket.click();
        assertThat(removeLast.checkProduct).isVisible();
        return this;
    }
    @Step("პროდუქტის წაშლა")
    public RemoveLastCartItemTestSteps remove(){
        removeLast.remove.click();
        return this;
    }
    @Step("კალათის გადამოწმება ")
    public RemoveLastCartItemTestSteps checkBasket(){
        assertThat(removeLast.text).isVisible();
        return this;
    }
}
