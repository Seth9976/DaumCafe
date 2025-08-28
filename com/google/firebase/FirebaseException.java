package com.google.firebase;

import u4.s;

public class FirebaseException extends Exception {
    @Deprecated
    public FirebaseException() {
    }

    public FirebaseException(String s) {
        s.checkNotEmpty(s, "Detail message must not be empty");
        super(s);
    }

    public FirebaseException(String s, Throwable throwable0) {
        s.checkNotEmpty(s, "Detail message must not be empty");
        super(s, throwable0);
    }
}

