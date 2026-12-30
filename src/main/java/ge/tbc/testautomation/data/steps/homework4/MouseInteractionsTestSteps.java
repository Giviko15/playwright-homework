package ge.tbc.testautomation.data.steps.homework4;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.MouseButton;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.data.pages.homework4.MouseInteractionsTestPages;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MouseInteractionsTestSteps {
    private final Page page;
    private final MouseInteractionsTestPages mousepages;

    public MouseInteractionsTestSteps(Page page){
        this.page=page;
        mousepages = new MouseInteractionsTestPages(page);
    }

    @Step("Open Page")
    public MouseInteractionsTestSteps open(){
        page.navigate(Constants.BUTTONS_URL);
        return this;
    }
    @Step("Use DoubleClick And Check Notification")
    public MouseInteractionsTestSteps doubleClick(){
        mousepages.doubleClick.dblclick();
        assertThat(mousepages.getDoubleClickMessage).hasText("You have done a double click");
        return this;
    }
    @Step("Use RightClick And Check Notification")
    public MouseInteractionsTestSteps rightClick(){
        mousepages.rightClickMe.click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
        assertThat(mousepages.rightClickMeMessage).hasText("You have done a right click");
        return this;
    }

    //Task2

    @Step("Open Page And Check Droppable Box Text Before Drop")
    public MouseInteractionsTestSteps openAndCheck(){
        page.navigate(Constants.DROPPABLE_URL);
        assertThat(mousepages.dropHere).hasText("Drop Here");
        return this;
    }
    @Step("Drag and Drop With Notification")
    public MouseInteractionsTestSteps dragAndDrop(){
        mousepages.dragable.dragTo(mousepages.dropHere);
        assertThat(mousepages.dropHere).hasText("Dropped!");
        return this;
    }




}
