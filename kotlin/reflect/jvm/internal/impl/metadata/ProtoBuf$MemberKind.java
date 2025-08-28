package kotlin.reflect.jvm.internal.impl.metadata;

import k8.y;
import kotlin.reflect.jvm.internal.impl.protobuf.v;
import kotlin.reflect.jvm.internal.impl.protobuf.w;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ProtoBuf.MemberKind extends Enum implements v {
    private static final ProtoBuf.MemberKind[] $VALUES;
    public static final enum ProtoBuf.MemberKind DECLARATION;
    public static final enum ProtoBuf.MemberKind DELEGATION;
    public static final enum ProtoBuf.MemberKind FAKE_OVERRIDE;
    public static final enum ProtoBuf.MemberKind SYNTHESIZED;
    private static w internalValueMap;
    private final int value;

    static {
        ProtoBuf.MemberKind.DECLARATION = new ProtoBuf.MemberKind("DECLARATION", 0, 0, 0);
        ProtoBuf.MemberKind.FAKE_OVERRIDE = new ProtoBuf.MemberKind("FAKE_OVERRIDE", 1, 1, 1);
        ProtoBuf.MemberKind.DELEGATION = new ProtoBuf.MemberKind("DELEGATION", 2, 2, 2);
        ProtoBuf.MemberKind.SYNTHESIZED = new ProtoBuf.MemberKind("SYNTHESIZED", 3, 3, 3);
        ProtoBuf.MemberKind.$VALUES = new ProtoBuf.MemberKind[]{ProtoBuf.MemberKind.DECLARATION, ProtoBuf.MemberKind.FAKE_OVERRIDE, ProtoBuf.MemberKind.DELEGATION, ProtoBuf.MemberKind.SYNTHESIZED};
        ProtoBuf.MemberKind.internalValueMap = new y();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private ProtoBuf.MemberKind(String s, int v, int v1, int v2) {
        super(s, v);
        this.value = v2;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.v
    public final int getNumber() {
        return this.value;
    }

    public static ProtoBuf.MemberKind valueOf(int v) {
        switch(v) {
            case 0: {
                return ProtoBuf.MemberKind.DECLARATION;
            }
            case 1: {
                return ProtoBuf.MemberKind.FAKE_OVERRIDE;
            }
            case 2: {
                return ProtoBuf.MemberKind.DELEGATION;
            }
            case 3: {
                return ProtoBuf.MemberKind.SYNTHESIZED;
            }
            default: {
                return null;
            }
        }
    }

    public static ProtoBuf.MemberKind valueOf(String s) {
        return (ProtoBuf.MemberKind)Enum.valueOf(ProtoBuf.MemberKind.class, s);
    }

    public static ProtoBuf.MemberKind[] values() {
        return (ProtoBuf.MemberKind[])ProtoBuf.MemberKind.$VALUES.clone();
    }
}

