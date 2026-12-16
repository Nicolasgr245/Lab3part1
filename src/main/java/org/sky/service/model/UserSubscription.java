
package org.sky.service.model;

import org.sky.service.exception.PromoCodeExpiredException;

public class UserSubscription extends Subscription {

    public UserSubscription(String ownerName, double baseMonthlyPrice, String planName) {
        super(ownerName, baseMonthlyPrice, planName);
    }

    @Override
    public double calculateBillingPrice() throws PromoCodeExpiredException {

        double finalPrice = baseMonthlyPrice;

        for (PromoCode promo : getAppliedPromos()) {
            finalPrice = promo.applyDiscount(finalPrice);
        }

        return finalPrice;
    }
}

