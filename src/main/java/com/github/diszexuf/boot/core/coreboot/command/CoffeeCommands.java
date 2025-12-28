package com.github.diszexuf.boot.core.coreboot.command;

import com.github.diszexuf.boot.core.coreboot.bean.CoffeeShop;
import com.github.diszexuf.boot.core.coreboot.model.CoffeeOrder;
import com.github.diszexuf.boot.core.coreboot.model.CoffeeType;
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
