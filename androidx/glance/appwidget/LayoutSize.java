package androidx.glance.appwidget;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/glance/appwidget/LayoutSize;", "", "(Ljava/lang/String;I)V", "Wrap", "Fixed", "Expand", "MatchParent", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class LayoutSize extends Enum {
    private static final LayoutSize[] $VALUES;
    public static final enum LayoutSize Expand;
    public static final enum LayoutSize Fixed;
    public static final enum LayoutSize MatchParent;
    public static final enum LayoutSize Wrap;

    private static final LayoutSize[] $values() [...] // Inlined contents

    static {
        LayoutSize.Wrap = new LayoutSize("Wrap", 0);
        LayoutSize.Fixed = new LayoutSize("Fixed", 1);
        LayoutSize.Expand = new LayoutSize("Expand", 2);
        LayoutSize.MatchParent = new LayoutSize("MatchParent", 3);
        LayoutSize.$VALUES = new LayoutSize[]{LayoutSize.Wrap, LayoutSize.Fixed, LayoutSize.Expand, LayoutSize.MatchParent};
    }

    private LayoutSize(String s, int v) {
        super(s, v);
    }

    public static LayoutSize valueOf(String s) {
        return (LayoutSize)Enum.valueOf(LayoutSize.class, s);
    }

    public static LayoutSize[] values() {
        return (LayoutSize[])LayoutSize.$VALUES.clone();
    }
}

