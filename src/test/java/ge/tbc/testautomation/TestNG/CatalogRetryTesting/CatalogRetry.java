package ge.tbc.testautomation.TestNG.CatalogRetryTesting;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CatalogRetry {
    private int attempt;

    // Only the simulated service remembers the previous request, never the browser.
    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Parameters("headless")
    public void loadCatalog(@Optional("false") boolean headless) {
        int status = ++attempt == 1 ? 503 : 200;
        try (Playwright playwright = Playwright.create();
             Browser browser = playwright.chromium().launch(
                     new BrowserType.LaunchOptions().setHeadless(headless)
             );
             BrowserContext context = browser.newContext()) {
            Page page = context.newPage();
            String url = "https://catalog.test/";
            page.route(url, route -> route.fulfill(new Route.FulfillOptions()
                    .setStatus(status).setContentType("text/html")
                    .setBody(status == 503 ? "Unavailable" : """
                            <button disabled>Search</button><output>Loading</output>
                            <script>
                              const button = document.querySelector('button');
                              setTimeout(() => button.disabled = false, 300);
                              button.onclick = () => setTimeout(() => {
                                document.querySelector('output').textContent = '3 products';
                              }, 300);
                            </script>
                            """)));
            Response response = page.navigate(url);
            if (response == null) throw new AssertionError("Catalog returned no HTTP response");
            System.out.printf("Attempt %d: HTTP %d%n", attempt, response.status());
            Assert.assertEquals(response.status(), 200, "Catalog response");

            // One click waits for enabled; the assertion rechecks without clicking again.
            page.getByText("Search").click();
            assertThat(page.locator("output")).hasText("3 products");
        }
    }
}
