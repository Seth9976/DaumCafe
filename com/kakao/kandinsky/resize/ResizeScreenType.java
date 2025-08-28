package com.kakao.kandinsky.resize;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/resize/ResizeScreenType;", "", "(Ljava/lang/String;I)V", "Default", "Custom", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ResizeScreenType extends Enum {
    private static final a $ENTRIES;
    private static final ResizeScreenType[] $VALUES;
    public static final enum ResizeScreenType Custom;
    public static final enum ResizeScreenType Default;

    private static final ResizeScreenType[] $values() [...] // Inlined contents

    static {
        ResizeScreenType.Default = new ResizeScreenType("Default", 0);
        ResizeScreenType.Custom = new ResizeScreenType("Custom", 1);
        ResizeScreenType[] arr_resizeScreenType = {ResizeScreenType.Default, ResizeScreenType.Custom};
        ResizeScreenType.$VALUES = arr_resizeScreenType;
        A.checkNotNullParameter(arr_resizeScreenType, "entries");
        ResizeScreenType.$ENTRIES = new EnumEntriesList(arr_resizeScreenType);
    }

    private ResizeScreenType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ResizeScreenType.$ENTRIES;
    }

    public static ResizeScreenType valueOf(String s) {
        return (ResizeScreenType)Enum.valueOf(ResizeScreenType.class, s);
    }

    public static ResizeScreenType[] values() {
        return (ResizeScreenType[])ResizeScreenType.$VALUES.clone();
    }
}

