package Delivery;

import restaurant.Restaurant;
import restaurant.Order;

public class Delivery {
    public static void main(String[] args) {

        Restaurant r = new Restaurant(
            -1,
            "RKode restaurant",
            "Chennai",
            "Pizza",
            "Burger",
            "Pasta",
            250,
            100,
            200
        );

        r.displayRestaurantDetails();

        r.setRestId(-1);

        System.out.println("\nRestaurant ID: " + r.getRestId());

        Order o = new Order(
            204,
            "ridhenyaa",
            "Pizza",
            2,
            250
        );

        o.calculateOrderAmount();
        o.displayOrderDetails();
    }
}