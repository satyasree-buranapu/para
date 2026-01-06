package com.parabank;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.parabank.page.LoginPage;
import com.parabank.provider.UserProvider;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest {
    Playwright playwright=null;
    Browser browser=null;
    private String url;
    @Parameters({"loginURL"})
    @BeforeClass
    public void loginTest(String url){
        this.url=url;
        playwright=Playwright.create();
        browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    }
    @Test(dataProvider = "getLogin",dataProviderClass = UserProvider.class,dependsOnGroups = {"register"})
    private void Test1(String username,String password){
        Page page=browser.newPage();
        page.navigate(this.url);
       //Login login =new Login();
        LoginPage loginPage=new LoginPage(page);
       loginPage.login(username,password);

       loginPage.loginbutton();
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("snip/"+username+".png")));
        assertThat(page.locator("//h1"))
                .containsText("The username and password could not be verified.");
        assertThat(page.locator("//div[@id='topPanel']/a[2]/img"));
    }
    @AfterClass
    public void loginTest(){
        playwright.close();
    }
}
