package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class RuntimeVersion.RuntimeDomain extends Enum {
    private static final RuntimeVersion.RuntimeDomain[] $VALUES;
    public static final enum RuntimeVersion.RuntimeDomain GOOGLE_INTERNAL;
    public static final enum RuntimeVersion.RuntimeDomain PUBLIC;

    static {
        RuntimeVersion.RuntimeDomain.GOOGLE_INTERNAL = new RuntimeVersion.RuntimeDomain("GOOGLE_INTERNAL", 0);
        RuntimeVersion.RuntimeDomain.PUBLIC = new RuntimeVersion.RuntimeDomain("PUBLIC", 1);
        RuntimeVersion.RuntimeDomain.$VALUES = new RuntimeVersion.RuntimeDomain[]{RuntimeVersion.RuntimeDomain.GOOGLE_INTERNAL, RuntimeVersion.RuntimeDomain.PUBLIC};
    }

    private RuntimeVersion.RuntimeDomain(String s, int v) {
        super(s, v);
    }

    public static RuntimeVersion.RuntimeDomain valueOf(String s) {
        return (RuntimeVersion.RuntimeDomain)Enum.valueOf(RuntimeVersion.RuntimeDomain.class, s);
    }

    public static RuntimeVersion.RuntimeDomain[] values() {
        return (RuntimeVersion.RuntimeDomain[])RuntimeVersion.RuntimeDomain.$VALUES.clone();
    }
}

