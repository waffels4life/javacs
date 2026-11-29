package com.javacs.projects.surrond;

public interface Surrounder {

    String surround(String text, char startWith, char endWith);

    String surroundWithBrackets(String text);

    String surround(int text, char startWith, char endWith);

    String surroundWithBrackets(int text);
}
