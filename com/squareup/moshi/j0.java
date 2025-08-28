package com.squareup.moshi;

public abstract class j0 {
    public static final int[] a;

    static {
        int[] arr_v = new int[JsonReader.Token.values().length];
        j0.a = arr_v;
        try {
            arr_v[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            j0.a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            j0.a[JsonReader.Token.STRING.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            j0.a[JsonReader.Token.NUMBER.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            j0.a[JsonReader.Token.BOOLEAN.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            j0.a[JsonReader.Token.NULL.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

