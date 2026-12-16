
package org.sky.service.model;

import org.sky.service.exception.InvalidSubscriptionException;
import org.sky.service.exception.PromoCodeExpiredException;

public class CorporateSubscription extends Subscription {

    private final int usersCount;

    public CorporateSubscription(String ownerName, double baseMonthlyPrice,
                                 String planName, int usersCount) {

        super(ownerName, baseMonthlyPrice, planName);

        if (usersCount <= 0) {
            throw new InvalidSubscriptionException("Users count must be greater than zero");
        }

        this.usersCount = usersCount;
    }

    @Override
    public double calculateBillingPrice() throws PromoCodeExpiredException {

        double finalPrice = baseMonthlyPrice * usersCount;

        for (PromoCode promo : getAppliedPromos()) {
            finalPrice = promo.applyDiscount(finalPrice);
        }

        return finalPrice;
    }

    public int getUsersCount() {
        return usersCount;
    }
}
