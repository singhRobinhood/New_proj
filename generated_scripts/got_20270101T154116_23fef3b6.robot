*** Settings ***
Library    SeleniumLibrary
Suite Setup    Open Browser Headless    ${BASE_URL}
Suite Teardown    Close All Browsers
Test Teardown    Run Keyword If Test Failed    Capture Page Screenshot

*** Variables ***
${BROWSER}    Chrome
${BASE_URL}    https://rahulshettyacademy.com/seleniumPractise/#/
${ACTIONABILITY_PROBE_JS}    const el = arguments[0], mode = String(arguments[1] || 'click').toLowerCase();const desc = (n) => { if (!n || !n.tagName) return ''; let s = String(n.tagName).toLowerCase(); if (n.id) s += '#' + String(n.id).slice(0, 60); if (n.classList && n.classList.length) { const cls = Array.from(n.classList).slice(0, 2).map((c) => String(c).slice(0, 40)).join('.'); if (cls) s += '.' + cls; } return s;};if (!el || !el.isConnected) return {ok: false, reason: 'NOT_ATTACHED', blocker: '', detail: 'Element is not connected to DOM'};const cs = window.getComputedStyle(el);const r = el.getBoundingClientRect();if (!cs || cs.display === 'none' || cs.visibility === 'hidden' || cs.visibility === 'collapse' || r.width <= 0 || r.height <= 0 || (el.getClientRects && el.getClientRects().length === 0)) { return {ok: false, reason: 'NOT_VISIBLE', blocker: desc(el), detail: 'Element is hidden or has zero bounding box'};}let cur = el;while (cur && cur.nodeType === 1) { if (cur.inert === true || (cur.hasAttribute && cur.hasAttribute('inert'))) { return {ok: false, reason: 'INERT', blocker: desc(cur), detail: 'Element is inside inert region: ' + desc(cur)}; } cur = cur.parentElement;}if (el.disabled === true) { return {ok: false, reason: 'DISABLED', blocker: desc(el), detail: 'Element is disabled'};}cur = el;while (cur && cur.nodeType === 1) { if (cur.getAttribute && String(cur.getAttribute('aria-disabled') || '').toLowerCase() === 'true') { return {ok: false, reason: 'DISABLED', blocker: desc(cur), detail: 'Element or ancestor has aria-disabled=true: ' + desc(cur)}; } cur = cur.parentElement;}const tag = String(el.tagName || '').toLowerCase();if (tag === 'button' || tag === 'input' || tag === 'select' || tag === 'textarea' || tag === 'fieldset') { let fs = el.parentElement; while (fs && fs.nodeType === 1) { if (String(fs.tagName || '').toLowerCase() === 'fieldset' && fs.disabled === true) { let firstLegend = null; for (let i = 0; i < fs.children.length; i++) { if (String(fs.children[i].tagName || '').toLowerCase() === 'legend') { firstLegend = fs.children[i]; break; } } if (!firstLegend || !firstLegend.contains(el)) { return {ok: false, reason: 'DISABLED', blocker: desc(fs), detail: 'Element is inside disabled fieldset: ' + desc(fs)}; } } fs = fs.parentElement; }}if (mode === 'fill') { if (el.readOnly === true || (el.hasAttribute && el.hasAttribute('readonly')) || (el.getAttribute && String(el.getAttribute('aria-readonly') || '').toLowerCase() === 'true')) { return {ok: false, reason: 'NOT_EDITABLE', blocker: desc(el), detail: 'Element is readonly or aria-readonly=true'}; } const nonText = {button:1,submit:1,reset:1,checkbox:1,radio:1,file:1,image:1,hidden:1,range:1,color:1}; const inpType = String(el.getAttribute ? (el.getAttribute('type') || 'text') : 'text').toLowerCase(); const isEdit = (tag === 'textarea') || (el.isContentEditable === true) || (tag === 'input' && !nonText[inpType]); if (!isEdit) { return {ok: false, reason: 'NOT_EDITABLE', blocker: desc(el), detail: 'Element is not editable: ' + desc(el)}; }}if (mode === 'click' || mode === 'hover') { if (cs.pointerEvents === 'none') { return {ok: false, reason: 'OBSCURED', blocker: desc(el), detail: 'Element has pointer-events: none'}; } const vw = window.innerWidth || document.documentElement.clientWidth || 0; const vh = window.innerHeight || document.documentElement.clientHeight || 0; const left = Math.max(0, r.left), right = Math.min(vw, r.right); const top = Math.max(0, r.top), bottom = Math.min(vh, r.bottom); if (right <= left || bottom <= top) { return {ok: false, reason: 'OFFSCREEN', blocker: desc(el), detail: 'Element is outside visible viewport'}; } const cx = left + (right - left) / 2; const cy = top + (bottom - top) / 2; const root = (el.getRootNode && el.getRootNode().elementFromPoint) ? el.getRootNode() : document; const hit = root.elementFromPoint(cx, cy); if (!hit) { return {ok: false, reason: 'OFFSCREEN', blocker: desc(el), detail: 'No element at action point'}; } if (hit !== el && !el.contains(hit)) { return {ok: false, reason: 'OBSCURED', blocker: desc(hit), detail: 'Action point intercepted by ' + desc(hit)}; }}return {ok: true, reason: 'OK', blocker: '', detail: ''};

