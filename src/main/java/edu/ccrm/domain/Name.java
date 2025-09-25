package edu.ccrm.domain;

import java.util.Objects;

// Immutable value object
public final class Name implements Comparable<Name> {
    private final String first;
    private final String last;

    public Name(String first, String last) {
        this.first = Objects.requireNonNull(first);
        this.last = Objects.requireNonNull(last);
    }

    public String first() { return first; }
    public String last() { return last; }

    public String full() { return first + " " + last; }

    @Override
    public int compareTo(Name o) {
        int c = this.last.compareToIgnoreCase(o.last);
        return c != 0 ? c : this.first.compareToIgnoreCase(o.first);
    }

    @Override
    public String toString() { return full(); }
}


