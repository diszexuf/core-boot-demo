package com.github.diszexuf.boot.core.coreboot.bean;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class SimpleBean {
    @PostConstruct
    public void postConstruct() {
        System.out.println("Post construct from SimpleBean");
    }

    public void printInfo() {
        System.out.println("I'm simple bean!");
    }
}
