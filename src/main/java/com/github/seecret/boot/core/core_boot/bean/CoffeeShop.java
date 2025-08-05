package com.github.seecret.boot.core.core_boot.bean;

import com.github.seecret.boot.core.core_boot.model.CoffeeOrder;
import org.springframework.stereotype.Component;

@Component
public class CoffeeShop {

    public String processOrder(CoffeeOrder coffeeOrder) {
        return "Заказ кофе: " + coffeeOrder.coffeeType();
    }
}
