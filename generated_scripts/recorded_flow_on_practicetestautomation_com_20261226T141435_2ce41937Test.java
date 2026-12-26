package recorded_flow_on_practicetestautomation_com_20261226T141435_2ce41937;


import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicReference;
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

public class recorded_flow_on_practicetestautomation_com_20261226T141435_2ce41937Test {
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

    private void safeClick(By locator) {
        wait.until(d -> {
            try {
                WebElement el = d.findElement(locator);
                if (!isInteractable(el)) return false;
                ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el);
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
            driver.get("https://practicetestautomation.com/");
            waitForReady();
            By by_1 = By.cssSelector("#menu-item-20 > a");
            safeClick(by_1);
            By by_2 = By.cssSelector("div.wp-block-columns.is-layout-flex:nth-of-type(1) > div.wp-block-column.is-layout-flow:nth-of-type(1) > p.wp-block-paragraph > a");
            safeClick(by_2);
            By by_3 = By.cssSelector("#username");
            smartFill(by_3, "student");
            By by_4 = By.cssSelector("#password");
            smartFill(by_4, secret_TEST_PASSWORD);
            By by_5 = By.cssSelector("#submit");
            safeClick(by_5);
            By by_6 = By.cssSelector("h1.post-title");
            Assertions.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(by_6)).isDisplayed());
            By by_7 = By.cssSelector("a.wp-block-button__link.has-text-color");
            safeClick(by_7);
            By by_8 = By.cssSelector("#login > ul > li:nth-of-type(1)");
            Assertions.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(by_8)).isDisplayed());
        } catch (Exception | AssertionError _t) {
            captureFailureScreenshot("recorded_flow_on_practicetestautomation_com_20261226T141435_2ce41937Test");
            throw _t;
        }
    }
}
