package kotlinx.coroutines.reactive;

public abstract class a {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Mode.values().length];
        try {
            arr_v[Mode.FIRST.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Mode.FIRST_OR_DEFAULT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Mode.LAST.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Mode.SINGLE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Mode.SINGLE_OR_DEFAULT.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        a.$EnumSwitchMapping$0 = arr_v;
    }
}