*** Test Cases ***
Scenario Flow got_20270101T154116_23fef3b6
    ${loc_1}=    Smart Locate Unique    xpath=//button[normalize-space()='ADD TO CART']    css=div.product:nth-of-type(1) > div.product-action:nth-of-type(3) > button
    Smart Click    ${loc_1}    step_1_click
    ${loc_2}=    Smart Locate Unique    xpath=//button[normalize-space()='ADD TO CART']    css=div.product:nth-of-type(2) > div.product-action:nth-of-type(3) > button
    Smart Click    ${loc_2}    step_2_click
    ${loc_3}=    Smart Locate Unique    xpath=//button[normalize-space()='ADD TO CART']    css=div.product:nth-of-type(3) > div.product-action:nth-of-type(3) > button
    Smart Click    ${loc_3}    step_3_click
    Wait Until Keyword Succeeds    15s    250ms    _Double Click When Ready    css=div.product:nth-of-type(3) > div.stepper-input:nth-of-type(2) > a.increment:nth-of-type(2)    step_4_double_click
    ${loc_5}=    Smart Locate Unique    xpath=//button[normalize-space()='ADD TO CART']    css=div.product:nth-of-type(4) > div.product-action:nth-of-type(3) > button
    Smart Click    ${loc_5}    step_5_click
    Smart Input Text    css=input[placeholder="Search for Vegetables and Fruits"]    onion    step_6_input
    ${loc_7}=    Smart Locate Unique    xpath=//a[normalize-space()='+']    css=a.increment:nth-of-type(2)
    Smart Click    ${loc_7}    step_7_click
    ${loc_8}=    Smart Locate Unique    xpath=//button[normalize-space()='ADD TO CART']    css=div.product-action:nth-of-type(3) > button
    Smart Click    ${loc_8}    step_8_click
    Smart Click    css=button.search-button    step_9_click
    ${loc_10}=    Smart Locate Unique    xpath=//a[normalize-space()='5']    css=a.cart-icon:nth-of-type(4)
    Smart Click    ${loc_10}    step_10_click
    # TODO: recorder warning: ambiguous_pw_locator
    Wait Until Keyword Succeeds    15s    250ms    _Double Click When Ready    css=div.cart-preview.active:nth-of-type(2) > div:nth-of-type(1) > div:nth-of-type(1) > ul.cart-items > li.cart-item.fadeIn-leave:nth-of-type(1) > a.product-remove    step_11_double_click
    ${loc_12}=    Smart Locate Unique    xpath=//button[normalize-space()='PROCEED TO CHECKOUT']    css=div.action-block:nth-of-type(2) > button
    Smart Click    ${loc_12}    step_12_click
    Smart Input Text    css=input[placeholder="Enter promo code"]    rsds    step_13_input
    ${loc_14}=    Smart Locate Unique    xpath=//button[normalize-space()='Apply']    css=button.promoBtn
    Smart Click    ${loc_14}    step_14_click
    Wait Until Element Is Visible    css=span.promoInfo    15s
    ${loc_16}=    Smart Locate Unique    xpath=//button[normalize-space()='Place Order']    css=div.products > div > button
    Smart Click    ${loc_16}    step_16_click
    Smart Select By Label    css=select    Algeria    step_17_select
    Wait Until Keyword Succeeds    15s    250ms    _Check When Ready    css=input.chkAgree    step_18_check
    ${loc_19}=    Smart Locate Unique    xpath=//button[normalize-space()='Proceed']    css=button
    Smart Click    ${loc_19}    step_19_click
    Wait Until Element Is Visible    css=div.wrapperTwo    15s
    ${loc_21}=    Smart Locate Unique    xpath=//a[normalize-space()='Home']    css=span > a
    Smart Click    ${loc_21}    step_21_click
    ${loc_22}=    Smart Locate Unique    xpath=//a[normalize-space()='Flight Booking']    css=a[href="https://rahulshettyacademy.com/dropdownsPractise/"]    css=a.cart-header-navlink:nth-of-type(3)
    Smart Click    ${loc_22}    step_22_click
    @{__handles}=    Get Window Handles
    ${__target_handle}=    Evaluate    $__handles[1] if len($__handles) > 1 else $__handles[-1]
    Wait Until Keyword Succeeds    15s    250ms    Switch Window    ${__target_handle}
    Run Keyword And Ignore Error    Wait For Page Ready
    Wait Until Keyword Succeeds    15s    250ms    _Check When Ready    css=input[name="ctl00$mainContent$rbtnl_Trip"][value="OneWay"]    step_24_check
    Wait Until Keyword Succeeds    15s    250ms    _Check When Ready    css=input[name="ctl00$mainContent$rbtnl_Trip"][value="TripPlanner"]    step_25_check
    ${loc_26}=    Smart Locate Unique    css=#MultiCityModelAlert    xpath=//a[normalize-space()='Ok']
    Smart Click    ${loc_26}    step_26_click
    Smart Click    css=input[name="ctl00_mainContent_ddl_originStation1_CTXT"]    step_27_click
    ${loc_28}=    Smart Locate Unique    xpath=//a[normalize-space()='Amritsar (ATQ)']    css=#dropdownGroup1 > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(3) > a
    Smart Click    ${loc_28}    step_28_click
    ${loc_29}=    Smart Locate Unique    xpath=//a[normalize-space()='Bengaluru (BLR)']    css=#glsctl00_mainContent_ddl_destinationStation1_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(3) > a
    Smart Click    ${loc_29}    step_29_click
    Smart Click    css=input[name="ctl00_mainContent_ddl_originStation2_CTXT"]    step_30_click
    ${loc_31}=    Smart Locate Unique    xpath=//a[normalize-space()='Bagdogra (IXB)']    css=#glsctl00_mainContent_ddl_originStation2_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(4) > a
    Smart Click    ${loc_31}    step_31_click
    ${loc_32}=    Smart Locate Unique    xpath=//a[normalize-space()='Bengaluru (BLR)']    css=#glsctl00_mainContent_ddl_destinationStation2_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(3) > a
    Smart Click    ${loc_32}    step_32_click
    Smart Click    css=input[name="ctl00_mainContent_ddl_originStation3_CTXT"]    step_33_click
    ${loc_34}=    Smart Locate Unique    xpath=//a[normalize-space()='Amritsar (ATQ)']    css=#glsctl00_mainContent_ddl_originStation3_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(3) > a
    Smart Click    ${loc_34}    step_34_click
    ${loc_35}=    Smart Locate Unique    xpath=//a[normalize-space()='Bengaluru (BLR)']    css=#glsctl00_mainContent_ddl_destinationStation3_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(3) > a
    Smart Click    ${loc_35}    step_35_click
    ${loc_36}=    Smart Locate Unique    css=#divpaxinfo    xpath=//div[@id='divpaxinfo']
    Smart Click    ${loc_36}    step_36_click
    ${loc_37}=    Smart Locate Unique    css=#hrefIncChd    xpath=//span[normalize-space()='+']
    Smart Click    ${loc_37}    step_37_click
    ${loc_38}=    Smart Locate Unique    css=#hrefIncChd    xpath=//span[normalize-space()='+']
    Smart Click    ${loc_38}    step_38_click
    ${loc_39}=    Smart Locate Unique    css=#hrefIncInf    xpath=//span[normalize-space()='+']
    Smart Click    ${loc_39}    step_39_click
    ${loc_40}=    Smart Locate Unique    css=#hrefIncInf    xpath=//span[normalize-space()='+']
    Smart Click    ${loc_40}    step_40_click
    ${loc_41}=    Smart Locate Unique    css=#btnclosepaxoption    xpath=//input[@id='btnclosepaxoption']
    Smart Click    ${loc_41}    step_41_click
    Smart Select By Label    css=#ctl00_mainContent_DropDownListCurrency    USD    step_42_select
    ${loc_43}=    Smart Locate Unique    css=#btnAddMore1    xpath=//input[@id='btnAddMore1']
    Smart Click    ${loc_43}    step_43_click
    ${loc_44}=    Smart Locate Unique    css=#btnRemove2    xpath=//input[@id='btnRemove2']
    Smart Click    ${loc_44}    step_44_click
    ${loc_45}=    Smart Locate Unique    css=#ctl00_mainContent_btn_FindFlights    css=input[name="ctl00$mainContent$btn_FindFlights"]    xpath=//input[@id='ctl00_mainContent_btn_FindFlights']
    Smart Click    ${loc_45}    step_45_click
    Smart Click    css=input[name="ctl00_mainContent_ddl_destinationStation1_CTXT"]    step_46_click
    ${loc_47}=    Smart Locate Unique    xpath=//a[normalize-space()='Chennai (MAA)']    css=#glsctl00_mainContent_ddl_destinationStation1_CTNR > table > tbody > tr:nth-of-type(2) > td.mapbg:nth-of-type(2) > div.search_options_menucontent:nth-of-type(3) > div:nth-of-type(1) > div.dropdownDiv > ul:nth-of-type(1) > li:nth-of-type(4) > a
    Smart Click    ${loc_47}    step_47_click
    ${loc_49}=    Smart Locate Unique    css=#ctl00_mainContent_btn_FindFlights    css=input[name="ctl00$mainContent$btn_FindFlights"]    xpath=//input[@id='ctl00_mainContent_btn_FindFlights']
    Smart Click    ${loc_49}    step_49_click
    Handle Alert    action=ACCEPT    timeout=15s
    ${loc_51}=    Smart Locate Unique    css=#ctl00_mainContent_btn_FindFlights    css=input[name="ctl00$mainContent$btn_FindFlights"]    xpath=//input[@id='ctl00_mainContent_btn_FindFlights']
    Smart Click    ${loc_51}    step_51_click
    Handle Alert    action=ACCEPT    timeout=15s
    Wait Until Keyword Succeeds    15s    250ms    _Check When Ready    css=#ctl00_mainContent_chk_IndArm    step_52_check
    ${loc_54}=    Smart Locate Unique    css=#ctl00_mainContent_btn_FindFlights    css=input[name="ctl00$mainContent$btn_FindFlights"]    xpath=//input[@id='ctl00_mainContent_btn_FindFlights']
    Smart Click    ${loc_54}    step_54_click
    Handle Alert    action=ACCEPT    timeout=15s

