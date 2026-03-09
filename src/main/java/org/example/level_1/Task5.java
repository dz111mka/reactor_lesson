package org.example.level_1;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class Task5 {
    public static void main(String[] args) {
        Flux.just(1,2,3)
                .flatMap(integer -> Mono.just(integer * 10))
                .subscribe(integer -> System.out.println(integer + " "));
    }
}
