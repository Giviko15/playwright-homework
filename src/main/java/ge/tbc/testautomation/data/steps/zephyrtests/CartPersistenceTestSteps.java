package ge.tbc.testautomation.data.steps.zephyrtests;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.data.pages.zephyrtests.CartPersistenceTestPages;
import io.qameta.allure.Step;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CartPersistenceTestSteps {
    private final Page page;
    private final CartPersistenceTestPages cartpersistence;

    public CartPersistenceTestSteps(Page page){
        this.page=page;
        cartpersistence = new CartPersistenceTestPages(page);
    }
    @Step("საიტის გახსნა")
    public CartPersistenceTestSteps open(){
        page.navigate(Constants.LAMBDATEST);
        return this;
    }

    @Step("პროდუქტის დამატება")
    public CartPersistenceTestSteps searchProduct(){
        cartpersistence.addToCart.click();
        org.testng.Assert.assertTrue(
                page.title().toLowerCase().contains("iphone"));
        return this;
    }
    @Step("პროდუქტის დამატება")
    public CartPersistenceTestSteps addProduct(){
        cartpersistence.buttonAdd.click();
        return this;
    }
    @Step("კალათაში გადასვლა")
    public CartPersistenceTestSteps basket(){
        cartpersistence.basket.click();
        assertThat(cartpersistence.checkProduct).isVisible();
        return this;
    }
    @Step("გვერდის გადატვირთვა")
    public CartPersistenceTestSteps reload(){
        page.reload();
        return this;
    }
    @Step("პროდუქციის შემოწმება")
    public CartPersistenceTestSteps check(){
        assertThat(cartpersistence.checkProduct).isVisible();
        assertThat(cartpersistence.inputQuantity).hasValue("1");
        return this;
    }




}
