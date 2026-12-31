package com.javacs.challenge;

public class DSAJava {

    public static final Object object = null;

    private static String obj(Object o) {
        try {
            return o.toString();
        }
        catch (NullPointerException nullPointerException) {
            throw new NullPointerException(nullPointerException.getMessage());
        }
    }

    public static void main(String[] args) {
        obj(object);
    }
}
