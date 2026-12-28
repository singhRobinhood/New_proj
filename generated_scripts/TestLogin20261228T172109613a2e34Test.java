package TestLogin20261228T172109613a2e34Test;


import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.InvalidElementStateException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestLogin20261228T172109613a2e34Test {
    private WebDriver driver;
    private WebDriverWait wait;
    private Path tempProfile;

    private static String readSecret(String name) {
        String val = System.getenv(name);
        if (val == null || val.isBlank() || val.trim().matches("\\$\\([A-Z0-9_]+\\)")) {
            throw new IllegalStateException("Missing or unexpanded ADO secret variable: " + name);
        }
        return val;
    }

    private void waitForReady() {
        try {
            wait.until(d -> "complete".equals(((JavascriptExecutor) d).executeScript("return document.readyState")));
        } catch (TimeoutException ignored) {}
    }

    private boolean isInteractable(WebElement el) {
        try {
            return el.isDisplayed() && el.isEnabled() && !"true".equalsIgnoreCase(el.getAttribute("aria-disabled"));
        } catch (StaleElementReferenceException e) {
            return false;
        }
    }

    private WebElement smartLocateUnique(List<By> candidates, String stepName) {
        List<String> ambiguous = new ArrayList<>();
        try {
            return wait.until(d -> {
                ambiguous.clear();
                for (int i = 0; i < candidates.size(); i++) {
                    By cand = candidates.get(i);
                    List<WebElement> els = d.findElements(cand);
                    if (els.size() == 1 && isInteractable(els.get(0))) {
                        if (i > 0) {
                            System.out.println("[HEAL_EVENT] {\"tier_used\":1,\"mode\":\"static_fallback\",\"framework\":\"selenium-java\",\"step_key\":\"" + stepName.replace("\"", "") + "\",\"proposed_locator\":\"" + cand.toString().replace("\"", "") + "\",\"fallback_index\":" + i + "}");
                        }
                        return els.get(0);
                    } else if (els.size() > 1) {
                        ambiguous.add(cand.toString() + "(count=" + els.size() + ")");
                    }
                }
                return null;
            });
        } catch (TimeoutException e) {
            if (!ambiguous.isEmpty()) {
                throw new IllegalStateException("AMBIGUOUS_ELEMENT: Multiple elements matched for " + stepName + ": " + String.join(", ", ambiguous));
            }
            throw e;
        }
    }

    private void safeClickCandidates(List<By> candidates, boolean scroll, String stepName) {
        WebElement el = smartLocateUnique(candidates, stepName);
        if (scroll) ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el);
        el.click();
    }

    private void smartFillCandidates(List<By> candidates, String value, String stepName) {
        WebElement el = smartLocateUnique(candidates, stepName);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el);
        el.clear();
        el.sendKeys(value);
    }

    private void safeClick(By locator) {
        safeClick(locator, true);
    }

    private void safeClick(By locator, boolean scroll) {
        wait.until(d -> {
            try {
                WebElement el = d.findElement(locator);
                if (!isInteractable(el)) return false;
                if (scroll) ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el);
                el.click();
                return true;
            } catch (NoSuchElementException | StaleElementReferenceException | InvalidElementStateException e) {
                return false;
            }
        });
    }

    private void smartFill(By locator, String value) {
        wait.until(d -> {
            try {
                WebElement el = d.findElement(locator);
                if (!isInteractable(el)) return false;
                ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el);
                el.clear();
                el.sendKeys(value);
                return true;
            } catch (NoSuchElementException | StaleElementReferenceException | InvalidElementStateException e) {
                return false;
            }
        });
    }

    private void smartSetChecked(By locator, boolean desired) {
        wait.until(d -> {
            try {
                WebElement el = d.findElement(locator);
                if (!isInteractable(el)) return false;
                ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el);
                if (el.isSelected() != desired) { el.click(); }
                return el.isSelected() == desired;
            } catch (NoSuchElementException | StaleElementReferenceException | InvalidElementStateException e) {
                return false;
            }
        });
    }

    private void smartPressKey(By locator, CharSequence key) {
        wait.until(d -> {
            try {
                WebElement el = d.findElement(locator);
                if (!isInteractable(el)) return false;
                ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el);
                el.sendKeys(key);
                return true;
            } catch (NoSuchElementException | StaleElementReferenceException | InvalidElementStateException e) {
                return false;
            }
        });
    }

    private boolean waitForTextEquals(By locator, String expected) {
        AtomicReference<String> last = new AtomicReference<>("<element not found>");
        try {
            return Boolean.TRUE.equals(wait.until(d -> {
                try {
                    String txt = d.findElement(locator).getText().trim();
                    last.set(txt);
                    return txt.equals(expected.trim());
                } catch (NoSuchElementException | StaleElementReferenceException e) {
                    return false;
                }
            }));
        } catch (TimeoutException e) {
            throw new AssertionError("Expected text '" + expected + "' on " + locator + ", last seen '" + last.get() + "'");
        }
    }

    private boolean waitForTextContains(By locator, String expected) {
        AtomicReference<String> last = new AtomicReference<>("<element not found>");
        try {
            return Boolean.TRUE.equals(wait.until(d -> {
                try {
                    String txt = d.findElement(locator).getText();
                    last.set(txt);
                    return txt.contains(expected);
                } catch (NoSuchElementException | StaleElementReferenceException e) {
                    return false;
                }
            }));
        } catch (TimeoutException e) {
            throw new AssertionError("Expected '" + expected + "' in " + locator + ", last seen '" + last.get() + "'");
        }
    }

    private boolean waitForTextNotContains(By locator, String unexpected) {
        AtomicReference<String> last = new AtomicReference<>("<element not found>");
        try {
            return Boolean.TRUE.equals(wait.until(d -> {
                try {
                    String txt = d.findElement(locator).getText();
                    last.set(txt);
                    return !txt.contains(unexpected);
                } catch (NoSuchElementException | StaleElementReferenceException e) {
                    return false;
                }
            }));
        } catch (TimeoutException e) {
            throw new AssertionError("Expected '" + unexpected + "' absent from " + locator + ", last seen '" + last.get() + "'");
        }
    }

    private boolean waitForAttrEquals(By locator, String attr, String expected) {
        AtomicReference<String> last = new AtomicReference<>("<element not found>");
        try {
            return Boolean.TRUE.equals(wait.until(d -> {
                try {
                    String val = d.findElement(locator).getAttribute(attr);
                    last.set(val);
                    return expected.equals(val);
                } catch (NoSuchElementException | StaleElementReferenceException e) {
                    return false;
                }
            }));
        } catch (TimeoutException e) {
            throw new AssertionError("Expected " + attr + "='" + expected + "' on " + locator + ", last seen '" + last.get() + "'");
        }
    }

    private boolean waitForAbsent(By locator) {
        return Boolean.TRUE.equals(wait.until(d -> d.findElements(locator).isEmpty()));
    }

    private void captureFailureScreenshot(String label) {
        try {
            if (driver instanceof TakesScreenshot) {
                Path dir = Path.of("screenshots");
                Files.createDirectories(dir);
                byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Files.write(dir.resolve(label + ".png"), png);
            }
        } catch (Exception ignored) {}
    }

    @BeforeEach
    void setUp() throws Exception {
        tempProfile = Files.createTempDirectory("chrome-profile-");
        ChromeOptions opts = new ChromeOptions();
        opts.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--window-size=1366,900", "--user-data-dir=" + tempProfile.toString());
        driver = new ChromeDriver(opts);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15), Duration.ofMillis(200));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) { driver.quit(); }
    }

    @Test
    void scenarioFlow() throws Exception {
        String secret_TEST_PASSWORD = readSecret("TEST_PASSWORD");
        try {
            driver.get("https://practicetestautomation.com");
            waitForReady();
            By by_1 = By.cssSelector("#menu-item-20 > a");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='PRACTICE']"), By.cssSelector("#menu-item-20 > a"), By.cssSelector("a[href=\"https://practicetestautomation.com/practice/\"]")), true, "click_1");
            By by_2 = By.cssSelector("div.wp-block-columns.is-layout-flex:nth-of-type(1) > div.wp-block-column.is-layout-flow:nth-of-type(1) > p.wp-block-paragraph > a");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='Test Login Page']"), By.cssSelector("a[href=\"https://practicetestautomation.com/practice-test-login/\"]"), By.cssSelector("div.wp-block-columns.is-layout-flex:nth-of-type(1) > div.wp-block-column.is-layout-flow:nth-of-type(1) > p.wp-block-paragraph > a")), true, "click_2");
            By by_3 = By.cssSelector("#username");
            smartFillCandidates(Arrays.asList(By.cssSelector("#username"), By.cssSelector("input[name=\"username\"]"), By.xpath("//input[@id='username']")), "student", "input_3");
            By by_4 = By.cssSelector("#password");
            safeClickCandidates(Arrays.asList(By.cssSelector("#password"), By.cssSelector("input[name=\"password\"]"), By.xpath("//input[@id='password']")), true, "click_4");
            By by_5 = By.cssSelector("#username");
            WebElement el_5 = wait.until(ExpectedConditions.visibilityOfElementLocated(by_5));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el_5);
            el_5.clear();
            By by_6 = By.cssSelector("#username");
            smartFillCandidates(Arrays.asList(By.cssSelector("#username"), By.cssSelector("input[name=\"username\"]"), By.xpath("//input[@id='username']")), "student", "input_6");
            By by_7 = By.cssSelector("#password");
            smartFillCandidates(Arrays.asList(By.cssSelector("#password"), By.cssSelector("input[name=\"password\"]"), By.xpath("//input[@id='password']")), secret_TEST_PASSWORD, "input_7");
            By by_8 = By.cssSelector("#submit");
            safeClickCandidates(Arrays.asList(By.cssSelector("#submit"), By.xpath("//button[normalize-space()='Submit']")), true, "click_8");
            By by_9 = By.cssSelector("h1.post-title");
            Assertions.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(by_9)).isDisplayed());
            By by_10 = By.cssSelector("a.wp-block-button__link.has-text-color");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='Log out']"), By.cssSelector("a.wp-block-button__link.has-text-color"), By.cssSelector("a[href=\"https://practicetestautomation.com/practice-test-login/\"]")), true, "click_10");
            By by_11 = By.cssSelector("h2");
            Assertions.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(by_11)).isDisplayed());
        } catch (Exception | AssertionError _t) {
            captureFailureScreenshot("TestLogin20261228T172109613a2e34Test");
            throw _t;
        }
    }
}
