
package org.sky.service.model;

import org.sky.service.exception.InvalidSubscriptionException;
import org.sky.service.exception.PromoCodeExpiredException;

import java.util.ArrayList;
import java.util.List;

public abstract class Subscription {

    protected String ownerName;
    protected double baseMonthlyPrice;
    protected String planName;

    private final List<PromoCode> appliedPromos = new ArrayList<>();

    public Subscription(String ownerName, double baseMonthlyPrice, String planName) {

        if (ownerName == null || ownerName.isBlank()) {
            throw new InvalidSubscriptionException("Owner name cannot be empty");
        }

        if (!Double.isFinite(baseMonthlyPrice) || baseMonthlyPrice <= 0) {
            throw new InvalidSubscriptionException("Subscription price must be greater than zero");
        }

        this.ownerName = ownerName;
        this.baseMonthlyPrice = baseMonthlyPrice;
        this.planName = planName;
    }

    public void addPromo(PromoCode promo) {
        if (promo == null) {
            throw new IllegalArgumentException("Promo code cannot be null");
        }

        appliedPromos.add(promo);
    }

    public List<PromoCode> getAppliedPromos() {
        return new ArrayList<>(appliedPromos);
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPlanName() {
        return planName;
    }

    public double getBaseMonthlyPrice() {
        return baseMonthlyPrice;
    }

    public abstract double calculateBillingPrice() throws PromoCodeExpiredException;
}
