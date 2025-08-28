package androidx.compose.material3;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/TabSlots;", "", "(Ljava/lang/String;I)V", "Tabs", "Divider", "Indicator", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class TabSlots extends Enum {
    private static final TabSlots[] $VALUES;
    public static final enum TabSlots Divider;
    public static final enum TabSlots Indicator;
    public static final enum TabSlots Tabs;

    private static final TabSlots[] $values() [...] // Inlined contents

    static {
        TabSlots.Tabs = new TabSlots("Tabs", 0);
        TabSlots.Divider = new TabSlots("Divider", 1);
        TabSlots.Indicator = new TabSlots("Indicator", 2);
        TabSlots.$VALUES = new TabSlots[]{TabSlots.Tabs, TabSlots.Divider, TabSlots.Indicator};
    }

    private TabSlots(String s, int v) {
        super(s, v);
    }

    public static TabSlots valueOf(String s) {
        return (TabSlots)Enum.valueOf(TabSlots.class, s);
    }

    public static TabSlots[] values() {
        return (TabSlots[])TabSlots.$VALUES.clone();
    }
}

