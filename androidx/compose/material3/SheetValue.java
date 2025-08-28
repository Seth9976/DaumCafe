package androidx.compose.material3;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/SheetValue;", "", "(Ljava/lang/String;I)V", "Hidden", "Expanded", "PartiallyExpanded", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class SheetValue extends Enum {
    private static final SheetValue[] $VALUES;
    public static final enum SheetValue Expanded;
    public static final enum SheetValue Hidden;
    public static final enum SheetValue PartiallyExpanded;

    private static final SheetValue[] $values() [...] // Inlined contents

    static {
        SheetValue.Hidden = new SheetValue("Hidden", 0);
        SheetValue.Expanded = new SheetValue("Expanded", 1);
        SheetValue.PartiallyExpanded = new SheetValue("PartiallyExpanded", 2);
        SheetValue.$VALUES = new SheetValue[]{SheetValue.Hidden, SheetValue.Expanded, SheetValue.PartiallyExpanded};
    }

    private SheetValue(String s, int v) {
        super(s, v);
    }

    public static SheetValue valueOf(String s) {
        return (SheetValue)Enum.valueOf(SheetValue.class, s);
    }

    public static SheetValue[] values() {
        return (SheetValue[])SheetValue.$VALUES.clone();
    }
}

