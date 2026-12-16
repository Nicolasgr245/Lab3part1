
package org.sky.service;

import org.sky.service.billing.Billing;
import org.sky.service.exception.*;
import org.sky.service.model.*;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        System.out.println("SKY SERVICE");

        Billing billing = new Billing();

        // Create subscriptions
        UserSubscription user1 =
                new UserSubscription("Nicolas", 500, "Basic");

        CorporateSubscription company =
                new CorporateSubscription("Company ABC", 500, "Business", 10);

        UserSubscription user2 =
                new UserSubscription("Maria", 750, "Premium");

        // Add multiple promo codes
        LocalDate expiration = LocalDate.now().plusYears(1);

        user1.addPromo(new PromoCode("HOLA10", 10, expiration));
        user1.addPromo(new PromoCode("EXTRA5", 5, expiration));

        company.addPromo(new PromoCode("BIZ20", 20, expiration));
        company.addPromo(new PromoCode("CORP5", 5, expiration));

        user2.addPromo(new PromoCode("SAVE10", 10, expiration));
        user2.addPromo(new PromoCode("VIP5", 5, expiration));

        // Register subscriptions and add funds
        try {
            billing.registerSubscription("nicolas@mail.com", user1);
            billing.registerSubscription("company@mail.com", company);
            billing.registerSubscription("maria@mail.com", user2);

            billing.addFunds("nicolas@mail.com", 1000);
            billing.addFunds("company@mail.com", 5000);
            billing.addFunds("maria@mail.com", 100);

        } catch (DuplicateSubscriptionException |
                 SubscriptionNotFoundException e) {

            System.out.println("Setup error: " + e.getMessage());
            return;
        }

        // TEST 1: Successful payment
        System.out.println("\n Test 1: SUCCESSFUL PAYMENT");

        try {
            billing.processPaymentByEmail("nicolas@mail.com");
            billing.processPaymentByEmail("company@mail.com");

            System.out.println("Nicolas balance: " +
                    billing.getBalance("nicolas@mail.com") + " RUB");

            System.out.println("Company balance: " +
                    billing.getBalance("company@mail.com") + " RUB");

        } catch (SubscriptionNotFoundException |
                 InsufficientFundsException |
                 PromoCodeExpiredException e) {

            System.out.println("Error: " + e.getMessage());
        }

        // TEST 2: Subscription not found
        System.out.println("\n Test 2: USER NOT FOUND");

        try {
            billing.processPaymentByEmail("fake@mail.com");

        } catch (SubscriptionNotFoundException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (InsufficientFundsException |
                 PromoCodeExpiredException e) {
            System.out.println("Payment error: " + e.getMessage());

        } finally {
            System.out.println("Test 2 finished. Program continues.");
        }

        // TEST 3: Invalid subscription
        System.out.println("\n Test 3: INVALID SUBSCRIPTION");

        try {
            new UserSubscription("Test", -500, "Basic");

        } catch (InvalidSubscriptionException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // TEST 4: Duplicate email
        System.out.println("\n Test 4: DUPLICATE EMAIL");

        try {
            billing.registerSubscription("nicolas@mail.com", user2);

        } catch (DuplicateSubscriptionException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // TEST 5: Invalid email
        System.out.println("\n Test 5: INVALID EMAIL");

        try {
            billing.registerSubscription("invalid-email", user2);

        } catch (InvalidEmailException |
                 DuplicateSubscriptionException e) {

            System.out.println("Error: " + e.getMessage());
        }

        // TEST 6: Insufficient funds
        System.out.println("\n Test 6: INSUFFICIENT FUNDS");

        try {
            billing.processPaymentByEmail("maria@mail.com");

        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (SubscriptionNotFoundException |
                 PromoCodeExpiredException e) {
            System.out.println("Payment error: " + e.getMessage());
        }

        // TEST 7: Expired promo code
        System.out.println("\n Test 7: EXPIRED PROMO CODE");

        user2.addPromo(new PromoCode(
                "OLD10", 10, LocalDate.now().minusDays(1)
        ));

        try {
            billing.addFunds("maria@mail.com", 1000);
            billing.processPaymentByEmail("maria@mail.com");

        } catch (PromoCodeExpiredException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (SubscriptionNotFoundException |
                 InsufficientFundsException e) {
            System.out.println("Payment error: " + e.getMessage());
        }

        // TEST 8: Invalid promo code
        System.out.println("\n Test 8: INVALID PROMO CODE");

        try {
            new PromoCode("BAD CODE", 120, expiration);

        } catch (InvalidPromoCodeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n PROGRAM FINISHED SUCCESSFULLY");
    }
}
