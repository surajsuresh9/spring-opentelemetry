package com.open_telemetry.controller;

import io.micrometer.observation.annotation.Observed;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class HomeController {

    @GetMapping(path = "/")
    @Observed(name = "home.count")
    public String home() {
        log.info("Home endpoint called");
        return "Hello World";
    }

    @GetMapping(path = "/{name}")
    public String greet(@PathVariable String name) {
        log.info("Greeting user: {}", name);
        simulateWork();
        return "Hello " + name;
    }

    @GetMapping(path = "/slow")
    public String slowOperation() throws InterruptedException {
        log.info("Started slow operation");
        Thread.sleep(500);
        log.info("Finished slow operation");
        return "Done";
    }

    private void simulateWork() {
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
