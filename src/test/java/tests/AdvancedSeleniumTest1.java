package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.net.URL;
import java.time.Duration;
import java.util.*;

public class AdvancedSeleniumTest1 {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeTest
    @Parameters({"browser", "browserVersion", "platform"})
    public void setup(String browser, String browserVersion, String platform) throws Exception {

        String username = "prajgodambe";
        String accessKey = "88JxEkvfe80X6fZxRVflBzFJ7OkPPdn8nvCpVnydoFJit74lHB";

        String hubURL = "https://" + username + ":" + accessKey + "@hub.lambdatest.com/wd/hub";

        MutableCapabilities capabilities = new MutableCapabilities();
        capabilities.setCapability("browserName", browser);
        capabilities.setCapability("browserVersion", browserVersion);

        HashMap<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("platformName", platform);
        ltOptions.put("project", "LambdaTest Grid Validation");
        ltOptions.put("build", "Parallel Grid Build");
        ltOptions.put("name", browser + " - " + platform + " Advanced Selenium Test1");

        capabilities.setCapability("LT:Options", ltOptions);

        driver = new RemoteWebDriver(new URL(hubURL), capabilities);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void testScenario() {

    	// Step 1: Navigate to site
        driver.get("https://www.testmu.ai/");

        // Step 2: Explicit wait till DOM elements are available
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

     // Step 3: Scroll to 'Explore Agentic Clouds'
        WebElement exploreLink = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("//a[contains(text(),'Explore Agentic Clouds')]")));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", exploreLink);

        // Step 4: Force open in NEW TAB
        String url = exploreLink.getAttribute("href");

        ((JavascriptExecutor) driver)
                .executeScript("window.open(arguments[0], '_blank');", url);
     // Step 5: Save window handles
        wait.until(d -> driver.getWindowHandles().size() == 2);

        Set<String> handles = driver.getWindowHandles();
        List<String> windows = new ArrayList<>(handles);

        System.out.println("Window Handles:");
        windows.forEach(System.out::println);

        // Switch to new tab
        driver.switchTo().window(windows.get(1));
     // Step 6: Verify URL
        String expectedURL = "https://www.testmuai.com/agentic-cloud/";
        wait.until(ExpectedConditions.urlToBe(expectedURL));
        if(driver.getCurrentUrl().equals(expectedURL))
        {
            System.out.println("URL is same as expected...");

        }
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL,
                "URL validation failed!");

        // Step 7: Scroll to required WebElement
        WebElement scaleText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Seamlessly Scale with Agentic Cloud')]")));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", scaleText);
     // Step 8: Click Try Now For Free - ENSURE same window
        WebElement tryFreeBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(),'Try Now For Free')]")));

        String tryFreeUrl = tryFreeBtn.getAttribute("href");

        // Force navigation in SAME window
        driver.get(tryFreeUrl);
        System.out.println("Clicked on Try Now For Free");

     // Step 9: Verify page title
        String expectedTitle = "Sign up for free | Cross Browser Testing Tool";

        wait.until(ExpectedConditions.titleContains(expectedTitle));

        if (driver.getTitle().contains(expectedTitle)) {
            System.out.println("Title is as expected...");
        } else {
            Assert.fail("Page title validation failed!");
        }
     // Step 10: Close the current window using window handle
        driver.switchTo().window(windows.get(1));
        driver.close();
        System.out.println("Current Window is closed...");

        // Step 11: Switch to remaining window
        Set<String> remainingWindows = driver.getWindowHandles();
        driver.switchTo().window(remainingWindows.iterator().next());

        // Print current window count
        System.out.println("Current window count: " + remainingWindows.size());

        // Step 12: Navigate to blog page
        driver.get("https://www.testmu.ai/blog");
        System.out.println("Navigated to Blog page");
     // Step 13: Click on Community link
        WebElement communityLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Community']")));
        communityLink.click();

        // Wait for URL and verify
        String expectedCommunityURL = "https://community.testmuai.com/";
        wait.until(ExpectedConditions.urlToBe(expectedCommunityURL));

        Assert.assertEquals(driver.getCurrentUrl(), expectedCommunityURL,
                "Community URL verification failed!");

        System.out.println("Community URL verified successfully...");
     // Step 14: Close current browser window
        driver.close();
        System.out.println("Browser closed successfully...");


    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
