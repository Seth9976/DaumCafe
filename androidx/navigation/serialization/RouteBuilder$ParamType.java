package androidx.navigation.serialization;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/navigation/serialization/RouteBuilder$ParamType", "", "Landroidx/navigation/serialization/RouteBuilder$ParamType;", "<init>", "(Ljava/lang/String;I)V", "PATH", "QUERY", "navigation-common_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class RouteBuilder.ParamType extends Enum {
    private static final RouteBuilder.ParamType[] $VALUES;
    public static final enum RouteBuilder.ParamType PATH;
    public static final enum RouteBuilder.ParamType QUERY;

    private static final RouteBuilder.ParamType[] $values() [...] // Inlined contents

    static {
        RouteBuilder.ParamType.PATH = new RouteBuilder.ParamType("PATH", 0);
        RouteBuilder.ParamType.QUERY = new RouteBuilder.ParamType("QUERY", 1);
        RouteBuilder.ParamType.$VALUES = new RouteBuilder.ParamType[]{RouteBuilder.ParamType.PATH, RouteBuilder.ParamType.QUERY};
    }

    private RouteBuilder.ParamType(String s, int v) {
        super(s, v);
    }

    public static RouteBuilder.ParamType valueOf(String s) {
        return (RouteBuilder.ParamType)Enum.valueOf(RouteBuilder.ParamType.class, s);
    }

    public static RouteBuilder.ParamType[] values() {
        return (RouteBuilder.ParamType[])RouteBuilder.ParamType.$VALUES.clone();
    }
}

