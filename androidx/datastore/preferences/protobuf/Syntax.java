package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Syntax extends Enum implements c1 {
    private static final Syntax[] $VALUES = null;
    public static final enum Syntax SYNTAX_EDITIONS = null;
    public static final int SYNTAX_EDITIONS_VALUE = 2;
    public static final enum Syntax SYNTAX_PROTO2 = null;
    public static final int SYNTAX_PROTO2_VALUE = 0;
    public static final enum Syntax SYNTAX_PROTO3 = null;
    public static final int SYNTAX_PROTO3_VALUE = 1;
    public static final enum Syntax UNRECOGNIZED;
    private static final d1 internalValueMap;
    private final int value;

    static {
        Syntax.SYNTAX_PROTO2 = new Syntax("SYNTAX_PROTO2", 0, 0);
        Syntax.SYNTAX_PROTO3 = new Syntax("SYNTAX_PROTO3", 1, 1);
        Syntax.SYNTAX_EDITIONS = new Syntax("SYNTAX_EDITIONS", 2, 2);
        Syntax.UNRECOGNIZED = new Syntax("UNRECOGNIZED", 3, -1);
        Syntax.$VALUES = new Syntax[]{Syntax.SYNTAX_PROTO2, Syntax.SYNTAX_PROTO3, Syntax.SYNTAX_EDITIONS, Syntax.UNRECOGNIZED};
        Syntax.internalValueMap = new r2();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private Syntax(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static Syntax forNumber(int v) {
        switch(v) {
            case 0: {
                return Syntax.SYNTAX_PROTO2;
            }
            case 1: {
                return Syntax.SYNTAX_PROTO3;
            }
            case 2: {
                return Syntax.SYNTAX_EDITIONS;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.c1
    public final int getNumber() {
        if(this == Syntax.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can\'t get the number of an unknown enum value.");
        }
        return this.value;
    }

    public static d1 internalGetValueMap() {
        return Syntax.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return s2.a;
    }

    @Deprecated
    public static Syntax valueOf(int v) {
        return Syntax.forNumber(v);
    }

    public static Syntax valueOf(String s) {
        return (Syntax)Enum.valueOf(Syntax.class, s);
    }

    public static Syntax[] values() {
        return (Syntax[])Syntax.$VALUES.clone();
    }
}

