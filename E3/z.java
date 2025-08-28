package e3;

public abstract class z {
    public z() {
        super();
    }

    public abstract Integer getEventCode();

    public abstract long getEventTimeMs();

    public abstract long getEventUptimeMs();

    public abstract E getNetworkConnectionInfo();

    public abstract byte[] getSourceExtension();

    public abstract String getSourceExtensionJsonProto3();

    public abstract long getTimezoneOffsetSeconds();

    public static y jsonBuilder(String s) {
        y y0 = new o();  // 初始化器: Le3/y;-><init>()V
        y0.e = s;
        return y0;
    }

    public static y protoBuilder(byte[] arr_b) {
        y y0 = new o();  // 初始化器: Le3/y;-><init>()V
        y0.d = arr_b;
        return y0;
    }
}

