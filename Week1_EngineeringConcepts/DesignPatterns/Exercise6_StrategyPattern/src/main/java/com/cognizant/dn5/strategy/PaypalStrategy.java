package com.cognizant.dn5.strategy;

public class PaypalStrategy implements PaymentStrategy {
    private String emailId;
    private String password;

    public PaypalStrategy(String email, String pwd) {
        this.emailId = email;
        this.password = pwd;
    }

    @Override
    public boolean pay(int amount) {
        System.out.println(amount + " paid using Paypal.");
        return true;
    }
}
