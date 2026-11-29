package com.javacs.system;

import java.nio.charset.Charset;

public final class SystemIDCard {

    public static void main(String[] args) {
        row("user",     System.getProperty("user.name"));
        row("home",     System.getProperty("user.home"));
        row("cwd",      System.getProperty("user.dir"));
        row("os",       System.getProperty("os.name") + " / " + System.getProperty("os.version"));
        row("arch",     System.getProperty("os.arch"));
        row("encoding", Charset.defaultCharset().displayName());
        row("java",     System.getProperty("java.version"));
        row("vendor",   System.getProperty("java.vendor"));
    }

    private static void row(String key, String value) {
        System.out.printf("%-9s %s%n", key, value == null ? "?" : value);
    }
}