*** Keywords ***
Open Browser Headless
    [Arguments]    ${url}
    ${options}=    Evaluate    selenium.webdriver.ChromeOptions()    modules=selenium.webdriver
    Call Method    ${options}    add_argument    --headless\=new
    Call Method    ${options}    add_argument    --no-sandbox
    Call Method    ${options}    add_argument    --disable-dev-shm-usage
    Call Method    ${options}    add_argument    --window-size\=1366,900
    ${tempdir}=    Evaluate    tempfile.mkdtemp()    modules=tempfile
    ${profile_arg}=    Catenate    SEPARATOR=    --user-data-dir=    ${tempdir}
    Call Method    ${options}    add_argument    ${profile_arg}
    Create WebDriver    ${BROWSER}    options=${options}
    Set Selenium Timeout    15s
    Go To    ${url}
    Run Keyword And Ignore Error    Wait For Page Ready

Wait For Page Ready
    Wait Until Keyword Succeeds    15s    250ms    _Page Ready Complete

_Page Ready Complete
    ${ready}=    Execute Javascript    return document.readyState
    Should Be Equal    ${ready}    complete

Smart Locate Unique
    [Arguments]    @{candidates}
    ${pool}=    Create List    @{candidates}
    RETURN    ${pool}

_Resolve Unique Actionable
    [Arguments]    ${locator_or_list}    ${mode}=click    ${scroll}=${True}    ${step_name}=${EMPTY}
    ${is_list}=    Evaluate    isinstance($locator_or_list, list)
    IF    ${is_list}
        ${candidates}=    Set Variable    ${locator_or_list}
    ELSE
        ${candidates}=    Create List    ${locator_or_list}
    END
    ${ambiguous}=    Set Variable    ${EMPTY}
    ${saw_single}=    Set Variable    ${False}
    ${last_reason}=    Set Variable    NOT_ATTACHED
    ${last_blocker}=    Set Variable    none
    ${last_detail}=    Set Variable    Element not found
    ${idx}=    Set Variable    ${0}
    FOR    ${cand}    IN    @{candidates}
        ${count}=    Get Element Count    ${cand}
        IF    ${count} == 1
            ${saw_single}=    Set Variable    ${True}
            ${el}=    Get WebElement    ${cand}
            IF    ${scroll}
                Execute Javascript    arguments[0].scrollIntoView({block:'center', inline:'nearest'});    ARGUMENTS    ${el}
            END
            ${probe}=    Execute Javascript    ${ACTIONABILITY_PROBE_JS}    ARGUMENTS    ${el}    ${mode}
            IF    ${probe}[ok]
                IF    ${idx} > 0
                    ${heal_json}=    Evaluate    json.dumps({"schemaVersion": 1, "tier": 1, "mode": "static_fallback", "status": "HEALED_PASS", "score": 1.0, "margin": 1.0, "adjointPassed": True, "framework": "robot", "originalLocator": str($candidates[0])[:512], "proposedLocator": str($cand), "step": str($step_name), "fallbackIndex": int($idx)})    modules=json
                    Log    [HEAL_EVENT] ${heal_json}
                END
                RETURN    ${cand}
            ELSE
                ${last_reason}=    Set Variable    ${probe}[reason]
                ${last_blocker}=    Set Variable    ${probe}[blocker]
                ${last_detail}=    Set Variable    ${probe}[detail]
            END
        ELSE IF    ${count} > 1
            ${ambiguous}=    Set Variable    ${ambiguous} ${cand}(count=${count})
        END
        ${idx}=    Evaluate    ${idx} + 1
    END
    IF    not ${saw_single} and '${ambiguous}' != ''
        Fail    AMBIGUOUS_ELEMENT: Multiple elements matched candidates:${ambiguous}
    END
    Fail    SMART_WAIT_NOT_READY [${last_reason}] locators=${candidates} blocker=${last_blocker} detail=${last_detail}

