package org.example.level_1;

import reactor.core.publisher.Flux;

public class Task4 {
    public static void main(String[] args) {
        Flux<Integer> flux = Flux.range(1, 10)
                .filter(integer -> integer % 2 == 0);
        flux.subscribe(integer -> System.out.println(integer + " "));
    }
}
