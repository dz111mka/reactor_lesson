package org.example.level_1;

import reactor.core.publisher.Flux;

/*public class Task8 {
    public static void main(String[] args) {
        Flux.just(1, 2, 0, 4)
                .map(integer -> 10 / integer)
                .map(String::valueOf)
                .onErrorReturn("Error")
                .subscribe(s -> System.out.println(s + " "));
    }
}*/

public class Task8 {
    public static void main(String[] args) {
        Flux.just(1, 2, 0, 4)
                .map(integer -> 10 / integer)
                .subscribe(integer -> System.out.print(integer + " "),
                        e -> System.out.print("Error"));
    }
}
