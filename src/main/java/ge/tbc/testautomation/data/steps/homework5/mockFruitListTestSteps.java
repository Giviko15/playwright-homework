package ge.tbc.testautomation.data.steps.homework5;

import com.microsoft.playwright.*;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.data.pages.homework5.mockFruitListTestPages;
import io.qameta.allure.Step;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class mockFruitListTestSteps {
    private final Page page;
    private final mockFruitListTestPages mockFruits;

    public mockFruitListTestSteps(Page page) {
        this.page = page;
        mockFruits = new mockFruitListTestPages(page);
    }

    @Step("Open page")
    public mockFruitListTestSteps open() {
        page.navigate(Constants.DEMO_URL);
        return this;
    }
    @Step("Mock site")
    public mockFruitListTestSteps mock(){
        String fruits = """
                [{"id":1,"name":"Mango"}, {"id":2,"name":"Kiwi"}]
                """;
        page.route(Constants.FRUITS, route -> route.fulfill(new Route.FulfillOptions().setStatus(200)
                .setContentType("application/json").setBody(fruits)));
        page.navigate(Constants.DEMO_URL);
        assertThat(mockFruits.items).hasCount(2);
        assertThat(mockFruits.items).containsText(new String[]{"Mango", "Kiwi"});

        return this;
    }
    @Step("Retrieve fruits real response and change only one of them")
    public mockFruitListTestSteps retrieve(){
        page.route(Constants.FRUITS, route -> {
            if (!route.request().method().equals("GET")) {
                route.resume();
                return;
            }
        APIResponse original = route.fetch();
        String ORIGINAL = "Strawberry";
        String MOCK = "RandomFruit";
        String body = original.text().replace(ORIGINAL, MOCK);
        route.fulfill(new Route.FulfillOptions().setStatus(original.status())
                .setContentType("application/json").setBody(body));
    });
        Response content = page.waitForResponse(response ->
                        response.request().method().equals("GET") && response.url()
                                .contains("/api/v1/fruits"),
                () -> page.navigate(Constants.DEMO_URL));
        return this;

}
@Step("Verify fruits")
    public mockFruitListTestSteps verify(){
    assertThat(page.getByText("RandomFruit")).isVisible();
    assertThat(page.getByText("Banana")).isVisible();
    return this;
}
@Step("Status500")
    public mockFruitListTestSteps status500(){
    page.route(Constants.FRUITS, route -> route.fulfill(
            new Route.FulfillOptions()
                    .setStatus(500)
                    .setContentType("application/json")
                    .setBody("""
            {
                "error": "Service unavailable"
            }
        """)));

    Response response = page.waitForResponse(Constants.FRUITS, () -> page.navigate(Constants.DEMO_URL));
    if (response.status() != 500) {
        throw new AssertionError("Expected status 500, but got: " + response.status());
    }

    return this;
}
@Step("Abort the fruit request and take screenshot")
    public mockFruitListTestSteps abort(){
    BrowserContext context = page.context();
    context.tracing().start();
    try {
        page.route(Constants.FRUITS, Route::abort);
        Request request = page.waitForRequest(Constants.FRUITS, () -> page.navigate(Constants.DEMO_URL));
        if (request.response() != null) {
            throw new AssertionError("Expected null response");
        }
        if (request.failure() == null) {
            throw new AssertionError("Expected non-null failure");
        }


    }finally{ context.tracing().stop(new Tracing.StopOptions()
                    .setPath(Paths.get("target/traces/failed-request.zip"))
            );
        }
    return this;
}
@Step("Change title on TBC site")
    public mockFruitListTestSteps TBC(){
    String ORIGINAL = "Advantages of Mobile Bank";
    String MOCK = "Automation Academy Demo";
    page.route(Constants.TBC_API, route -> {
        if (!route.request().method().equals("GET")) {
            route.resume();
            return;
        }
        APIResponse original = route.fetch();
        String body = original.text().replace(ORIGINAL, MOCK);
        route.fulfill(new Route.FulfillOptions().setStatus(original.status())
                .setContentType("application/json").setBody(body));});
    Response content = page.waitForResponse(response ->
                    response.request().method().equals("GET") && response.url().equals(Constants.TBC_API),
            () -> page.navigate(Constants.TBC_URL));
    assertThat(page.getByText(MOCK, new Page.GetByTextOptions().setExact(true))).isVisible();
    if (content.status() != 200) {
        throw new AssertionError("Expected status 200, but got: " + content.status());
    }
    assertThat(page.getByText("Get TBC Card", new Page.GetByTextOptions().setExact(true))).isVisible();
    return this;
}

}
