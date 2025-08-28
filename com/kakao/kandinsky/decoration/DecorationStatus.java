package com.kakao.kandinsky.decoration;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/kandinsky/decoration/DecorationStatus;", "", "(Ljava/lang/String;I)V", "Selected", "Enabled", "Disabled", "OnlyView", "decoration_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DecorationStatus extends Enum {
    private static final a $ENTRIES;
    private static final DecorationStatus[] $VALUES;
    public static final enum DecorationStatus Disabled;
    public static final enum DecorationStatus Enabled;
    public static final enum DecorationStatus OnlyView;
    public static final enum DecorationStatus Selected;

    private static final DecorationStatus[] $values() [...] // Inlined contents

    static {
        DecorationStatus.Selected = new DecorationStatus("Selected", 0);
        DecorationStatus.Enabled = new DecorationStatus("Enabled", 1);
        DecorationStatus.Disabled = new DecorationStatus("Disabled", 2);
        DecorationStatus.OnlyView = new DecorationStatus("OnlyView", 3);
        DecorationStatus[] arr_decorationStatus = {DecorationStatus.Selected, DecorationStatus.Enabled, DecorationStatus.Disabled, DecorationStatus.OnlyView};
        DecorationStatus.$VALUES = arr_decorationStatus;
        A.checkNotNullParameter(arr_decorationStatus, "entries");
        DecorationStatus.$ENTRIES = new EnumEntriesList(arr_decorationStatus);
    }

    private DecorationStatus(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return DecorationStatus.$ENTRIES;
    }

    public static DecorationStatus valueOf(String s) {
        return (DecorationStatus)Enum.valueOf(DecorationStatus.class, s);
    }

    public static DecorationStatus[] values() {
        return (DecorationStatus[])DecorationStatus.$VALUES.clone();
    }
}

