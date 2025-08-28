package androidx.glance.appwidget.proto;

import androidx.glance.appwidget.protobuf.c1;
import androidx.glance.appwidget.protobuf.d1;
import androidx.glance.appwidget.protobuf.e1;
import b1.f;
import b1.g;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class LayoutProto.HorizontalAlignment extends Enum implements c1 {
    private static final LayoutProto.HorizontalAlignment[] $VALUES = null;
    public static final enum LayoutProto.HorizontalAlignment CENTER_HORIZONTALLY = null;
    public static final int CENTER_HORIZONTALLY_VALUE = 2;
    public static final enum LayoutProto.HorizontalAlignment END = null;
    public static final int END_VALUE = 3;
    public static final enum LayoutProto.HorizontalAlignment START = null;
    public static final int START_VALUE = 1;
    public static final enum LayoutProto.HorizontalAlignment UNRECOGNIZED;
    public static final enum LayoutProto.HorizontalAlignment UNSPECIFIED_HORIZONTAL_ALIGNMENT;
    public static final int UNSPECIFIED_HORIZONTAL_ALIGNMENT_VALUE;
    private static final d1 internalValueMap;
    private final int value;

    private static LayoutProto.HorizontalAlignment[] $values() [...] // Inlined contents

    static {
        LayoutProto.HorizontalAlignment.UNSPECIFIED_HORIZONTAL_ALIGNMENT = new LayoutProto.HorizontalAlignment("UNSPECIFIED_HORIZONTAL_ALIGNMENT", 0, 0);
        LayoutProto.HorizontalAlignment.START = new LayoutProto.HorizontalAlignment("START", 1, 1);
        LayoutProto.HorizontalAlignment.CENTER_HORIZONTALLY = new LayoutProto.HorizontalAlignment("CENTER_HORIZONTALLY", 2, 2);
        LayoutProto.HorizontalAlignment.END = new LayoutProto.HorizontalAlignment("END", 3, 3);
        LayoutProto.HorizontalAlignment.UNRECOGNIZED = new LayoutProto.HorizontalAlignment("UNRECOGNIZED", 4, -1);
        LayoutProto.HorizontalAlignment.$VALUES = new LayoutProto.HorizontalAlignment[]{LayoutProto.HorizontalAlignment.UNSPECIFIED_HORIZONTAL_ALIGNMENT, LayoutProto.HorizontalAlignment.START, LayoutProto.HorizontalAlignment.CENTER_HORIZONTALLY, LayoutProto.HorizontalAlignment.END, LayoutProto.HorizontalAlignment.UNRECOGNIZED};
        LayoutProto.HorizontalAlignment.internalValueMap = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private LayoutProto.HorizontalAlignment(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static LayoutProto.HorizontalAlignment forNumber(int v) {
        switch(v) {
            case 0: {
                return LayoutProto.HorizontalAlignment.UNSPECIFIED_HORIZONTAL_ALIGNMENT;
            }
            case 1: {
                return LayoutProto.HorizontalAlignment.START;
            }
            case 2: {
                return LayoutProto.HorizontalAlignment.CENTER_HORIZONTALLY;
            }
            case 3: {
                return LayoutProto.HorizontalAlignment.END;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // androidx.glance.appwidget.protobuf.c1
    public final int getNumber() {
        if(this == LayoutProto.HorizontalAlignment.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can\'t get the number of an unknown enum value.");
        }
        return this.value;
    }

    public static d1 internalGetValueMap() {
        return LayoutProto.HorizontalAlignment.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return g.a;
    }

    @Deprecated
    public static LayoutProto.HorizontalAlignment valueOf(int v) {
        return LayoutProto.HorizontalAlignment.forNumber(v);
    }

    public static LayoutProto.HorizontalAlignment valueOf(String s) {
        return (LayoutProto.HorizontalAlignment)Enum.valueOf(LayoutProto.HorizontalAlignment.class, s);
    }

    public static LayoutProto.HorizontalAlignment[] values() {
        return (LayoutProto.HorizontalAlignment[])LayoutProto.HorizontalAlignment.$VALUES.clone();
    }
}