Smart Click
    [Arguments]    ${locator}    ${step_name}=${EMPTY}
    Wait Until Keyword Succeeds    15s    250ms    _Click When Ready    ${locator}    ${step_name}

_Click When Ready
    [Arguments]    ${locator}    ${step_name}=${EMPTY}
    ${resolved}=    _Resolve Unique Actionable    ${locator}    click    ${True}    ${step_name}
    Click Element    ${resolved}

Smart Click No Scroll
    [Arguments]    ${locator}    ${step_name}=${EMPTY}
    Wait Until Keyword Succeeds    15s    250ms    _Click No Scroll When Ready    ${locator}    ${step_name}

_Click No Scroll When Ready
    [Arguments]    ${locator}    ${step_name}=${EMPTY}
    ${resolved}=    _Resolve Unique Actionable    ${locator}    click    ${False}    ${step_name}
    Click Element    ${resolved}

Smart Input Text
    [Arguments]    ${locator}    ${text}    ${step_name}=${EMPTY}
    Wait Until Keyword Succeeds    15s    250ms    _Input Text When Ready    ${locator}    ${text}    ${step_name}

_Input Text When Ready
    [Arguments]    ${locator}    ${text}    ${step_name}=${EMPTY}
    ${resolved}=    _Resolve Unique Actionable    ${locator}    fill    ${True}    ${step_name}
    Input Text    ${resolved}    ${text}

