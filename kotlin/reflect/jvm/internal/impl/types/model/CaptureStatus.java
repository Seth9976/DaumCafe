package kotlin.reflect.jvm.internal.impl.types.model;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class CaptureStatus extends Enum {
    private static final CaptureStatus[] $VALUES;
    public static final enum CaptureStatus FOR_INCORPORATION;
    public static final enum CaptureStatus FOR_SUBTYPING;
    public static final enum CaptureStatus FROM_EXPRESSION;

    private static final CaptureStatus[] $values() [...] // Inlined contents

    static {
        CaptureStatus.FOR_SUBTYPING = new CaptureStatus("FOR_SUBTYPING", 0);
        CaptureStatus.FOR_INCORPORATION = new CaptureStatus("FOR_INCORPORATION", 1);
        CaptureStatus.FROM_EXPRESSION = new CaptureStatus("FROM_EXPRESSION", 2);
        CaptureStatus.$VALUES = new CaptureStatus[]{CaptureStatus.FOR_SUBTYPING, CaptureStatus.FOR_INCORPORATION, CaptureStatus.FROM_EXPRESSION};
    }

    private CaptureStatus(String s, int v) {
        super(s, v);
    }

    public static CaptureStatus valueOf(String s) {
        return (CaptureStatus)Enum.valueOf(CaptureStatus.class, s);
    }

    public static CaptureStatus[] values() {
        return (CaptureStatus[])CaptureStatus.$VALUES.clone();
    }
}

