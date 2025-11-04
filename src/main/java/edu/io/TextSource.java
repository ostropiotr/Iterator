package edu.io;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextSource implements Iterable<String> {

    private final String text;

    public TextSource(String text) {
        this.text = text == null ? "" : text;
    }

    @Override
    public Iterator<String> iterator() {
        return charIterator();
    }

    public Iterator<String> charIterator() {
        return new Iterator<>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < text.length();
            }

            @Override
            public String next() {
                if (!hasNext()) throw new NoSuchElementException();
                return text.substring(index, ++index);
            }
        };
    }

    public Iterator<String> wordIterator() {
        return regexIterator("[A-Za-zĄąĆćĘęŁłŃńÓóŚśŹźŻż0-9]+");
    }

    public Iterator<String> sentenceIterator() {
        Pattern p = Pattern.compile("[^.!?]+[.!?]");
        Matcher m = p.matcher(text);

        return new Iterator<>() {
            private boolean found = m.find();

            @Override
            public boolean hasNext() {
                return found;
            }

            @Override
            public String next() {
                if (!found) throw new NoSuchElementException();
                String result = m.group().trim();
                found = m.find();
                return result;
            }
        };
    }

    public Iterator<String> numberIterator() {
        return regexIterator("\\b\\d+(?:\\.\\d+)?\\b");
    }

    public Iterator<String> regexIterator() {
        return regexIterator("(?!)");
    }

    public Iterator<String> regexIterator(String regex) {
        if (regex == null || regex.isEmpty()) {
            return regexIterator();
        }

        Pattern p = Pattern.compile(regex);
        Matcher m = p.matcher(text);

        return new Iterator<>() {
            private boolean found = m.find();

            @Override
            public boolean hasNext() {
                return found;
            }

            @Override
            public String next() {
                if (!found) throw new NoSuchElementException();
                String r = m.group();
                found = m.find();
                return r;
            }
        };
    }
}