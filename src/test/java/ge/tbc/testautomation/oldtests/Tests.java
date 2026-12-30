package ge.tbc.testautomation.oldtests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.data.Constants;
import org.assertj.core.api.Assertions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Tests extends CommandTest {
    @Test
    public void pageTitleTest() {
        try {
            page.navigate(Constants.TESTING_URL);
            String title = page.title();
            Assert.assertTrue(title.contains(Constants.CONTAINS));
        } finally {
            page.close();
        }
    }

    @Test
    public void searchTest() {
        try {
            page.navigate(Constants.TESTING_URL);
            page.locator("[placeholder='Search']").fill("Pliers");
            page.locator("button:has-text('Search')").click();
            int products = page.locator(".card-title").count();
            Assert.assertTrue(products > 0);
        } finally {
            browser.close();
        }

    }

    @Test
    public void recommendedLocatorsTest() {
        try {
            page.navigate(Constants.DEMOQA);
            page.getByPlaceholder("First Name").fill("Givi");
            page.getByPlaceholder("Last Name").fill("Vanishvili");
            page.getByPlaceholder("name@example.com").fill("vanishviligiviko@gmail.com");// getByLabel არ მუშაობდა ამ კონკრეტულ საიტზე
            assertThat(page.getByPlaceholder("First Name")).hasValue("Givi");
            assertThat(page.getByPlaceholder("Last Name")).hasValue("Vanishvili");
            assertThat(page.getByPlaceholder("name@example.com")).hasValue("vanishviligiviko@gmail.com");

            // მომხმარებელზე ორიენტირებული ლოკატორები (მაგ.getByPlaceholder) უფრო სტაბილურია, ვიდრე
            // DOM-ის სტრუქტურაზე დამოკიდებული გრძელი სელექტორები, რადგან ეყრდნობა იმას, რასაც
            // მომხმარებელი ხედავს და არა შიდა div/layout ტეგებს, რომლებიც UI-ის ცვლილებისას ადვილად იცვლება.
        } finally {
            browser.close();
        }

    }

    @Test
    public void cssVsXpathTest() {
        try {
            page.navigate(Constants.DEMOQA);
            page.locator("#userNumber").isVisible();
            page.locator("#userNumber").fill("591815471");
            assertThat(page.locator("#userNumber")).hasValue("591815471");
            page.locator("//*[@id=\"userNumber\"]").isVisible();
            page.locator("//*[@id=\"userNumber\"]").fill("591815471");
            assertThat(page.locator("//*[@id=\"userNumber\"]")).hasValue("591815471");

            // CSS სელექტორში ID აღინიშნება '#' სიმბოლოთი (მაგ."#userNumber"), ხოლო XPath-ში
            // '//', ტეგის/კვანძის მითითება და '@' ატრიბუტის წინ (მაგ."//*[@id='userNumber']")


        } finally {
            browser.close();
        }
    }

    @Test
    public void filteredHobbySelectionTest() {
        try {
            page.navigate(Constants.DEMOQA);
            Locator readingCheck = page.locator("#hobbiesWrapper > div.col-md-9.col-sm-12")
                    .filter(new Locator.FilterOptions().setHasText("Reading"));
            readingCheck.locator("#hobbies-checkbox-2").click();
            assertThat(readingCheck.locator("#hobbies-checkbox-2")).isChecked();
            Locator sportsCheck = page.locator("#hobbiesWrapper > div.col-md-9.col-sm-12")
                    .filter(new Locator.FilterOptions().setHasText("Sports"));
            assertThat(sportsCheck.locator("#hobbies-checkbox-1")).not().isChecked();

            // filter() არჩევს რომელი კონტეინერი/ელემენტი დარჩეს მოცემული პირობით (მაგ., ტექსტით),
            // ხოლო (.locator(...)) ამ შერჩეული ელემენტის შიგნით ეძებს ქვე-ელემენტს

        } finally {
            browser.close();
        }


    }

    @Test
    public void formValuesWithAssertJTest() {
        try {
            page.navigate(Constants.DEMOQA);
            Locator firstName = page.getByPlaceholder("First Name");
            Locator lastName = page.getByPlaceholder("Last Name");
            Locator email = page.getByPlaceholder("name@example.com");
            Locator mobile = page.getByPlaceholder("Mobile Number");

            firstName.fill("Givi");
            lastName.fill("Vanishvili");
            email.fill("vanishviligiviko@gmail.com");
            mobile.fill("591815471");

            List<String> actualValues = List.of(
                    firstName.inputValue(),
                    lastName.inputValue(),
                    email.inputValue(),
                    mobile.inputValue()
            );
            Assertions.assertThat(actualValues).containsExactly(
                            "Givi",
                            "Vanishvili",
                            "vanishviligiviko@gmail.com",
                            "591815471")
                    .allMatch(value -> value != null);
            System.out.println(actualValues);

            // AssertJ შესაფერისია Java-ს სიისთვის, რადგან პირდაპირ მეხსიერებაში არსებულ კოლექციას
            // ამოწმებს სხვადასხვა მეთოდებით (მაგ. .allMatch, .containsExactly)


        } finally {
            browser.close();

        }
    }

    @Test
    public void submitFormAndVerifySummaryTest(){
        try {
            page.navigate(Constants.DEMOQA);
            Locator fName = page.getByPlaceholder("First Name");
            fName.fill("Givi");
            Locator lName = page.getByPlaceholder("Last Name");
            lName.fill("Vanishvili");
            Locator stMail = page.getByPlaceholder("name@example.com");
            stMail.fill("vanishviligiviko@gmail.com");
            Locator mobile = page.getByPlaceholder("Mobile Number");
            mobile.fill("5918154711");
            page.locator("#gender-radio-1").click();
            Locator hobbies = page.locator("#hobbies-checkbox-2");
            hobbies.click();
            String expectHobbies = hobbies.inputValue();
            page.getByPlaceholder("Current Address").fill("Tbilisi");
            String expectStudent = fName.inputValue() +" "+ lName.inputValue();

            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();
            Locator nextWindow = page.locator("#example-modal-sizes-title-lg");
            assertThat(nextWindow).hasText("Thanks for submitting the form");
            Locator student = page.locator(".modal-content table tr:nth-child(1) td:nth-child(2)");
            assertThat(student).hasText(expectStudent);
            Locator studentMail = page.locator(".modal-content table tr:nth-child(2) td:nth-child(2)");
            assertThat(studentMail).hasText(stMail.inputValue());
            Locator studentMobile = page.locator(".modal-content table tr:nth-child(4) td:nth-child(2)");
            assertThat(studentMobile).hasText(mobile.inputValue());
            Locator studentHobbies = page.locator(".modal-content table tr:nth-child(7) td:nth-child(2)");
            assertThat(studentHobbies).hasText("Reading");

            // Playwright-ის assertThat ავტომატურად ელოდება მოდალის გამოჩენას და ტექსტის განახლებას
            // ამიტომ Thread.sleep() საჭირო არ არის


        }finally {
            browser.close();
        }
    }
}
