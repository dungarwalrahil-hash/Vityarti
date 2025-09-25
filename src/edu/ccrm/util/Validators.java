package edu.ccrm.util;

import java.util.regex.Pattern;

public final class Validators {
    private Validators() {}

    private static final Pattern EMAIL = Pattern.compile("^[^@\n]+@[^@\n]+\\.[^@\n]+$");

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL.matcher(email).matches();
    }
}


