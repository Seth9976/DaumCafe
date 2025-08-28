package androidx.glance.appwidget.proto;

import androidx.glance.appwidget.protobuf.c1;
import androidx.glance.appwidget.protobuf.d1;
import androidx.glance.appwidget.protobuf.e1;
import b1.b;
import b1.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class LayoutProto.ContentScale extends Enum implements c1 {
    private static final LayoutProto.ContentScale[] $VALUES = null;
    public static final enum LayoutProto.ContentScale CROP = null;
    public static final int CROP_VALUE = 2;
    public static final enum LayoutProto.ContentScale FILL_BOUNDS = null;
    public static final int FILL_BOUNDS_VALUE = 3;
    public static final enum LayoutProto.ContentScale FIT = null;
    public static final int FIT_VALUE = 1;
    public static final enum LayoutProto.ContentScale UNRECOGNIZED;
    public static final enum LayoutProto.ContentScale UNSPECIFIED_CONTENT_SCALE;
    public static final int UNSPECIFIED_CONTENT_SCALE_VALUE;
    private static final d1 internalValueMap;
    private final int value;

    private static LayoutProto.ContentScale[] $values() [...] // Inlined contents

    static {
        LayoutProto.ContentScale.UNSPECIFIED_CONTENT_SCALE = new LayoutProto.ContentScale("UNSPECIFIED_CONTENT_SCALE", 0, 0);
        LayoutProto.ContentScale.FIT = new LayoutProto.ContentScale("FIT", 1, 1);
        LayoutProto.ContentScale.CROP = new LayoutProto.ContentScale("CROP", 2, 2);
        LayoutProto.ContentScale.FILL_BOUNDS = new LayoutProto.ContentScale("FILL_BOUNDS", 3, 3);
        LayoutProto.ContentScale.UNRECOGNIZED = new LayoutProto.ContentScale("UNRECOGNIZED", 4, -1);
        LayoutProto.ContentScale.$VALUES = new LayoutProto.ContentScale[]{LayoutProto.ContentScale.UNSPECIFIED_CONTENT_SCALE, LayoutProto.ContentScale.FIT, LayoutProto.ContentScale.CROP, LayoutProto.ContentScale.FILL_BOUNDS, LayoutProto.ContentScale.UNRECOGNIZED};
        LayoutProto.ContentScale.internalValueMap = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private LayoutProto.ContentScale(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static LayoutProto.ContentScale forNumber(int v) {
        switch(v) {
            case 0: {
                return LayoutProto.ContentScale.UNSPECIFIED_CONTENT_SCALE;
            }
            case 1: {
                return LayoutProto.ContentScale.FIT;
            }
            case 2: {
                return LayoutProto.ContentScale.CROP;
            }
            case 3: {
                return LayoutProto.ContentScale.FILL_BOUNDS;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // androidx.glance.appwidget.protobuf.c1
    public final int getNumber() {
        if(this == LayoutProto.ContentScale.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can\'t get the number of an unknown enum value.");
        }
        return this.value;
    }

    public static d1 internalGetValueMap() {
        return LayoutProto.ContentScale.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return c.a;
    }

    @Deprecated
    public static LayoutProto.ContentScale valueOf(int v) {
        return LayoutProto.ContentScale.forNumber(v);
    }

    public static LayoutProto.ContentScale valueOf(String s) {
        return (LayoutProto.ContentScale)Enum.valueOf(LayoutProto.ContentScale.class, s);
    }

    public static LayoutProto.ContentScale[] values() {
        return (LayoutProto.ContentScale[])LayoutProto.ContentScale.$VALUES.clone();
    }
}

