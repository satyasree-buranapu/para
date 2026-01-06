package com.parabank;


import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.parabank.page.AboutUsPage;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AboutUsTest {
    Playwright playwright = null;
    Browser browser = null;
    private String url;

    @Parameters({"AboutUsURL"})
    @BeforeClass
    public void aboutus(String url) {
        this.url = url;
        playwright=Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    }

    @Test
    public void Test() {
        Page page = browser.newPage();
        page.navigate(this.url);
        page.url();
        AboutUsPage AboutUs = new AboutUsPage(page);
        AboutUs.aboutUs();
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("snip/" + AboutUs + ".png")));
       // assertThat(page).hasURL("https://parabank.parasoft.com/parabank/about.htm");
    }

    @AfterClass
    public void aboutUsTest() {
        playwright.close();
    }
}