Smart Input Password
    [Arguments]    ${locator}    ${secret}    ${step_name}=${EMPTY}
    Wait Until Keyword Succeeds    15s    250ms    _Input Password When Ready    ${locator}    ${secret}    ${step_name}

_Input Password When Ready
    [Arguments]    ${locator}    ${secret}    ${step_name}=${EMPTY}
    ${resolved}=    _Resolve Unique Actionable    ${locator}    fill    ${True}    ${step_name}
    Input Password    ${resolved}    ${secret}

Smart Select By Label
    [Arguments]    ${locator}    ${label}    ${step_name}=${EMPTY}
    Wait Until Keyword Succeeds    15s    250ms    _Select By Label When Ready    ${locator}    ${label}    ${step_name}

_Select By Label When Ready
    [Arguments]    ${locator}    ${label}    ${step_name}=${EMPTY}
    ${resolved}=    _Resolve Unique Actionable    ${locator}    select    ${True}    ${step_name}
    Select From List By Label    ${resolved}    ${label}

_Double Click When Ready
    [Arguments]    ${locator}    ${step_name}=${EMPTY}
    ${resolved}=    _Resolve Unique Actionable    ${locator}    click    ${True}    ${step_name}
    Double Click Element    ${resolved}

_Right Click When Ready
    [Arguments]    ${locator}    ${step_name}=${EMPTY}
    ${resolved}=    _Resolve Unique Actionable    ${locator}    click    ${True}    ${step_name}
    Open Context Menu    ${resolved}

