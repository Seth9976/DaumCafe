package kotlin.reflect.jvm.internal.impl.metadata;

import k8.j0;
import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ProtoBuf.Visibility extends Enum implements v {
    private static final ProtoBuf.Visibility[] $VALUES;
    public static final enum ProtoBuf.Visibility INTERNAL;
    public static final enum ProtoBuf.Visibility LOCAL;
    public static final enum ProtoBuf.Visibility PRIVATE;
    public static final enum ProtoBuf.Visibility PRIVATE_TO_THIS;
    public static final enum ProtoBuf.Visibility PROTECTED;
    public static final enum ProtoBuf.Visibility PUBLIC;
    private static w internalValueMap;
    private final int value;

    static {
        ProtoBuf.Visibility.INTERNAL = new ProtoBuf.Visibility("INTERNAL", 0, 0, 0);
        ProtoBuf.Visibility.PRIVATE = new ProtoBuf.Visibility("PRIVATE", 1, 1, 1);
        ProtoBuf.Visibility.PROTECTED = new ProtoBuf.Visibility("PROTECTED", 2, 2, 2);
        ProtoBuf.Visibility.PUBLIC = new ProtoBuf.Visibility("PUBLIC", 3, 3, 3);
        ProtoBuf.Visibility.PRIVATE_TO_THIS = new ProtoBuf.Visibility("PRIVATE_TO_THIS", 4, 4, 4);
        ProtoBuf.Visibility.LOCAL = new ProtoBuf.Visibility("LOCAL", 5, 5, 5);
        ProtoBuf.Visibility.$VALUES = new ProtoBuf.Visibility[]{ProtoBuf.Visibility.INTERNAL, ProtoBuf.Visibility.PRIVATE, ProtoBuf.Visibility.PROTECTED, ProtoBuf.Visibility.PUBLIC, ProtoBuf.Visibility.PRIVATE_TO_THIS, ProtoBuf.Visibility.LOCAL};
        ProtoBuf.Visibility.internalValueMap = new j0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private ProtoBuf.Visibility(String s, int v, int v1, int v2) {
        super(s, v);
        this.value = v2;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.v
    public final int getNumber() {
        return this.value;
    }

    public static ProtoBuf.Visibility valueOf(int v) {
        switch(v) {
            case 0: {
                return ProtoBuf.Visibility.INTERNAL;
            }
            case 1: {
                return ProtoBuf.Visibility.PRIVATE;
            }
            case 2: {
                return ProtoBuf.Visibility.PROTECTED;
            }
            case 3: {
                return ProtoBuf.Visibility.PUBLIC;
            }
            case 4: {
                return ProtoBuf.Visibility.PRIVATE_TO_THIS;
            }
            case 5: {
                return ProtoBuf.Visibility.LOCAL;
            }
            default: {
                return null;
            }
        }
    }

    public static ProtoBuf.Visibility valueOf(String s) {
        return (ProtoBuf.Visibility)Enum.valueOf(ProtoBuf.Visibility.class, s);
    }

    public static ProtoBuf.Visibility[] values() {
        return (ProtoBuf.Visibility[])ProtoBuf.Visibility.$VALUES.clone();
    }
}

