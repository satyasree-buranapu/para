package com.parabank.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class AboutUsPage {
    private final Page aboutUs;
    private final Locator AboutUSLink;

    public AboutUsPage(Page aboutUs){
        this.aboutUs=aboutUs;
        this.AboutUSLink=aboutUs.locator("//ul[@class='leftmenu']/li[2]/a");
    }
    public void aboutUs(){
        this.AboutUSLink.click();
    }
}
