package com.parabank.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage {
    private Page login;
    private Locator username;
    private Locator password;

    public void login(Page login){
        this.login=login;
        this.username=username;
        this.password=password;
    }
    public void login(String username,String password){
        this.username.fill(username);
        this.password.fill(password);
    }
    public void loginbutton(){
        this.login.click(String.valueOf(login));
    }
}
