package com.parabank;

import com.beust.jcommander.Parameter;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.parabank.provider.UserProvider;
import com.parabank.page.Register;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class RegisterTest {
    Playwright playwright=null;
    Browser browser=null;
    private String url;
    @Parameters({"registerURL"})
    @BeforeClass
    public void registertest(String url){
        this.url=url;
        playwright=Playwright.create();
        browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    }

    @Test(dataProvider = "getCSV",dataProviderClass = UserProvider.class)
    public void Test1(String firstname,String lastname,String address,
                      String city,String state,String zipCode,String phone,
                      String sSN,String username,String password, String confirmPassword){
        Page page=browser.newPage();
        page.navigate(this.url);
        Register register=new Register(page);
//        register.register("Satya","sree","234567","Knr",
//                "TG","243567","187429042387","25436",
//                "Satya","Satya@123","Satya@123");
        register.register(firstname,lastname,address,city,
                state,zipCode,phone,sSN,username,password,confirmPassword);

        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("snip/"+firstname+".png")));

        register.Registerbutton();
        assertThat(page.locator("//h1")).containsText("Welcome "+username);
        assertThat(page.locator("//div[@id='rightPanel']/p"))
                .containsText("Your account was created successfully. You are now logged in.");

    }
    @AfterClass
    public void registertest1(){
         playwright.close();
    }
}
