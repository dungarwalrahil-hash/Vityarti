package edu.ccrm.exceptions;

public class DuplicateEnrollmentException extends RuntimeException {
    public DuplicateEnrollmentException(String message) { super(message); }
}

package edu.ccrm.exceptions;

public class DuplicateEnrollmentException extends Exception {
    public DuplicateEnrollmentException(String message) { super(message); }
}


