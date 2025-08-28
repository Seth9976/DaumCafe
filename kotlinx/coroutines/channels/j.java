package kotlinx.coroutines.channels;

import kotlinx.coroutines.internal.O;

public final class j {
    public static final int BUFFERED = -2;
    public static final int CONFLATED = -1;
    public static final String DEFAULT_BUFFER_PROPERTY_NAME = "kotlinx.coroutines.channels.defaultBuffer";
    public static final int OPTIONAL_CHANNEL = -3;
    public static final int RENDEZVOUS = 0;
    public static final int UNLIMITED = 0x7FFFFFFF;
    public static final j a;
    public static final int b;

    static {
        j.a = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        j.b = O.systemProp("kotlinx.coroutines.channels.defaultBuffer", 0x40, 1, 0x7FFFFFFE);
    }

    public final int getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core() {
        return j.b;
    }
}

