package kotlin.reflect.jvm.internal.impl.metadata;

import k8.z;
import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ProtoBuf.Modality extends Enum implements v {
    private static final ProtoBuf.Modality[] $VALUES;
    public static final enum ProtoBuf.Modality ABSTRACT;
    public static final enum ProtoBuf.Modality FINAL;
    public static final enum ProtoBuf.Modality OPEN;
    public static final enum ProtoBuf.Modality SEALED;
    private static w internalValueMap;
    private final int value;

    static {
        ProtoBuf.Modality.FINAL = new ProtoBuf.Modality("FINAL", 0, 0, 0);
        ProtoBuf.Modality.OPEN = new ProtoBuf.Modality("OPEN", 1, 1, 1);
        ProtoBuf.Modality.ABSTRACT = new ProtoBuf.Modality("ABSTRACT", 2, 2, 2);
        ProtoBuf.Modality.SEALED = new ProtoBuf.Modality("SEALED", 3, 3, 3);
        ProtoBuf.Modality.$VALUES = new ProtoBuf.Modality[]{ProtoBuf.Modality.FINAL, ProtoBuf.Modality.OPEN, ProtoBuf.Modality.ABSTRACT, ProtoBuf.Modality.SEALED};
        ProtoBuf.Modality.internalValueMap = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private ProtoBuf.Modality(String s, int v, int v1, int v2) {
        super(s, v);
        this.value = v2;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.v
    public final int getNumber() {
        return this.value;
    }

    public static ProtoBuf.Modality valueOf(int v) {
        switch(v) {
            case 0: {
                return ProtoBuf.Modality.FINAL;
            }
            case 1: {
                return ProtoBuf.Modality.OPEN;
            }
            case 2: {
                return ProtoBuf.Modality.ABSTRACT;
            }
            case 3: {
                return ProtoBuf.Modality.SEALED;
            }
            default: {
                return null;
            }
        }
    }

    public static ProtoBuf.Modality valueOf(String s) {
        return (ProtoBuf.Modality)Enum.valueOf(ProtoBuf.Modality.class, s);
    }

    public static ProtoBuf.Modality[] values() {
        return (ProtoBuf.Modality[])ProtoBuf.Modality.$VALUES.clone();
    }
}

