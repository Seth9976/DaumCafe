package androidx.navigation.serialization;

public abstract class r {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[RouteBuilder.ParamType.values().length];
        try {
            arr_v[RouteBuilder.ParamType.PATH.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[RouteBuilder.ParamType.QUERY.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        r.$EnumSwitchMapping$0 = arr_v;
    }
}

