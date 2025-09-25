package edu.ccrm.util;

// Demonstrates resolving diamond with default methods
public interface Labeled extends LabelA, LabelB {
    @Override
    default String label() {
        return LabelA.super.label() + "+" + LabelB.super.label();
    }
}


