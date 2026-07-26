package com.cognizant.dn5.strategy;

public class ShoppingCart {
    private int amount = 0;

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public boolean pay(PaymentStrategy paymentMethod) {
        return paymentMethod.pay(amount);
    }
}
