package androidx.work;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Landroidx/work/NetworkType;", "", "(Ljava/lang/String;I)V", "NOT_REQUIRED", "CONNECTED", "UNMETERED", "NOT_ROAMING", "METERED", "TEMPORARILY_UNMETERED", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class NetworkType extends Enum {
    private static final NetworkType[] $VALUES;
    public static final enum NetworkType CONNECTED;
    public static final enum NetworkType METERED;
    public static final enum NetworkType NOT_REQUIRED;
    public static final enum NetworkType NOT_ROAMING;
    public static final enum NetworkType TEMPORARILY_UNMETERED;
    public static final enum NetworkType UNMETERED;

    private static final NetworkType[] $values() [...] // Inlined contents

    static {
        NetworkType.NOT_REQUIRED = new NetworkType("NOT_REQUIRED", 0);
        NetworkType.CONNECTED = new NetworkType("CONNECTED", 1);
        NetworkType.UNMETERED = new NetworkType("UNMETERED", 2);
        NetworkType.NOT_ROAMING = new NetworkType("NOT_ROAMING", 3);
        NetworkType.METERED = new NetworkType("METERED", 4);
        NetworkType.TEMPORARILY_UNMETERED = new NetworkType("TEMPORARILY_UNMETERED", 5);
        NetworkType.$VALUES = new NetworkType[]{NetworkType.NOT_REQUIRED, NetworkType.CONNECTED, NetworkType.UNMETERED, NetworkType.NOT_ROAMING, NetworkType.METERED, NetworkType.TEMPORARILY_UNMETERED};
    }

    private NetworkType(String s, int v) {
        super(s, v);
    }

    public static NetworkType valueOf(String s) {
        return (NetworkType)Enum.valueOf(NetworkType.class, s);
    }

    public static NetworkType[] values() {
        return (NetworkType[])NetworkType.$VALUES.clone();
    }
}

