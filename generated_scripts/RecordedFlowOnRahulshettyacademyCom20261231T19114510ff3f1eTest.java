package RecordedFlowOnRahulshettyacademyCom20261231T19114510ff3f1eTest;


import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.Arrays;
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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RecordedFlowOnRahulshettyacademyCom20261231T19114510ff3f1eTest {
    private WebDriver driver;
    private WebDriverWait wait;
    private Path tempProfile;

    private static String jsonEscape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
    }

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

    private static final String ACTIONABILITY_PROBE_JS = "const el = arguments[0], mode = String(arguments[1] || 'click').toLowerCase();const desc = (n) => {  if (!n || !n.tagName) return '';  let s = String(n.tagName).toLowerCase();  if (n.id) s += '#' + String(n.id).slice(0, 60);  if (n.classList && n.classList.length) {    const cls = Array.from(n.classList).slice(0, 2).map((c) => String(c).slice(0, 40)).join('.');    if (cls) s += '.' + cls;  }  return s;};if (!el || !el.isConnected) return {ok: false, reason: 'NOT_ATTACHED', blocker: '', detail: 'Element is not connected to DOM'};const cs = window.getComputedStyle(el);const r = el.getBoundingClientRect();if (!cs || cs.display === 'none' || cs.visibility === 'hidden' || cs.visibility === 'collapse' || r.width <= 0 || r.height <= 0 || (el.getClientRects && el.getClientRects().length === 0)) {  return {ok: false, reason: 'NOT_VISIBLE', blocker: desc(el), detail: 'Element is hidden or has zero bounding box'};}let cur = el;while (cur && cur.nodeType === 1) {  if (cur.inert === true || (cur.hasAttribute && cur.hasAttribute('inert'))) {    return {ok: false, reason: 'INERT', blocker: desc(cur), detail: 'Element is inside inert region: ' + desc(cur)};  }  cur = cur.parentElement;}if (el.disabled === true) {  return {ok: false, reason: 'DISABLED', blocker: desc(el), detail: 'Element is disabled'};}cur = el;while (cur && cur.nodeType === 1) {  if (cur.getAttribute && String(cur.getAttribute('aria-disabled') || '').toLowerCase() === 'true') {    return {ok: false, reason: 'DISABLED', blocker: desc(cur), detail: 'Element or ancestor has aria-disabled=true: ' + desc(cur)};  }  cur = cur.parentElement;}const tag = String(el.tagName || '').toLowerCase();if (tag === 'button' || tag === 'input' || tag === 'select' || tag === 'textarea' || tag === 'fieldset') {  let fs = el.parentElement;  while (fs && fs.nodeType === 1) {    if (String(fs.tagName || '').toLowerCase() === 'fieldset' && fs.disabled === true) {      let firstLegend = null;      for (let i = 0; i < fs.children.length; i++) {        if (String(fs.children[i].tagName || '').toLowerCase() === 'legend') { firstLegend = fs.children[i]; break; }      }      if (!firstLegend || !firstLegend.contains(el)) {        return {ok: false, reason: 'DISABLED', blocker: desc(fs), detail: 'Element is inside disabled fieldset: ' + desc(fs)};      }    }    fs = fs.parentElement;  }}if (mode === 'fill') {  if (el.readOnly === true || (el.hasAttribute && el.hasAttribute('readonly')) || (el.getAttribute && String(el.getAttribute('aria-readonly') || '').toLowerCase() === 'true')) {    return {ok: false, reason: 'NOT_EDITABLE', blocker: desc(el), detail: 'Element is readonly or aria-readonly=true'};  }  const nonText = {button:1,submit:1,reset:1,checkbox:1,radio:1,file:1,image:1,hidden:1,range:1,color:1};  const inpType = String(el.getAttribute ? (el.getAttribute('type') || 'text') : 'text').toLowerCase();  const isEdit = (tag === 'textarea') || (el.isContentEditable === true) || (tag === 'input' && !nonText[inpType]);  if (!isEdit) {    return {ok: false, reason: 'NOT_EDITABLE', blocker: desc(el), detail: 'Element is not editable: ' + desc(el)};  }}if (mode === 'click' || mode === 'hover') {  if (cs.pointerEvents === 'none') {    return {ok: false, reason: 'OBSCURED', blocker: desc(el), detail: 'Element has pointer-events: none'};  }  const vw = window.innerWidth || document.documentElement.clientWidth || 0;  const vh = window.innerHeight || document.documentElement.clientHeight || 0;  const left = Math.max(0, r.left), right = Math.min(vw, r.right);  const top = Math.max(0, r.top), bottom = Math.min(vh, r.bottom);  if (right <= left || bottom <= top) {    return {ok: false, reason: 'OFFSCREEN', blocker: desc(el), detail: 'Element is outside visible viewport'};  }  const cx = left + (right - left) / 2;  const cy = top + (bottom - top) / 2;  const root = (el.getRootNode && el.getRootNode().elementFromPoint) ? el.getRootNode() : document;  const hit = root.elementFromPoint(cx, cy);  if (!hit) {    return {ok: false, reason: 'OFFSCREEN', blocker: desc(el), detail: 'No element at action point'};  }  if (hit !== el && !el.contains(hit)) {    return {ok: false, reason: 'OBSCURED', blocker: desc(hit), detail: 'Action point intercepted by ' + desc(hit)};  }}return {ok: true, reason: 'OK', blocker: '', detail: ''};";

    private boolean isInteractable(WebElement el) {
        try {
            return el.isDisplayed() && el.isEnabled() && !"true".equalsIgnoreCase(el.getAttribute("aria-disabled"));
        } catch (StaleElementReferenceException e) {
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> probeActionability(WebDriver d, WebElement el, String mode) {
        try {
            Object res = ((JavascriptExecutor) d).executeScript(ACTIONABILITY_PROBE_JS, el, mode);
            if (res instanceof Map) {
                return (Map<String, Object>) res;
            }
            return Map.of("ok", false, "reason", "ACTION_FAILED", "blocker", "", "detail", "Unexpected probe result");
        } catch (StaleElementReferenceException e) {
            return Map.of("ok", false, "reason", "STALE", "blocker", "", "detail", "Element became stale during probe");
        }
    }

    private void executeActionable(List<By> candidates, String mode, boolean scroll, String stepName, Function<WebElement, Boolean> actionFn) {
        List<String> ambiguous = new ArrayList<>();
        AtomicReference<String> lastReason = new AtomicReference<>("NOT_ATTACHED");
        AtomicReference<String> lastBlocker = new AtomicReference<>("none");
        AtomicReference<String> lastDetail = new AtomicReference<>("Element not found");
        AtomicReference<String> lastExc = new AtomicReference<>("none");
        try {
            wait.until(d -> {
                ambiguous.clear();
                boolean sawSingle = false;
                for (int i = 0; i < candidates.size(); i++) {
                    By cand = candidates.get(i);
                    List<WebElement> els;
                    try {
                        els = d.findElements(cand);
                    } catch (RuntimeException e) {
                        lastReason.set("ACTION_FAILED");
                        lastExc.set(e.getClass().getSimpleName());
                        lastDetail.set(String.valueOf(e.getMessage()));
                        continue;
                    }
                    if (els.isEmpty()) continue;
                    if (els.size() > 1) {
                        ambiguous.add(cand.toString() + "(count=" + els.size() + ")");
                        continue;
                    }
                    sawSingle = true;
                    WebElement el = els.get(0);
                    try {
                        if (scroll) ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el);
                        Map<String, Object> probe = probeActionability(d, el, mode);
                        if (!Boolean.TRUE.equals(probe.get("ok"))) {
                            lastReason.set(String.valueOf(probe.getOrDefault("reason", "ACTION_FAILED")));
                            String blk = String.valueOf(probe.getOrDefault("blocker", ""));
                            lastBlocker.set(blk.isEmpty() ? "none" : blk);
                            lastDetail.set(String.valueOf(probe.getOrDefault("detail", "")));
                            lastExc.set("none");
                            continue;
                        }
                        if (i > 0) {
                            System.out.println("[HEAL_EVENT] {\"schemaVersion\":1,\"tier\":1,\"mode\":\"static_fallback\",\"status\":\"HEALED_PASS\",\"score\":1.0,\"margin\":1.0,\"adjointPassed\":true,\"framework\":\"selenium-java\",\"step\":\"" + jsonEscape(stepName) + "\",\"originalLocator\":\"" + jsonEscape(candidates.get(0).toString().length() > 512 ? candidates.get(0).toString().substring(0, 512) : candidates.get(0).toString()) + "\",\"proposedLocator\":\"" + jsonEscape(cand.toString()) + "\",\"fallbackIndex\":" + i + "}");
                        }
                        return Boolean.TRUE.equals(actionFn.apply(el));
                    } catch (StaleElementReferenceException e) {
                        lastReason.set("STALE");
                        lastExc.set(e.getClass().getSimpleName());
                        lastDetail.set(String.valueOf(e.getMessage()));
                        return false;
                    } catch (NoSuchElementException | InvalidElementStateException e) {
                        String msg = String.valueOf(e.getMessage());
                        lastReason.set(msg.toLowerCase().contains("intercepted") ? "OBSCURED" : "ACTION_FAILED");
                        lastExc.set(e.getClass().getSimpleName());
                        lastDetail.set(msg.length() > 160 ? msg.substring(0, 160) : msg);
                        return false;
                    }
                }
                if (!sawSingle && !ambiguous.isEmpty()) {
                    lastReason.set("AMBIGUOUS");
                    lastDetail.set(String.join(", ", ambiguous));
                }
                return false;
            });
        } catch (TimeoutException e) {
            if (!ambiguous.isEmpty() && ("NOT_ATTACHED".equals(lastReason.get()) || "AMBIGUOUS".equals(lastReason.get()))) {
                throw new IllegalStateException("AMBIGUOUS_ELEMENT: Multiple elements matched for " + stepName + ": " + String.join(", ", ambiguous));
            }
            throw new TimeoutException("SMART_WAIT_TIMEOUT [" + lastReason.get() + "] step=" + stepName + " locators=" + candidates + " blocker=" + lastBlocker.get() + " exc=" + lastExc.get() + " detail=" + lastDetail.get(), e);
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
                            System.out.println("[HEAL_EVENT] {\"schemaVersion\":1,\"tier\":1,\"mode\":\"static_fallback\",\"status\":\"HEALED_PASS\",\"score\":1.0,\"margin\":1.0,\"adjointPassed\":true,\"framework\":\"selenium-java\",\"step\":\"" + jsonEscape(stepName) + "\",\"originalLocator\":\"" + jsonEscape(candidates.get(0).toString().length() > 512 ? candidates.get(0).toString().substring(0, 512) : candidates.get(0).toString()) + "\",\"proposedLocator\":\"" + jsonEscape(cand.toString()) + "\",\"fallbackIndex\":" + i + "}");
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
        executeActionable(candidates, "click", scroll, stepName, el -> { el.click(); return true; });
    }

    private void smartFillCandidates(List<By> candidates, String value, String stepName) {
        executeActionable(candidates, "fill", true, stepName, el -> { el.clear(); el.sendKeys(value); return true; });
    }

    private void safeClick(By locator) {
        safeClick(locator, true);
    }

    private void safeClick(By locator, boolean scroll) {
        executeActionable(Collections.singletonList(locator), "click", scroll, "click(" + locator + ")", el -> { el.click(); return true; });
    }

    private void smartFill(By locator, String value) {
        executeActionable(Collections.singletonList(locator), "fill", true, "fill(" + locator + ")", el -> { el.clear(); el.sendKeys(value); return true; });
    }

    private void smartSetChecked(By locator, boolean desired) {
        executeActionable(Collections.singletonList(locator), "click", true, "setChecked(" + locator + ")", el -> { if (el.isSelected() != desired) { el.click(); } return el.isSelected() == desired; });
    }

    private void smartPressKey(By locator, CharSequence key) {
        executeActionable(Collections.singletonList(locator), "key", true, "pressKey(" + locator + ")", el -> { el.sendKeys(key); return true; });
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
        executeActionable(Collections.singletonList(locator), "select", true, "select(" + locator + ")", el -> {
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
        });
    }

    private void smartHover(By locator) {
        executeActionable(Collections.singletonList(locator), "hover", true, "hover(" + locator + ")", el -> { new Actions(driver).moveToElement(el).perform(); return true; });
    }

    private void smartDoubleClick(By locator) {
        executeActionable(Collections.singletonList(locator), "click", true, "doubleClick(" + locator + ")", el -> { new Actions(driver).doubleClick(el).perform(); return true; });
    }

    private void smartRightClick(By locator) {
        executeActionable(Collections.singletonList(locator), "click", true, "rightClick(" + locator + ")", el -> { new Actions(driver).contextClick(el).perform(); return true; });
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
        try {
            if (driver != null) { driver.quit(); }
        } finally {
            if (tempProfile != null) {
                try (var walk = Files.walk(tempProfile)) {
                    walk.sorted(java.util.Comparator.reverseOrder()).forEach(p -> {
                        try { Files.deleteIfExists(p); } catch (Exception ignored) {}
                    });
                } catch (Exception ignored) {}
            }
        }
    }

    @Test
    void scenarioFlow() throws Exception {
        try {
            driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
            waitForReady();
            By by_1 = By.cssSelector("div.product:nth-of-type(1) > div.product-action:nth-of-type(3) > button");
            safeClickCandidates(Arrays.asList(By.xpath("//button[normalize-space()='ADD TO CART']"), By.cssSelector("div.product:nth-of-type(1) > div.product-action:nth-of-type(3) > button")), true, "click_1");
            By by_2 = By.cssSelector("div.product:nth-of-type(2) > div.product-action:nth-of-type(3) > button");
            safeClickCandidates(Arrays.asList(By.xpath("//button[normalize-space()='ADD TO CART']"), By.cssSelector("div.product:nth-of-type(2) > div.product-action:nth-of-type(3) > button")), true, "click_2");
            By by_3 = By.cssSelector("div.product:nth-of-type(3) > div.stepper-input:nth-of-type(2) > a.increment:nth-of-type(2)");
            smartDoubleClick(by_3);
            By by_4 = By.cssSelector("div.product:nth-of-type(3) > div.stepper-input:nth-of-type(2) > a.increment:nth-of-type(2)");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='+']"), By.cssSelector("div.product:nth-of-type(3) > div.stepper-input:nth-of-type(2) > a.increment:nth-of-type(2)")), true, "click_4");
            By by_5 = By.cssSelector("div.product:nth-of-type(3) > div.product-action:nth-of-type(3) > button");
            safeClickCandidates(Arrays.asList(By.xpath("//button[normalize-space()='ADD TO CART']"), By.cssSelector("div.product:nth-of-type(3) > div.product-action:nth-of-type(3) > button")), true, "click_5");
            By by_6 = By.cssSelector("input[placeholder=\"Search for Vegetables and Fruits\"]");
            smartFill(by_6, "onion");
            By by_7 = By.cssSelector("a.increment:nth-of-type(2)");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='+']"), By.cssSelector("a.increment:nth-of-type(2)")), true, "click_7");
            By by_8 = By.cssSelector("div.product-action:nth-of-type(3) > button");
            safeClickCandidates(Arrays.asList(By.xpath("//button[normalize-space()='ADD TO CART']"), By.cssSelector("div.product-action:nth-of-type(3) > button")), true, "click_8");
            By by_9 = By.cssSelector("a.cart-icon:nth-of-type(4)");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='4']"), By.cssSelector("a.cart-icon:nth-of-type(4)")), true, "click_9");
            // TODO: recorder warning: ambiguous_pw_locator
            By by_10 = By.cssSelector("div.cart-preview.active:nth-of-type(2) > div:nth-of-type(1) > div:nth-of-type(1) > ul.cart-items > li.cart-item:nth-of-type(1) > a.product-remove");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='×']"), By.cssSelector("div.cart-preview.active:nth-of-type(2) > div:nth-of-type(1) > div:nth-of-type(1) > ul.cart-items > li.cart-item:nth-of-type(1) > a.product-remove")), true, "click_10");
            // TODO: recorder warning: ambiguous_pw_locator
            By by_11 = By.cssSelector("div.cart-preview.active:nth-of-type(2) > div:nth-of-type(1) > div:nth-of-type(1) > ul.cart-items > li.cart-item:nth-of-type(1) > a.product-remove");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='×']"), By.cssSelector("div.cart-preview.active:nth-of-type(2) > div:nth-of-type(1) > div:nth-of-type(1) > ul.cart-items > li.cart-item:nth-of-type(1) > a.product-remove")), true, "click_11");
            // TODO: recorder warning: ambiguous_pw_locator
            By by_12 = By.cssSelector("div.cart-preview.active:nth-of-type(2) > div:nth-of-type(1) > div:nth-of-type(1) > ul.cart-items > li.cart-item:nth-of-type(1) > a.product-remove");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='×']"), By.cssSelector("div.cart-preview.active:nth-of-type(2) > div:nth-of-type(1) > div:nth-of-type(1) > ul.cart-items > li.cart-item:nth-of-type(1) > a.product-remove")), true, "click_12");
            By by_13 = By.cssSelector("div.cart-preview.active:nth-of-type(2) > div:nth-of-type(1) > div:nth-of-type(1) > ul.cart-items > li.cart-item > a.product-remove");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='×']"), By.cssSelector("div.cart-preview.active:nth-of-type(2) > div:nth-of-type(1) > div:nth-of-type(1) > ul.cart-items > li.cart-item > a.product-remove")), true, "click_13");
            By by_14 = By.cssSelector("div.product-action:nth-of-type(3) > button");
            safeClickCandidates(Arrays.asList(By.xpath("//button[normalize-space()='ADD TO CART']"), By.cssSelector("div.product-action:nth-of-type(3) > button")), true, "click_14");
            By by_15 = By.cssSelector("a.cart-icon:nth-of-type(4)");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='1']"), By.cssSelector("a.cart-icon:nth-of-type(4)")), true, "click_15");
            By by_16 = By.cssSelector("div.action-block:nth-of-type(2) > button");
            safeClickCandidates(Arrays.asList(By.xpath("//button[normalize-space()='PROCEED TO CHECKOUT']"), By.cssSelector("div.action-block:nth-of-type(2) > button")), true, "click_16");
            By by_17 = By.cssSelector("input[placeholder=\"Enter promo code\"]");
            smartFill(by_17, "test");
            By by_18 = By.cssSelector("button.promoBtn");
            safeClickCandidates(Arrays.asList(By.xpath("//button[normalize-space()='Apply']"), By.cssSelector("button.promoBtn")), true, "click_18");
            By by_19 = By.cssSelector("span.promoInfo");
            Assertions.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(by_19)).isDisplayed());
            By by_20 = By.cssSelector("div.products > div > button");
            safeClickCandidates(Arrays.asList(By.xpath("//button[normalize-space()='Place Order']"), By.cssSelector("div.products > div > button")), true, "click_20");
            By by_21 = By.cssSelector("select");
            smartSelect(by_21, "Albania");
            By by_22 = By.cssSelector("input.chkAgree");
            smartSetChecked(by_22, true);
            By by_23 = By.cssSelector("button");
            safeClickCandidates(Arrays.asList(By.xpath("//button[normalize-space()='Proceed']"), By.cssSelector("button")), true, "click_23");
            By by_24 = By.cssSelector("div.wrapperTwo > span");
            Assertions.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(by_24)).isDisplayed());
            By by_25 = By.cssSelector("span > a");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='Home']"), By.cssSelector("span > a")), true, "click_25");
            By by_26 = By.cssSelector("a.cart-header-navlink:nth-of-type(3)");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='Flight Booking']"), By.cssSelector("a[href=\"https://rahulshettyacademy.com/dropdownsPractise/\"]"), By.cssSelector("a.cart-header-navlink:nth-of-type(3)")), true, "click_26");
            wait.until(d -> d.getWindowHandles().size() > 1);
            List<String> handles_27 = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(handles_27.get(Math.min(1, handles_27.size() - 1)));
            waitForReady();
            By by_28 = By.cssSelector("input[name=\"ctl00_mainContent_ddl_originStation1_CTXT\"]");
            safeClick(by_28);
            By by_29 = By.cssSelector("div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(7) > a");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='Bhopal (BHO)']"), By.cssSelector("div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(7) > a")), true, "click_29");
            By by_30 = By.cssSelector("input[name=\"ctl00$mainContent$rbtnl_Trip\"][value=\"TripPlanner\"]");
            smartSetChecked(by_30, true);
            By by_31 = By.cssSelector("#MultiCityModelAlert");
            safeClickCandidates(Arrays.asList(By.cssSelector("#MultiCityModelAlert"), By.xpath("//a[normalize-space()='Ok']")), true, "click_31");
            By by_32 = By.cssSelector("input[name=\"ctl00_mainContent_ddl_originStation1_CTXT\"]");
            safeClick(by_32);
            By by_33 = By.cssSelector("#glsctl00_mainContent_ddl_originStation1_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(3) > a");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='Amritsar (ATQ)']"), By.cssSelector("#glsctl00_mainContent_ddl_originStation1_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(3) > a")), true, "click_33");
            By by_34 = By.cssSelector("#glsctl00_mainContent_ddl_destinationStation1_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(3) > a");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='Bengaluru (BLR)']"), By.cssSelector("#glsctl00_mainContent_ddl_destinationStation1_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(3) > a")), true, "click_34");
            By by_35 = By.cssSelector("input[name=\"ctl00_mainContent_ddl_originStation2_CTXT\"]");
            safeClick(by_35);
            By by_36 = By.cssSelector("#glsctl00_mainContent_ddl_originStation2_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(4) > a");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='Bagdogra (IXB)']"), By.cssSelector("#glsctl00_mainContent_ddl_originStation2_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(4) > a")), true, "click_36");
            By by_37 = By.cssSelector("#glsctl00_mainContent_ddl_destinationStation2_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(3) > a");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='Bengaluru (BLR)']"), By.cssSelector("#glsctl00_mainContent_ddl_destinationStation2_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(3) > a")), true, "click_37");
            By by_38 = By.cssSelector("input[name=\"ctl00_mainContent_ddl_originStation3_CTXT\"]");
            safeClick(by_38);
            By by_39 = By.cssSelector("#glsctl00_mainContent_ddl_originStation3_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li.city_selected:nth-of-type(1) > a");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='Adampur (AIP)']"), By.cssSelector("#glsctl00_mainContent_ddl_originStation3_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li.city_selected:nth-of-type(1) > a")), true, "click_39");
            By by_40 = By.cssSelector("#glsctl00_mainContent_ddl_destinationStation3_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(2) > a");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='Chennai (MAA)']"), By.cssSelector("#glsctl00_mainContent_ddl_destinationStation3_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(2) > a")), true, "click_40");
            By by_41 = By.cssSelector("#divpaxinfo");
            safeClickCandidates(Arrays.asList(By.cssSelector("#divpaxinfo"), By.xpath("//div[@id='divpaxinfo']")), true, "click_41");
            By by_42 = By.cssSelector("#hrefIncInf");
            safeClickCandidates(Arrays.asList(By.cssSelector("#hrefIncInf"), By.xpath("//span[normalize-space()='+']")), true, "click_42");
            By by_43 = By.cssSelector("#hrefIncChd");
            safeClickCandidates(Arrays.asList(By.cssSelector("#hrefIncChd"), By.xpath("//span[normalize-space()='+']")), true, "click_43");
            By by_44 = By.cssSelector("#hrefIncChd");
            safeClickCandidates(Arrays.asList(By.cssSelector("#hrefIncChd"), By.xpath("//span[normalize-space()='+']")), true, "click_44");
            By by_45 = By.cssSelector("#hrefIncChd");
            safeClickCandidates(Arrays.asList(By.cssSelector("#hrefIncChd"), By.xpath("//span[normalize-space()='+']")), true, "click_45");
            By by_46 = By.cssSelector("#hrefIncChd");
            safeClickCandidates(Arrays.asList(By.cssSelector("#hrefIncChd"), By.xpath("//span[normalize-space()='+']")), true, "click_46");
            By by_47 = By.cssSelector("#ctl00_mainContent_DropDownListCurrency");
            smartSelect(by_47, "AED");
            By by_48 = By.cssSelector("#btnAddMore1");
            safeClickCandidates(Arrays.asList(By.cssSelector("#btnAddMore1"), By.xpath("//input[@id='btnAddMore1']")), true, "click_48");
            By by_49 = By.cssSelector("#btnRemove2");
            safeClickCandidates(Arrays.asList(By.cssSelector("#btnRemove2"), By.xpath("//input[@id='btnRemove2']")), true, "click_49");
            By by_50 = By.cssSelector("#ctl00_mainContent_chk_friendsandfamily");
            smartSetChecked(by_50, true);
            By by_51 = By.cssSelector("#ctl00_mainContent_chk_SeniorCitizenDiscount");
            smartSetChecked(by_51, true);
            By by_52 = By.cssSelector("#ctl00_mainContent_btn_FindFlights");
            safeClickCandidates(Arrays.asList(By.cssSelector("#ctl00_mainContent_btn_FindFlights"), By.cssSelector("input[name=\"ctl00$mainContent$btn_FindFlights\"]"), By.xpath("//input[@id='ctl00_mainContent_btn_FindFlights']")), true, "click_52");
            By by_53 = By.cssSelector("input[name=\"ctl00$mainContent$rbtnl_Trip\"][value=\"OneWay\"]");
            smartSetChecked(by_53, true);
            By by_54 = By.cssSelector("li.web-checkin:nth-of-type(5) > a.spiceFare");
            safeClickCandidates(Arrays.asList(By.xpath("//a[normalize-space()='Check-In']"), By.cssSelector("li.web-checkin:nth-of-type(5) > a.spiceFare")), true, "click_54");
        } catch (Exception | AssertionError _t) {
            captureFailureScreenshot("RecordedFlowOnRahulshettyacademyCom20261231T19114510ff3f1eTest");
            throw _t;
        }
    }
}
