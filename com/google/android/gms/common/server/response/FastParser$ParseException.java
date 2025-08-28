package com.google.android.gms.common.server.response;

public class FastParser.ParseException extends Exception {
    public FastParser.ParseException(String s) {
        super(s);
    }

    public FastParser.ParseException(String s, Throwable throwable0) {
        super("Error instantiating inner object", throwable0);
    }

    public FastParser.ParseException(Throwable throwable0) {
        super(throwable0);
    }
}

