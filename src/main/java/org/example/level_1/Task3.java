package org.example.level_1;

import reactor.core.publisher.Flux;

public class Task3 {
    public static void main(String[] args) {
        Flux<Integer> flux = Flux.just(1,2,3,4,5);
        flux.subscribe(obj -> System.out.print(obj + " "));
    }
}
