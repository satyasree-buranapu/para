package org.example;

//import com.microsoft.playwright.Browser;
//import com.microsoft.playwright.BrowserType;
//import com.microsoft.playwright.Page;
//import com.microsoft.playwright.Playwright;
//import org.example.page.Register;
//
//public class Main {
//    public static void main(String[] args) throws InterruptedException {
//        Playwright playwright=Playwright.create();
//        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
//        Page page=browser.newPage();
//        page.navigate("https://parabank.parasoft.com/parabank/register.htm");
//        Register register=new Register(page);
//        register.register("Satya","sree","234567","Knr",
//        "TG","243567","187429042387","25436",
//                "Satya","Satya@123","Satya@123");
//        Thread.sleep(3000);
//         register.Registerbutton();
//         playwright.close();
//
//    }
//}