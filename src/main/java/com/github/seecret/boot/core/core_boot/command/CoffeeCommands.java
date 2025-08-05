package com.github.seecret.boot.core.core_boot.command;

import com.github.seecret.boot.core.core_boot.bean.CoffeeShop;
import com.github.seecret.boot.core.core_boot.model.CoffeeOrder;
import com.github.seecret.boot.core.core_boot.model.CoffeeType;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellOption;

@ShellComponent
public class CoffeeCommands {

    private final CoffeeShop coffeeShop;

    public CoffeeCommands(CoffeeShop coffeeShop) {
        this.coffeeShop = coffeeShop;
    }

    @ShellMethod(value = "Заказать кофе", key = "order")
    public String orderCoffee(@ShellOption(value = "t") String coffeeType) {
        try {
            CoffeeOrder order = new CoffeeOrder(CoffeeType.valueOf(coffeeType.toUpperCase()));
            return coffeeShop.processOrder(order);
        } catch (IllegalArgumentException e) {
            return "Неверный тип кофе. Доступный тип: ESPRESSO, AMERICANO, LATTE, CAPPUCCINO";
        }
    }
}
