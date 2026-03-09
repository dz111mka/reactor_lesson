package org.example.level_1;

import reactor.core.publisher.Mono;

public class Task2 {
    public static void main(String[] args) {
        Mono<String> mono = Mono.just("reactive")
                .map(String::toUpperCase);
        mono.subscribe(System.out::println);
    }
}
