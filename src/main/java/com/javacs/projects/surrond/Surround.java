package com.javacs.projects.surrond;

/*
 * A dummy minuscule mini library to surround my text with whatever I want without
 * writing ugly codes that ruin the entire vibe.
 *
 * No more this garbage : "[" + var + "[" + ":" + "]" + "]"
 *                        "[" + val + "]"
 * Now simply write s.surroundWithBrackets(i) + ...
 *
 * totally unnecessary and a waste of time btw. I just couldn't bear with it.
 *
 *
 * PS: uhm... yeah after writing these... I came to realize there is thing called String.format("[%s]", x)
 * wich... does exatly this... in a much... MUCH better way... yeah for a moment I forgot this is Java we are talking
 * about... everthing has a method pre-built in since 2004.
 *
 * now I'm gonna let this be here so I can look at it... and maybe don't rush things with anger...
 */

public final class Surround implements Surrounder {

    @Override public String surround(String text, char startWith, char endWith) {
        return startWith + text + endWith;
    }

    @Override public String surroundWithBrackets(String text) {
        return "[" + text + "]";
    }

    @Override public String surround(int text, char startWith, char endWith) {
        return startWith + String.valueOf(text) + endWith;
    }

    @Override public String surroundWithBrackets(int text) {
        return "[" + text + "]";
    }
}
