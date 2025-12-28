package com.github.diszexuf.boot.core.coreboot;

import com.github.diszexuf.boot.core.coreboot.bean.SimpleBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class CoreBootApplication {

    @Autowired
    private SimpleBean simpleBean;

    public static void main(String[] args) {
        SpringApplication.run(CoreBootApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onReady(ApplicationReadyEvent event) {
        System.out.println("Ready! Time taken: " + event.getTimeTaken().toMillis());

        simpleBean.printInfo();
    }

}
