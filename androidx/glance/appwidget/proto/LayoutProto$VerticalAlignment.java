package androidx.glance.appwidget.proto;

import androidx.glance.appwidget.protobuf.c1;
import androidx.glance.appwidget.protobuf.d1;
import androidx.glance.appwidget.protobuf.e1;
import b1.u;
import b1.v;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class LayoutProto.VerticalAlignment extends Enum implements c1 {
    private static final LayoutProto.VerticalAlignment[] $VALUES = null;
    public static final enum LayoutProto.VerticalAlignment BOTTOM = null;
    public static final int BOTTOM_VALUE = 3;
    public static final enum LayoutProto.VerticalAlignment CENTER_VERTICALLY = null;
    public static final int CENTER_VERTICALLY_VALUE = 2;
    public static final enum LayoutProto.VerticalAlignment TOP = null;
    public static final int TOP_VALUE = 1;
    public static final enum LayoutProto.VerticalAlignment UNRECOGNIZED;
    public static final enum LayoutProto.VerticalAlignment UNSPECIFIED_VERTICAL_ALIGNMENT;
    public static final int UNSPECIFIED_VERTICAL_ALIGNMENT_VALUE;
    private static final d1 internalValueMap;
    private final int value;

    private static LayoutProto.VerticalAlignment[] $values() [...] // Inlined contents

    static {
        LayoutProto.VerticalAlignment.UNSPECIFIED_VERTICAL_ALIGNMENT = new LayoutProto.VerticalAlignment("UNSPECIFIED_VERTICAL_ALIGNMENT", 0, 0);
        LayoutProto.VerticalAlignment.TOP = new LayoutProto.VerticalAlignment("TOP", 1, 1);
        LayoutProto.VerticalAlignment.CENTER_VERTICALLY = new LayoutProto.VerticalAlignment("CENTER_VERTICALLY", 2, 2);
        LayoutProto.VerticalAlignment.BOTTOM = new LayoutProto.VerticalAlignment("BOTTOM", 3, 3);
        LayoutProto.VerticalAlignment.UNRECOGNIZED = new LayoutProto.VerticalAlignment("UNRECOGNIZED", 4, -1);
        LayoutProto.VerticalAlignment.$VALUES = new LayoutProto.VerticalAlignment[]{LayoutProto.VerticalAlignment.UNSPECIFIED_VERTICAL_ALIGNMENT, LayoutProto.VerticalAlignment.TOP, LayoutProto.VerticalAlignment.CENTER_VERTICALLY, LayoutProto.VerticalAlignment.BOTTOM, LayoutProto.VerticalAlignment.UNRECOGNIZED};
        LayoutProto.VerticalAlignment.internalValueMap = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private LayoutProto.VerticalAlignment(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static LayoutProto.VerticalAlignment forNumber(int v) {
        switch(v) {
            case 0: {
                return LayoutProto.VerticalAlignment.UNSPECIFIED_VERTICAL_ALIGNMENT;
            }
            case 1: {
                return LayoutProto.VerticalAlignment.TOP;
            }
            case 2: {
                return LayoutProto.VerticalAlignment.CENTER_VERTICALLY;
            }
            case 3: {
                return LayoutProto.VerticalAlignment.BOTTOM;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // androidx.glance.appwidget.protobuf.c1
    public final int getNumber() {
        if(this == LayoutProto.VerticalAlignment.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can\'t get the number of an unknown enum value.");
        }
        return this.value;
    }

    public static d1 internalGetValueMap() {
        return LayoutProto.VerticalAlignment.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return v.a;
    }

    @Deprecated
    public static LayoutProto.VerticalAlignment valueOf(int v) {
        return LayoutProto.VerticalAlignment.forNumber(v);
    }

    public static LayoutProto.VerticalAlignment valueOf(String s) {
        return (LayoutProto.VerticalAlignment)Enum.valueOf(LayoutProto.VerticalAlignment.class, s);
    }

    public static LayoutProto.VerticalAlignment[] values() {
        return (LayoutProto.VerticalAlignment[])LayoutProto.VerticalAlignment.$VALUES.clone();
    }
}

