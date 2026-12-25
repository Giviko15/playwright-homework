package ge.tbc.testautomation.homework5;

import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.steps.homework5.mockFruitListTestSteps;
import io.qameta.allure.*;
import org.testng.annotations.Test;

public class mockFruitListTest extends BaseTest {
    @Epic("Playwright Network Interception")
    @Feature("API Mocking & Tracing")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Intercepts the fruits API request and returns a mocked fruit list.")
    @Test
    public void mockFruitListTest(){
        new mockFruitListTestSteps(page)
                .open()
                .mock();
    }
    @Epic("Playwright Network Interception")
    @Feature("API Mocking & Tracing")
    @Severity(SeverityLevel.NORMAL)
    @Description("Fetches the real fruits API response, modifies it, and verifies the updated UI.")
    @Test
    public void modifyFruitResponseTest(){
        new mockFruitListTestSteps(page)
                .retrieve()
                .verify();
    }
    @Epic("Playwright Network Interception")
    @Feature("API Mocking & Tracing")
    @Severity(SeverityLevel.NORMAL)
    @Description("Intercepts the fruits API request and fulfills it with a 500 Internal Server Error status.")
    @Test
    public void httpErrorResponseTest(){
        new mockFruitListTestSteps(page)
                .status500();
    }
    @Epic("Playwright Network Interception")
    @Feature("API Mocking & Tracing")
    @Severity(SeverityLevel.NORMAL)
    @Description("Aborts the fruits API request, verifies the failure, and saves the Playwright trace.")
    @Test
    public void failedRequestTraceTest(){
        new mockFruitListTestSteps(page)
                .abort();
    }
    @Epic("Playwright Network Interception")
    @Feature("API Mocking & Tracing")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Intercepts a public GET JSON response on tbcbank.ge/en," +
            " replaces a heading with 'Automation Academy Demo', and verifies visibility.")
    @Test
    public void tbcPublicContentMockTest(){
        new mockFruitListTestSteps(page)
                .TBC();
    }
}
