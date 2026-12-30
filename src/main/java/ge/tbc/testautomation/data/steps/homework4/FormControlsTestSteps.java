package ge.tbc.testautomation.data.steps.homework4;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.data.pages.homework4.FormControlsTestPages;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FormControlsTestSteps {
    private final Page page;
    private final FormControlsTestPages formpages;

    public FormControlsTestSteps(Page page){
        this.page=page;
        formpages = new FormControlsTestPages(page);
    }
 @Step("Open page")
    public FormControlsTestSteps open(){
        page.navigate(Constants.FORM_URL);
        return this;
 }
 @Step("Fill Form And Check LastName Is Focused")
    public FormControlsTestSteps fName(String name){
        formpages.firstName.fill(name);
        formpages.firstName.press("Tab");
        assertThat(formpages.lastName).isFocused();

        return this;
 }
 @Step("Fill Last Name")
    public FormControlsTestSteps lName(String lastname){
        formpages.lastName.fill(lastname);
        return this;
 }
 @Step("Use ControlOrMeta +a And Replace Last Name")
    public FormControlsTestSteps lName2(String lastname2){
     formpages.lastName.press("ControlOrMeta+a");
     formpages.lastName.type(lastname2);
     return this;
 }
 @Step("Fill eMail")
    public FormControlsTestSteps eMail(String email){
        formpages.eMail.fill(email);
        return this;
 }
 @Step("Check Gender And Hobbies")
    public FormControlsTestSteps check(){
        formpages.gender.check();
        formpages.hobbies.check();
        return this;
 }
 @Step("Check Fill Form Values")
    public FormControlsTestSteps asserts(String expectedEmail,String expectedLastName){
        assertThat(formpages.lastName).hasValue(expectedLastName);
        assertThat(formpages.eMail).hasValue(expectedEmail);
        assertThat(formpages.gender).isChecked();
        assertThat(formpages.hobbies).isChecked();
        return this;
 }
 // Task2
    @Step("Open Page")
    public FormControlsTestSteps open1(){
page.navigate(Constants.FORM2_URL);
        return this;
    }
    @Step("Choose Green In OldStyleSelectMenu")
    public FormControlsTestSteps chooseGreen(String color){
        formpages.oldStyleSelectMenu.selectOption(new SelectOption().setLabel(color));
        return this;
    }
    @Step("Open Site, Write And Choose Suggestion")
    public FormControlsTestSteps writeAndChoose(String colors){
page.navigate(Constants.FORM3_URL);
        formpages.autoComplete.fill(colors);
        formpages.autoComplete.press("Enter");

return this;
    }
    @Step("Enter Another Word and Choose Suggestion")
    public FormControlsTestSteps chooseAnother(String color3){

        formpages.autoComplete.fill(color3);
        formpages.autoComplete.press("Enter");
        return this;
    }
    @Step("Check Choosen Suggestions")
    public FormControlsTestSteps checkColors(String cl1, String cl2){
        assertThat(formpages.suggestions.filter(new Locator.FilterOptions().setHasText(cl1))).isVisible();
        assertThat(formpages.suggestions.filter(new Locator.FilterOptions().setHasText(cl2))).isVisible();
        return this;
    }
    @Step("Delete One Color And Check")
    public FormControlsTestSteps checkAfterDelete(){
        formpages.removeBlue.click();
        assertThat(formpages.suggestions).hasCount(1);
        assertThat(formpages.suggestions.filter(new Locator.FilterOptions().setHasText("Green"))).isVisible();
        return this;
    }

}
