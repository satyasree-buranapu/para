package com.parabank.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class RegisterPage {
    private final Page register;
    private final Locator firstname;
    private final Locator lastname;
    private final Locator address;
    private final Locator city;
    private final Locator state;
    private final Locator zipCode;
    private final Locator phone;
    private final Locator sSN;
    private final Locator username;
    private final Locator password;
    private final Locator confirmPassword;
    private final Locator registerbutton;

    public RegisterPage(Page register) {
        this.register = register;
        this.firstname=register.locator("//input[@id='customer.firstName']");
        this.lastname=register.locator("//input[@id='customer.lastName']");
        this.address=register.locator("//input[@id='customer.address.street']");
        this.city=register.locator("//input[@id='customer.address.city']");
        this.state=register.locator("//input[@id='customer.address.state']");
        this.zipCode=register.locator("//input[@id='customer.address.zipCode']");
        this.phone=register.locator("//input[@id='customer.phoneNumber']");
        this.sSN=register.locator("//input[@id='customer.ssn']");
        this.username=register.locator("//input[@id='customer.username']");
        this.password=register.locator("//input[@id='customer.password']");
        this.confirmPassword=register.locator("//input[@id='repeatedPassword']");
        this.registerbutton=register.locator("//input[@class='button' and @value='Register']");

    }
    public void register(String firstname,String lastname,String address,
                         String city,String state,String zipCode,String phone,
                         String sSN,String username,String password, String confirmPassword){

        this.firstname.fill(firstname);
        this.lastname.fill(lastname);
        this.address.fill(address);
        this.city.fill(city);
        this.state.fill(state);
        this.zipCode.fill(zipCode);
        this.phone.fill(phone);
        this.sSN.fill(sSN);
        this.username.fill(username);
        this.password.fill(password);
        this.confirmPassword.fill(confirmPassword);

    }
    public void Registerbutton(){
        this.registerbutton.click();
    }
}
