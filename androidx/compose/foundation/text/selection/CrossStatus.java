package androidx.compose.foundation.text.selection;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/selection/CrossStatus;", "", "(Ljava/lang/String;I)V", "CROSSED", "NOT_CROSSED", "COLLAPSED", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class CrossStatus extends Enum {
    private static final CrossStatus[] $VALUES;
    public static final enum CrossStatus COLLAPSED;
    public static final enum CrossStatus CROSSED;
    public static final enum CrossStatus NOT_CROSSED;

    private static final CrossStatus[] $values() [...] // Inlined contents

    static {
        CrossStatus.CROSSED = new CrossStatus("CROSSED", 0);
        CrossStatus.NOT_CROSSED = new CrossStatus("NOT_CROSSED", 1);
        CrossStatus.COLLAPSED = new CrossStatus("COLLAPSED", 2);
        CrossStatus.$VALUES = new CrossStatus[]{CrossStatus.CROSSED, CrossStatus.NOT_CROSSED, CrossStatus.COLLAPSED};
    }

    private CrossStatus(String s, int v) {
        super(s, v);
    }

    public static CrossStatus valueOf(String s) {
        return (CrossStatus)Enum.valueOf(CrossStatus.class, s);
    }

    public static CrossStatus[] values() {
        return (CrossStatus[])CrossStatus.$VALUES.clone();
    }
}

