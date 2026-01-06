package com.parabank.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage {
    private Page login;
    private Locator username;
    private Locator password;
    private Locator loginbutton;

    public LoginPage(Page login){
        this.login=login;
        this.username=login.locator("//input[@name='username']");
        this.password=login.locator("//input[@name='password']");
        this.loginbutton=login.locator("//input[@class='button']");
    }
    public void login(String username,String password){
        this.username.fill(username);
        this.password.fill(password);
    }
    public void loginbutton(){
        this.loginbutton.click();
    }
}
