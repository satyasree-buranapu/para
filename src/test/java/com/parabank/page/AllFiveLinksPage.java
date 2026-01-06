package com.parabank.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class AllFiveLinksPage {
    private final Page servicesTest;
    private  final Locator servicesTestLink;

    public AllFiveLinksPage(Page servicesTest){
        this.servicesTest=servicesTest;
        this.servicesTestLink=servicesTest.locator("//ul[@class='leftmenu']/li[3]/a");

    }
}
