package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/text/input/internal/WedgeAffinity;", "", "(Ljava/lang/String;I)V", "Start", "End", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class WedgeAffinity extends Enum {
    private static final WedgeAffinity[] $VALUES;
    public static final enum WedgeAffinity End;
    public static final enum WedgeAffinity Start;

    private static final WedgeAffinity[] $values() [...] // Inlined contents

    static {
        WedgeAffinity.Start = new WedgeAffinity("Start", 0);
        WedgeAffinity.End = new WedgeAffinity("End", 1);
        WedgeAffinity.$VALUES = new WedgeAffinity[]{WedgeAffinity.Start, WedgeAffinity.End};
    }

    private WedgeAffinity(String s, int v) {
        super(s, v);
    }

    public static WedgeAffinity valueOf(String s) {
        return (WedgeAffinity)Enum.valueOf(WedgeAffinity.class, s);
    }

    public static WedgeAffinity[] values() {
        return (WedgeAffinity[])WedgeAffinity.$VALUES.clone();
    }
}

