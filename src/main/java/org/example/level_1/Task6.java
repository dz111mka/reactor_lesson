package org.example.level_1;

import reactor.core.publisher.Flux;

import java.time.Duration;

public class Task6 {
    public static void main(String[] args) throws InterruptedException {
        Flux.range(1, 5)
                .delayElements(Duration.ofSeconds(1))
                .subscribe(integer -> System.out.println(integer + " "));
    }
}
