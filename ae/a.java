package ae;

import java.net.Proxy.Type;

public abstract class a {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Proxy.Type.values().length];
        try {
            arr_v[Proxy.Type.DIRECT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        a.$EnumSwitchMapping$0 = arr_v;
    }
}

