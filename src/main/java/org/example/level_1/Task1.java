package org.example.level_1;

import reactor.core.publisher.Mono;

public class Task1 {

    public static void main(String[] args) {
        Mono<String> mono = Mono.just("Hello Reactive World");
        mono.subscribe(System.out::println);
    }
}
