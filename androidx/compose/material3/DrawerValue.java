package androidx.compose.material3;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/material3/DrawerValue;", "", "(Ljava/lang/String;I)V", "Closed", "Open", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class DrawerValue extends Enum {
    private static final DrawerValue[] $VALUES;
    public static final enum DrawerValue Closed;
    public static final enum DrawerValue Open;

    private static final DrawerValue[] $values() [...] // Inlined contents

    static {
        DrawerValue.Closed = new DrawerValue("Closed", 0);
        DrawerValue.Open = new DrawerValue("Open", 1);
        DrawerValue.$VALUES = new DrawerValue[]{DrawerValue.Closed, DrawerValue.Open};
    }

    private DrawerValue(String s, int v) {
        super(s, v);
    }

    public static DrawerValue valueOf(String s) {
        return (DrawerValue)Enum.valueOf(DrawerValue.class, s);
    }

    public static DrawerValue[] values() {
        return (DrawerValue[])DrawerValue.$VALUES.clone();
    }
}

