package com.google.gson.internal.bind;

import com.google.gson.stream.JsonToken;

public abstract class h {
    public static final int[] a;

    static {
        int[] arr_v = new int[JsonToken.values().length];
        h.a = arr_v;
        try {
            arr_v[JsonToken.NULL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            h.a[JsonToken.NUMBER.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            h.a[JsonToken.STRING.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

