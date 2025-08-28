package androidx.compose.material3;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/material3/LayoutId;", "", "(Ljava/lang/String;I)V", "Selector", "InnerCircle", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class LayoutId extends Enum {
    private static final LayoutId[] $VALUES;
    public static final enum LayoutId InnerCircle;
    public static final enum LayoutId Selector;

    private static final LayoutId[] $values() [...] // Inlined contents

    static {
        LayoutId.Selector = new LayoutId("Selector", 0);
        LayoutId.InnerCircle = new LayoutId("InnerCircle", 1);
        LayoutId.$VALUES = new LayoutId[]{LayoutId.Selector, LayoutId.InnerCircle};
    }

    private LayoutId(String s, int v) {
        super(s, v);
    }

    public static LayoutId valueOf(String s) {
        return (LayoutId)Enum.valueOf(LayoutId.class, s);
    }

    public static LayoutId[] values() {
        return (LayoutId[])LayoutId.$VALUES.clone();
    }
}