_Hover When Ready
    [Arguments]    ${locator}    ${step_name}=${EMPTY}
    ${resolved}=    _Resolve Unique Actionable    ${locator}    hover    ${True}    ${step_name}
    Mouse Over    ${resolved}

_Check When Ready
    [Arguments]    ${locator}    ${step_name}=${EMPTY}
    ${resolved}=    _Resolve Unique Actionable    ${locator}    click    ${True}    ${step_name}
    ${el}=    Get WebElement    ${resolved}
    ${is_checked}=    Execute Javascript    return !!(arguments[0].checked || arguments[0].getAttribute('aria-checked') === 'true');    ARGUMENTS    ${el}
    IF    not ${is_checked}
        Click Element    ${resolved}
    END

_Uncheck When Ready
    [Arguments]    ${locator}    ${step_name}=${EMPTY}
    ${resolved}=    _Resolve Unique Actionable    ${locator}    click    ${True}    ${step_name}
    ${el}=    Get WebElement    ${resolved}
    ${is_checked}=    Execute Javascript    return !!(arguments[0].checked || arguments[0].getAttribute('aria-checked') === 'true');    ARGUMENTS    ${el}
    IF    ${is_checked}
        Click Element    ${resolved}
    END

_Control Should Be Checked
    [Arguments]    ${locator}
    ${el}=    Get WebElement    ${locator}
    ${is_checked}=    Execute Javascript    return !!(arguments[0].checked || arguments[0].getAttribute('aria-checked') === 'true');    ARGUMENTS    ${el}
    Should Be True    ${is_checked}    Expected control to be checked/selected: ${locator}

_Control Should Not Be Checked
    [Arguments]    ${locator}
    ${el}=    Get WebElement    ${locator}
    ${is_checked}=    Execute Javascript    return !!(arguments[0].checked || arguments[0].getAttribute('aria-checked') === 'true');    ARGUMENTS    ${el}
    Should Not Be True    ${is_checked}    Expected control to be unchecked: ${locator}

_Press Key When Ready
    [Arguments]    ${locator}    ${key}    ${step_name}=${EMPTY}
    ${resolved}=    _Resolve Unique Actionable    ${locator}    key    ${True}    ${step_name}
    Press Keys    ${resolved}    ${key}

Click Optional Banner
    [Arguments]    ${locator}
    ${visible}=    Run Keyword And Return Status    Wait Until Element Is Visible    ${locator}    3s
    IF    ${visible}
        Click Element    ${locator}
    END

_Element Count Should Be
    [Arguments]    ${locator}    ${expected}
    ${count}=    Get Element Count    ${locator}
    Should Be Equal As Integers    ${count}    ${expected}
