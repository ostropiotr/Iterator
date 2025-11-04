package edu.io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        if (args.length < 1 || args.length > 2) {
            System.err.println("Usage: itx <chars|words> [file]");
            System.exit(1);
        }

        String mode = args[0];
        String text = "";

        try {
            if (args.length == 2) {
                try (BufferedReader br = new BufferedReader(new FileReader(args[1]))) {
                    text = br.lines().reduce("", (a, b) -> a + "\n" + b);
                }
            } else {
                try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
                    text = br.lines().reduce("", (a, b) -> a + "\n" + b);
                }
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(2);
        }

        TextSource ts = new TextSource(text);
        Iterator<String> it;

        switch (mode) {
            case "chars":
                it = ts.iterator();
                break;
            case "words":
                it = ts.wordIterator();
                break;
            default:
                System.err.println("Unknown mode: " + mode);
                System.err.println("Usage: itx <chars|words> [file]");
                System.exit(1);
                return;
        }

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
