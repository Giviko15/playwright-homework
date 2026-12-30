package ge.tbc.testautomation.data.pages.homework4;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.data.pages.BasePage;
import io.qameta.allure.internal.shadowed.jackson.databind.ser.Serializers;

public class MouseInteractionsTestPages extends BasePage {
    public final Locator doubleClick;
    public final Locator getDoubleClickMessage;
    public final Locator rightClickMe;
    public final Locator rightClickMeMessage;

    //Task2

    public final Locator dropHere;
    public final Locator dragable;


    public MouseInteractionsTestPages (Page page){
        super(page);
        this.doubleClick = page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Double Click Me"));
        this.getDoubleClickMessage = page.locator("#doubleClickMessage");
        this.rightClickMe = page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Right Click Me"));
        this.rightClickMeMessage = page.locator("#rightClickMessage");

        //Task2

        this.dropHere = page.locator("#simpleDropContainer #droppable.ui-droppable");
        this.dragable = page.locator("#draggable");
    }
}
