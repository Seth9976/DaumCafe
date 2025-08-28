package com.kakao.kandinsky.decoration;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/kandinsky/decoration/DecorationVisibility;", "", "(Ljava/lang/String;I)V", "Visible", "Dimmed", "Gone", "decoration_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DecorationVisibility extends Enum {
    private static final a $ENTRIES;
    private static final DecorationVisibility[] $VALUES;
    public static final enum DecorationVisibility Dimmed;
    public static final enum DecorationVisibility Gone;
    public static final enum DecorationVisibility Visible;

    private static final DecorationVisibility[] $values() [...] // Inlined contents

    static {
        DecorationVisibility.Visible = new DecorationVisibility("Visible", 0);
        DecorationVisibility.Dimmed = new DecorationVisibility("Dimmed", 1);
        DecorationVisibility.Gone = new DecorationVisibility("Gone", 2);
        DecorationVisibility[] arr_decorationVisibility = {DecorationVisibility.Visible, DecorationVisibility.Dimmed, DecorationVisibility.Gone};
        DecorationVisibility.$VALUES = arr_decorationVisibility;
        A.checkNotNullParameter(arr_decorationVisibility, "entries");
        DecorationVisibility.$ENTRIES = new EnumEntriesList(arr_decorationVisibility);
    }

    private DecorationVisibility(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return DecorationVisibility.$ENTRIES;
    }

    public static DecorationVisibility valueOf(String s) {
        return (DecorationVisibility)Enum.valueOf(DecorationVisibility.class, s);
    }

    public static DecorationVisibility[] values() {
        return (DecorationVisibility[])DecorationVisibility.$VALUES.clone();
    }
}

