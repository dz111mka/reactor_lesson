package org.example.level_1;

import reactor.core.publisher.Flux;

public class Task9 {
    public static void main(String[] args) {
        Flux.range(1,10)
                .parallel()
                .map(integer -> integer * integer)
                .subscribe(integer -> System.out.println(integer + " "));
    }
}
