*** Settings ***
Library    SeleniumLibrary
Suite Setup    Open Browser Headless    ${BASE_URL}
Suite Teardown    Close All Browsers
Test Teardown    Run Keyword If Test Failed    Capture Page Screenshot

*** Variables ***
${BROWSER}    Chrome
${BASE_URL}    https://rahulshettyacademy.com/AutomationPractice/

*** Test Cases ***
Scenario Flow recorded_flow_on_rahulshettyacademy_com_20261226T195355_436d7637
    Wait Until Keyword Succeeds    15s    250ms    _Check When Ready    css=input[name="radioButton"][value="radio1"]
    Smart Input Text    css=#autocomplete    indi
    Smart Click    css=li.ui-menu-item:nth-of-type(2)
    Smart Select By Label    css=#dropdown-class-example    Option2
    Wait Until Keyword Succeeds    15s    250ms    _Check When Ready    css=#checkBoxOption1
    Wait Until Keyword Succeeds    15s    250ms    _Check When Ready    css=#checkBoxOption3
    Smart Click    css=#openwindow
    Wait Until Keyword Succeeds    15s    250ms    Switch Window    NEW
    Run Keyword And Ignore Error    Wait For Page Ready
    Wait Until Location Contains    https://www.qaclickacademy.com/    15s
    Wait Until Keyword Succeeds    15s    250ms    Switch Window    MAIN
    Run Keyword And Ignore Error    Wait For Page Ready
    Smart Click    css=#opentab
    Wait Until Keyword Succeeds    15s    250ms    Switch Window    NEW
    Run Keyword And Ignore Error    Wait For Page Ready
    Wait Until Location Contains    https://www.qaclickacademy.com/    15s
    Wait Until Keyword Succeeds    15s    250ms    Switch Window    MAIN
    Run Keyword And Ignore Error    Wait For Page Ready
    Smart Input Text    css=#name    akshay
    Smart Click    css=#confirmbtn
    Handle Alert    action=ACCEPT    timeout=15s
    Smart Click    css=#hide-textbox
    Smart Click    css=#show-textbox
    Smart Input Text    css=#displayed-text    test
    Smart Click    css=#hide-textbox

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

Smart Click
    [Arguments]    ${locator}
    Wait Until Keyword Succeeds    15s    250ms    _Click When Ready    ${locator}

_Click When Ready
    [Arguments]    ${locator}
    Wait Until Element Is Visible    ${locator}    2s
    Element Should Be Enabled    ${locator}
    Scroll Element Into View    ${locator}
    Click Element    ${locator}

Smart Input Text
    [Arguments]    ${locator}    ${text}
    Wait Until Keyword Succeeds    15s    250ms    _Input Text When Ready    ${locator}    ${text}

_Input Text When Ready
    [Arguments]    ${locator}    ${text}
    Wait Until Element Is Visible    ${locator}    2s
    Element Should Be Enabled    ${locator}
    Scroll Element Into View    ${locator}
    Input Text    ${locator}    ${text}

Smart Input Password
    [Arguments]    ${locator}    ${secret}
    Wait Until Keyword Succeeds    15s    250ms    _Input Password When Ready    ${locator}    ${secret}

_Input Password When Ready
    [Arguments]    ${locator}    ${secret}
    Wait Until Element Is Visible    ${locator}    2s
    Element Should Be Enabled    ${locator}
    Scroll Element Into View    ${locator}
    Input Password    ${locator}    ${secret}

Smart Select By Label
    [Arguments]    ${locator}    ${label}
    Wait Until Keyword Succeeds    15s    250ms    _Select By Label When Ready    ${locator}    ${label}

_Select By Label When Ready
    [Arguments]    ${locator}    ${label}
    Wait Until Element Is Visible    ${locator}    2s
    Element Should Be Enabled    ${locator}
    Scroll Element Into View    ${locator}
    Select From List By Label    ${locator}    ${label}

_Double Click When Ready
    [Arguments]    ${locator}
    Wait Until Element Is Visible    ${locator}    2s
    Element Should Be Enabled    ${locator}
    Scroll Element Into View    ${locator}
    Double Click Element    ${locator}

_Right Click When Ready
    [Arguments]    ${locator}
    Wait Until Element Is Visible    ${locator}    2s
    Element Should Be Enabled    ${locator}
    Scroll Element Into View    ${locator}
    Open Context Menu    ${locator}

_Hover When Ready
    [Arguments]    ${locator}
    Wait Until Element Is Visible    ${locator}    2s
    Scroll Element Into View    ${locator}
    Mouse Over    ${locator}

_Check When Ready
    [Arguments]    ${locator}
    Wait Until Element Is Visible    ${locator}    2s
    Element Should Be Enabled    ${locator}
    Scroll Element Into View    ${locator}
    ${el}=    Get WebElement    ${locator}
    ${is_checked}=    Execute Javascript    return !!(arguments[0].checked || arguments[0].getAttribute('aria-checked') === 'true');    ARGUMENTS    ${el}
    IF    not ${is_checked}
        Click Element    ${locator}
    END

_Uncheck When Ready
    [Arguments]    ${locator}
    Wait Until Element Is Visible    ${locator}    2s
    Element Should Be Enabled    ${locator}
    Scroll Element Into View    ${locator}
    ${el}=    Get WebElement    ${locator}
    ${is_checked}=    Execute Javascript    return !!(arguments[0].checked || arguments[0].getAttribute('aria-checked') === 'true');    ARGUMENTS    ${el}
    IF    ${is_checked}
        Click Element    ${locator}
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
    [Arguments]    ${locator}    ${key}
    Wait Until Element Is Visible    ${locator}    2s
    Element Should Be Enabled    ${locator}
    Scroll Element Into View    ${locator}
    Press Keys    ${locator}    ${key}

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
