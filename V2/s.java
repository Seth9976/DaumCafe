package v2;

import com.airbnb.lottie.parser.moshi.JsonReader.Token;

public abstract class s {
    public static final int[] a;

    static {
        int[] arr_v = new int[JsonReader.Token.values().length];
        s.a = arr_v;
        try {
            arr_v[JsonReader.Token.NUMBER.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            s.a[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            s.a[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

