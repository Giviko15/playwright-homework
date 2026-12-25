package ge.tbc.testautomation.testng1;

import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class CatalogGroupsTest {
    private final List<String> products = List.of("ItemA", "ItemB");
    private final List<Double> prices = List.of(10.0, 20.0);

    @BeforeTest(alwaysRun = true)
    public void beforeTest(ITestContext context) {
        System.out.println("[BeforeTest] " + context.getCurrentXmlTest().getName());
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod(Method method) {
        System.out.println("[BeforeMethod] " + method.getName());
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod(Method method) {
        System.out.println("[AfterMethod] " + method.getName());
    }

    @Test(groups = {"smoke", "regression"})
    public void catalogAvailability() {
        assertThat(products).isNotEmpty();
    }

    @Test(groups = {"regression"})
    public void productPrices() {
        assertThat(prices).allMatch(p -> p > 0);
    }

    @Test(groups = {"smoke", "regression", "slow"})
    public void catalogExport() {
        List<String> exported = List.of("ItemA", "ItemB");
        Set<String> unique = new HashSet<>(exported);
        assertThat(exported).containsExactlyInAnyOrderElementsOf(products);
        assertThat(unique).hasSameSizeAs(exported);
    }
}
