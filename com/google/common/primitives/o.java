package com.google.common.primitives;

public final class o {
    public final String a;
    public final int b;

    public o(String s, int v) {
        super();
        this.a = s;
        this.b = v;
    }

    public static o a(String s) {
        if(s.length() == 0) {
            throw new NumberFormatException("empty string");
        }
        int v = s.charAt(0);
        if(!s.startsWith("0x") && !s.startsWith("0X")) {
            switch(v) {
                case 35: {
                    return new o(s.substring(1), 16);
                }
                case 0x30: {
                    return s.length() <= 1 ? new o(s, 10) : new o(s.substring(1), 8);
                }
                default: {
                    return new o(s, 10);
                }
            }
        }
        return new o(s.substring(2), 16);
    }
}

