package ge.tbc.testautomation.data.pages.homework4;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.data.pages.BasePage;

public class FormControlsTestPages extends BasePage {
public final Locator firstName;
public final Locator lastName;
public final Locator eMail;
public final Locator gender;
public final Locator hobbies;
public final Locator oldStyleSelectMenu;
//Task2
public final Locator autoComplete;
public final Locator suggestions;
public final Locator removeBlue;


    public FormControlsTestPages(Page page){
        super(page);
this.firstName = page.getByPlaceholder("First Name");
this.lastName = page.getByPlaceholder("Last Name");
this.eMail = page.getByPlaceholder("name@example.com");
this.gender = page.getByLabel("Female");
this.hobbies = page.getByLabel("Reading");

//Task2
this.oldStyleSelectMenu = page.locator("#oldSelectMenu");
this.autoComplete = page.locator("#autoCompleteMultipleInput");
this.suggestions = page.locator("#autoCompleteMultipleContainer > div");
this.removeBlue = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Remove Blue"));
    }
}
