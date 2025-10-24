package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchResultsPage;

public class SearchTest extends BaseTest {

    @DataProvider(name = "searchData")
    public Object[][] getSearchData() {
        return new Object[][] {
            {"laptop"},
            {"iphone"},
            {"headphones"}
        };
    }

    @Test(dataProvider = "searchData", groups = {"search"})
    public void verifySearchResults(String product) {
        HomePage home = new HomePage(driver);
        SearchResultsPage results = home.searchProduct(product);
        Assert.assertTrue(results.isResultDisplayed(),
                "No results found for: " + product);
    }
}

