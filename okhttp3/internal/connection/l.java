package okhttp3.internal.connection;

import java.net.Proxy.Type;

public abstract class l {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Proxy.Type.values().length];
        try {
            arr_v[Proxy.Type.DIRECT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Proxy.Type.HTTP.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        l.$EnumSwitchMapping$0 = arr_v;
    }
}

