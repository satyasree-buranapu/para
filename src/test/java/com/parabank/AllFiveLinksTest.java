package com.parabank;



import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class AllFiveLinksTest {
    Playwright playwright=null;
    Browser browser=null;
    private String url;

    @Parameters(value = {"servicesURL","ProductsURL","locationsURL","AdminPageURL"})
    @BeforeClass
    public void servicesTest(String servicesurl,String productsurl,String locationsurl,String adminpageurl){
        this.url=url;
        playwright=Playwright.create();
        browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    }
    @Test
    public void productsTest(){
        Page page= browser.newPage();
        page.navigate(this.url);
        page.url();
        AllFiveLinksTest allFiveLinksTest=new AllFiveLinksTest();
        AllFiveLinksTest allFiveLinksTest1;
    }
    @Test
    public  void locationsTest(){
        Page page= browser.newPage();
        page.navigate(this.url);
        page.url();
        AllFiveLinksTest allFiveLinksTest=new AllFiveLinksTest();
        AllFiveLinksTest allFiveLinksTest2;
    }
    @Test
    public void adminPageTest(){
        Page page= browser.newPage();
        page.navigate(this.url);
        page.url();
        AllFiveLinksTest allFiveLinksTest=new AllFiveLinksTest();
        AllFiveLinksTest allFiveLinksTest3;
    }
    @Test
    public void Test4(){
        Page page= browser.newPage();
        page.navigate(this.url);
        page.url();
        AllFiveLinksTest allFiveLinksTest=new AllFiveLinksTest();
        AllFiveLinksTest allFiveLinksTest4;
    }
    @Test
    public void  Test5(){
        Page page= browser.newPage();
        page.navigate(this.url);
        page.url();
        AllFiveLinksTest allFiveLinksTest=new AllFiveLinksTest();
        AllFiveLinksTest allFiveLinksTest5;
    }
    @AfterClass
    public void AllFiveLinksTest(){
        playwright.close();
    }
}
