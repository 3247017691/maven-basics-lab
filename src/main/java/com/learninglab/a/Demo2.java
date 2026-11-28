package com.learninglab.a;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public class Demo2 {
    public static void main(String[] args) {
        User user = new User("Alex Taylor", 18);
        System.out.println(user.getName());
        System.out.println(user.getAge());
        System.out.println(user);
    }
}

@Data // Equivalent to getter/setter/toString/equals/hashCodemethod
@NoArgsConstructor // No-argument constructor
@AllArgsConstructor // All-argument constructor
class User{
    private String name;
    private int age;
}
