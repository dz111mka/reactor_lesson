package org.example.level_1;

import reactor.core.publisher.Flux;

public class Task7 {
    public static void main(String[] args) {
        Flux<String> flux1 = Flux.just("A", "B", "C");
        Flux<Integer> flux2 = Flux.range(1,3);

        Flux.zip(flux1, flux2)
                .subscribe(serializable -> System.out.print(serializable + " "));

    }
}
