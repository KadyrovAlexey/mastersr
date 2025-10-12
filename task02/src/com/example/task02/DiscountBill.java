package com.example.task02;

public class DiscountBill extends Bill {
    private final double discountPercent;

    public DiscountBill(double discountPercent) {
        this.discountPercent = discountPercent;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public long getDiscountAmount() {
        long originalPrice = super.getPrice();
        return (long) (originalPrice * discountPercent / 100);
    }

    @Override
    public long getPrice() {
        long originalPrice = super.getPrice();
        long discount = getDiscountAmount();
        return originalPrice - discount;
    }
}
