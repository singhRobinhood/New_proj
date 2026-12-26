package recorded_flow_on_rahulshettyacademy_com_20261226T173720_48300e91;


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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class recorded_flow_on_rahulshettyacademy_com_20261226T173720_48300e91Test {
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

    private void smartSelect(By locator, String label) {
        wait.until(d -> {
            try {
                WebElement el = d.findElement(locator);
                if (!isInteractable(el)) return false;
                ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el);
                Select sel = new Select(el);
                if (sel.getOptions().stream().anyMatch(o -> o.getText().trim().equals(label.trim()))) {
                    sel.selectByVisibleText(label);
                    return true;
                }
                if (sel.getOptions().stream().anyMatch(o -> label.equals(o.getAttribute("value")))) {
                    sel.selectByValue(label);
                    return true;
                }
                return false;
            } catch (NoSuchElementException | StaleElementReferenceException | InvalidElementStateException e) {
                return false;
            }
        });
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
        try {
            driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
            waitForReady();
            // TODO: recorder warning: ambiguous_pw_locator
            By by_1 = By.cssSelector("div.product:nth-of-type(1) > div.stepper-input:nth-of-type(2) > a.increment:nth-of-type(2)");
            safeClick(by_1);
            // TODO: recorder warning: ambiguous_pw_locator
            By by_2 = By.cssSelector("div.product:nth-of-type(1) > div.product-action:nth-of-type(3) > button");
            safeClick(by_2);
            // TODO: recorder warning: ambiguous_pw_locator
            By by_3 = By.cssSelector("div.product:nth-of-type(6) > div.product-action:nth-of-type(3) > button");
            safeClick(by_3);
            By by_4 = By.cssSelector("input[placeholder=\"Search for Vegetables and Fruits\"]");
            smartFill(by_4, "onion");
            By by_5 = By.cssSelector("button.search-button");
            safeClick(by_5);
            By by_6 = By.cssSelector("a.increment:nth-of-type(2)");
            safeClick(by_6);
            By by_7 = By.cssSelector("div.product-action:nth-of-type(3) > button");
            safeClick(by_7);
            By by_8 = By.cssSelector("input[placeholder=\"Search for Vegetables and Fruits\"]");
            WebElement el_8 = wait.until(ExpectedConditions.visibilityOfElementLocated(by_8));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el_8);
            el_8.clear();
            By by_9 = By.cssSelector("a.cart-icon:nth-of-type(4)");
            safeClick(by_9);
            By by_10 = By.cssSelector("div.action-block:nth-of-type(2) > button");
            safeClick(by_10);
            By by_11 = By.cssSelector("input[placeholder=\"Enter promo code\"]");
            smartFill(by_11, "test");
            By by_12 = By.cssSelector("button.promoBtn");
            safeClick(by_12);
            By by_13 = By.cssSelector("span.promoInfo");
            Assertions.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(by_13)).isDisplayed());
            By by_14 = By.cssSelector("div.products > div > button");
            safeClick(by_14);
            By by_15 = By.cssSelector("select");
            smartSelect(by_15, "Antigua &amp; Barbuda");
            By by_16 = By.cssSelector("input.chkAgree");
            smartSetChecked(by_16, true);
            By by_17 = By.cssSelector("button");
            safeClick(by_17);
            By by_18 = By.cssSelector("div.brand.greenLogo:nth-of-type(1)");
            Assertions.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(by_18)).isDisplayed());
        } catch (Exception | AssertionError _t) {
            captureFailureScreenshot("recorded_flow_on_rahulshettyacademy_com_20261226T173720_48300e91Test");
            throw _t;
        }
    }
}
