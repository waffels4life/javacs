package com.javacs.projects.password;

public class PasswordPlayground {
    public static void main(String[] args) {
        PasswordConfig passwordConfig = new PasswordConfig.Builder()
                .length(16)
                .uppercase(true)
                .numbers(true)
                .symbol(true)
                .build();


        RandomAsciiCodePassword password = new RandomAsciiCodePassword(passwordConfig);
        password.generate();

        System.out.println(password.getPassword());
    }
}
