package androidx.glance.appwidget.proto;

import androidx.glance.appwidget.protobuf.c1;
import androidx.glance.appwidget.protobuf.d1;
import androidx.glance.appwidget.protobuf.e1;
import b1.d;
import b1.e;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class LayoutProto.DimensionType extends Enum implements c1 {
    private static final LayoutProto.DimensionType[] $VALUES = null;
    public static final enum LayoutProto.DimensionType EXACT = null;
    public static final int EXACT_VALUE = 1;
    public static final enum LayoutProto.DimensionType EXPAND = null;
    public static final int EXPAND_VALUE = 4;
    public static final enum LayoutProto.DimensionType FILL = null;
    public static final int FILL_VALUE = 3;
    public static final enum LayoutProto.DimensionType UNKNOWN_DIMENSION_TYPE = null;
    public static final int UNKNOWN_DIMENSION_TYPE_VALUE = 0;
    public static final enum LayoutProto.DimensionType UNRECOGNIZED = null;
    public static final enum LayoutProto.DimensionType WRAP = null;
    public static final int WRAP_VALUE = 2;
    private static final d1 internalValueMap;
    private final int value;

    private static LayoutProto.DimensionType[] $values() [...] // Inlined contents

    static {
        LayoutProto.DimensionType.UNKNOWN_DIMENSION_TYPE = new LayoutProto.DimensionType("UNKNOWN_DIMENSION_TYPE", 0, 0);
        LayoutProto.DimensionType.EXACT = new LayoutProto.DimensionType("EXACT", 1, 1);
        LayoutProto.DimensionType.WRAP = new LayoutProto.DimensionType("WRAP", 2, 2);
        LayoutProto.DimensionType.FILL = new LayoutProto.DimensionType("FILL", 3, 3);
        LayoutProto.DimensionType.EXPAND = new LayoutProto.DimensionType("EXPAND", 4, 4);
        LayoutProto.DimensionType.UNRECOGNIZED = new LayoutProto.DimensionType("UNRECOGNIZED", 5, -1);
        LayoutProto.DimensionType.$VALUES = new LayoutProto.DimensionType[]{LayoutProto.DimensionType.UNKNOWN_DIMENSION_TYPE, LayoutProto.DimensionType.EXACT, LayoutProto.DimensionType.WRAP, LayoutProto.DimensionType.FILL, LayoutProto.DimensionType.EXPAND, LayoutProto.DimensionType.UNRECOGNIZED};
        LayoutProto.DimensionType.internalValueMap = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private LayoutProto.DimensionType(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static LayoutProto.DimensionType forNumber(int v) {
        switch(v) {
            case 0: {
                return LayoutProto.DimensionType.UNKNOWN_DIMENSION_TYPE;
            }
            case 1: {
                return LayoutProto.DimensionType.EXACT;
            }
            case 2: {
                return LayoutProto.DimensionType.WRAP;
            }
            case 3: {
                return LayoutProto.DimensionType.FILL;
            }
            case 4: {
                return LayoutProto.DimensionType.EXPAND;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // androidx.glance.appwidget.protobuf.c1
    public final int getNumber() {
        if(this == LayoutProto.DimensionType.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can\'t get the number of an unknown enum value.");
        }
        return this.value;
    }

    public static d1 internalGetValueMap() {
        return LayoutProto.DimensionType.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return e.a;
    }

    @Deprecated
    public static LayoutProto.DimensionType valueOf(int v) {
        return LayoutProto.DimensionType.forNumber(v);
    }

    public static LayoutProto.DimensionType valueOf(String s) {
        return (LayoutProto.DimensionType)Enum.valueOf(LayoutProto.DimensionType.class, s);
    }

    public static LayoutProto.DimensionType[] values() {
        return (LayoutProto.DimensionType[])LayoutProto.DimensionType.$VALUES.clone();
    }
}

