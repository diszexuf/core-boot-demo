package com.github.diszexuf.boot.core.coreboot.bean;

import com.github.diszexuf.boot.core.coreboot.model.CoffeeOrder;
import org.springframework.stereotype.Component;

@Component
public class CoffeeShop {

    public String processOrder(CoffeeOrder coffeeOrder) {
        return "Заказан кофе: " + coffeeOrder.coffeeType();
    }
}
