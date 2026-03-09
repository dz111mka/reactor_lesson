package org.example.level_1;

import reactor.core.publisher.Flux;

public class Task10 {
    public static void main(String[] args) {
        User user1 = new User(1, "Дмитрий");
        User user2 = new User(2, "Иван");
        User user3 = new User(3, "Евгений");
        User user4 = new User(4, "Аркадий");
        User user5 = new User(5, "Петр");
        User user6 = new User(6, "Дмитро");

        Flux.just(user1, user2, user3, user4, user5, user6)
                .filter(user -> user.getId() > 2)
                .map(User::getName)
                .subscribe(s -> System.out.println(s + " "));
    }


}

class User {
    int id;
    String name;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
