package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ProtoSyntax extends Enum {
    private static final ProtoSyntax[] $VALUES;
    public static final enum ProtoSyntax EDITIONS;
    public static final enum ProtoSyntax PROTO2;
    public static final enum ProtoSyntax PROTO3;

    static {
        ProtoSyntax.PROTO2 = new ProtoSyntax("PROTO2", 0);
        ProtoSyntax.PROTO3 = new ProtoSyntax("PROTO3", 1);
        ProtoSyntax.EDITIONS = new ProtoSyntax("EDITIONS", 2);
        ProtoSyntax.$VALUES = new ProtoSyntax[]{ProtoSyntax.PROTO2, ProtoSyntax.PROTO3, ProtoSyntax.EDITIONS};
    }

    private ProtoSyntax(String s, int v) {
        super(s, v);
    }

    public static ProtoSyntax valueOf(String s) {
        return (ProtoSyntax)Enum.valueOf(ProtoSyntax.class, s);
    }

    public static ProtoSyntax[] values() {
        return (ProtoSyntax[])ProtoSyntax.$VALUES.clone();
    }
}

