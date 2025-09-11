package edu.bsu.cs;

public class SillyMethods {

    public boolean didGuess42(int x) {
        return x == 42;
    }

    public String countTo(int x) {
        StringBuilder string = new StringBuilder();
        for (int i = 0; i <= x; ++i) {
            string.append(i);
            if (i != x) {
                string.append(" ");
            }
        }
        return string.toString();
    }

}