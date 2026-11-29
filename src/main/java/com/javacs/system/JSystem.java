package com.javacs.system;

public final class JSystem {
    public static void main(String[] args) {

        String specVersion = System.getProperty("java.specification.version");

        String major = specVersion.startsWith("1.")
                ? specVersion.substring(2)
                : specVersion;

        int shorter = Runtime.version().feature();

        if (shorter < 22) System.out.println("<22");
        else System.out.println(">22");
    }
}