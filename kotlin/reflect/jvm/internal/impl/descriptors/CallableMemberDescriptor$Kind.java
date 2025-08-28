package kotlin.reflect.jvm.internal.impl.descriptors;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class CallableMemberDescriptor.Kind extends Enum {
    private static final CallableMemberDescriptor.Kind[] $VALUES;
    public static final enum CallableMemberDescriptor.Kind DECLARATION;
    public static final enum CallableMemberDescriptor.Kind DELEGATION;
    public static final enum CallableMemberDescriptor.Kind FAKE_OVERRIDE;
    public static final enum CallableMemberDescriptor.Kind SYNTHESIZED;

    static {
        CallableMemberDescriptor.Kind.DECLARATION = new CallableMemberDescriptor.Kind("DECLARATION", 0);
        CallableMemberDescriptor.Kind.FAKE_OVERRIDE = new CallableMemberDescriptor.Kind("FAKE_OVERRIDE", 1);
        CallableMemberDescriptor.Kind.DELEGATION = new CallableMemberDescriptor.Kind("DELEGATION", 2);
        CallableMemberDescriptor.Kind.SYNTHESIZED = new CallableMemberDescriptor.Kind("SYNTHESIZED", 3);
        CallableMemberDescriptor.Kind.$VALUES = new CallableMemberDescriptor.Kind[]{CallableMemberDescriptor.Kind.DECLARATION, CallableMemberDescriptor.Kind.FAKE_OVERRIDE, CallableMemberDescriptor.Kind.DELEGATION, CallableMemberDescriptor.Kind.SYNTHESIZED};
    }

    private CallableMemberDescriptor.Kind(String s, int v) {
        super(s, v);
    }

    public boolean isReal() {
        return this != CallableMemberDescriptor.Kind.FAKE_OVERRIDE;
    }

    public static CallableMemberDescriptor.Kind valueOf(String s) {
        return (CallableMemberDescriptor.Kind)Enum.valueOf(CallableMemberDescriptor.Kind.class, s);
    }

    public static CallableMemberDescriptor.Kind[] values() {
        return (CallableMemberDescriptor.Kind[])CallableMemberDescriptor.Kind.$VALUES.clone();
    }
}

