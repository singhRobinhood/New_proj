package recorded_flow_on_rahulshettyacademy_com_20261226T195128_436d7637;


import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicReference;
import java.util.ArrayList;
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
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class recorded_flow_on_rahulshettyacademy_com_20261226T195128_436d7637Test {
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
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");
            waitForReady();
            By by_1 = By.cssSelector("input[name=\"radioButton\"][value=\"radio1\"]");
            smartSetChecked(by_1, true);
            By by_2 = By.cssSelector("#autocomplete");
            smartFill(by_2, "indi");
            By by_3 = By.cssSelector("li.ui-menu-item:nth-of-type(2)");
            safeClick(by_3);
            By by_4 = By.cssSelector("#dropdown-class-example");
            smartSelect(by_4, "Option2");
            By by_5 = By.cssSelector("#checkBoxOption1");
            smartSetChecked(by_5, true);
            By by_6 = By.cssSelector("#checkBoxOption3");
            smartSetChecked(by_6, true);
            By by_7 = By.cssSelector("#openwindow");
            safeClick(by_7);
            wait.until(d -> d.getWindowHandles().size() > 1);
            List<String> handles_8 = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(handles_8.get(Math.min(1, handles_8.size() - 1)));
            waitForReady();
            Assertions.assertTrue(wait.until(ExpectedConditions.urlContains("https://www.qaclickacademy.com/")));
            List<String> handles_10 = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(handles_10.get(Math.min(0, handles_10.size() - 1)));
            waitForReady();
            By by_11 = By.cssSelector("#opentab");
            safeClick(by_11);
            wait.until(d -> d.getWindowHandles().size() > 1);
            List<String> handles_12 = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(handles_12.get(Math.min(1, handles_12.size() - 1)));
            waitForReady();
            Assertions.assertTrue(wait.until(ExpectedConditions.urlContains("https://www.qaclickacademy.com/")));
            List<String> handles_14 = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(handles_14.get(Math.min(0, handles_14.size() - 1)));
            waitForReady();
            By by_15 = By.cssSelector("#name");
            smartFill(by_15, "akshay");
            // Dialog handler armed for the next triggering action
            By by_17 = By.cssSelector("#confirmbtn");
            safeClick(by_17);
            Alert alert_17 = wait.until(ExpectedConditions.alertIsPresent());
            alert_17.accept();
            By by_18 = By.cssSelector("#hide-textbox");
            safeClick(by_18);
            By by_19 = By.cssSelector("#show-textbox");
            safeClick(by_19);
            By by_20 = By.cssSelector("#displayed-text");
            smartFill(by_20, "test");
            By by_21 = By.cssSelector("#hide-textbox");
            safeClick(by_21);
        } catch (Exception | AssertionError _t) {
            captureFailureScreenshot("recorded_flow_on_rahulshettyacademy_com_20261226T195128_436d7637Test");
            throw _t;
        }
    }
}
