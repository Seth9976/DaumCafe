package androidx.glance.appwidget.proto;

import androidx.glance.appwidget.protobuf.c1;
import androidx.glance.appwidget.protobuf.d1;
import androidx.glance.appwidget.protobuf.e1;
import b1.s;
import b1.t;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class LayoutProto.NodeIdentity extends Enum implements c1 {
    private static final LayoutProto.NodeIdentity[] $VALUES = null;
    public static final enum LayoutProto.NodeIdentity BACKGROUND_NODE = null;
    public static final int BACKGROUND_NODE_VALUE = 1;
    public static final enum LayoutProto.NodeIdentity DEFAULT_IDENTITY;
    public static final int DEFAULT_IDENTITY_VALUE;
    public static final enum LayoutProto.NodeIdentity UNRECOGNIZED;
    private static final d1 internalValueMap;
    private final int value;

    private static LayoutProto.NodeIdentity[] $values() [...] // Inlined contents

    static {
        LayoutProto.NodeIdentity.DEFAULT_IDENTITY = new LayoutProto.NodeIdentity("DEFAULT_IDENTITY", 0, 0);
        LayoutProto.NodeIdentity.BACKGROUND_NODE = new LayoutProto.NodeIdentity("BACKGROUND_NODE", 1, 1);
        LayoutProto.NodeIdentity.UNRECOGNIZED = new LayoutProto.NodeIdentity("UNRECOGNIZED", 2, -1);
        LayoutProto.NodeIdentity.$VALUES = new LayoutProto.NodeIdentity[]{LayoutProto.NodeIdentity.DEFAULT_IDENTITY, LayoutProto.NodeIdentity.BACKGROUND_NODE, LayoutProto.NodeIdentity.UNRECOGNIZED};
        LayoutProto.NodeIdentity.internalValueMap = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private LayoutProto.NodeIdentity(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static LayoutProto.NodeIdentity forNumber(int v) {
        switch(v) {
            case 0: {
                return LayoutProto.NodeIdentity.DEFAULT_IDENTITY;
            }
            case 1: {
                return LayoutProto.NodeIdentity.BACKGROUND_NODE;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // androidx.glance.appwidget.protobuf.c1
    public final int getNumber() {
        if(this == LayoutProto.NodeIdentity.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can\'t get the number of an unknown enum value.");
        }
        return this.value;
    }

    public static d1 internalGetValueMap() {
        return LayoutProto.NodeIdentity.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return t.a;
    }

    @Deprecated
    public static LayoutProto.NodeIdentity valueOf(int v) {
        return LayoutProto.NodeIdentity.forNumber(v);
    }

    public static LayoutProto.NodeIdentity valueOf(String s) {
        return (LayoutProto.NodeIdentity)Enum.valueOf(LayoutProto.NodeIdentity.class, s);
    }

    public static LayoutProto.NodeIdentity[] values() {
        return (LayoutProto.NodeIdentity[])LayoutProto.NodeIdentity.$VALUES.clone();
    }
}

