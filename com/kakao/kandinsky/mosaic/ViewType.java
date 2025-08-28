package com.kakao.kandinsky.mosaic;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/mosaic/ViewType;", "", "(Ljava/lang/String;I)V", "Mosaic", "Blur", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ViewType extends Enum {
    private static final a $ENTRIES;
    private static final ViewType[] $VALUES;
    public static final enum ViewType Blur;
    public static final enum ViewType Mosaic;

    private static final ViewType[] $values() [...] // Inlined contents

    static {
        ViewType.Mosaic = new ViewType("Mosaic", 0);
        ViewType.Blur = new ViewType("Blur", 1);
        ViewType[] arr_viewType = {ViewType.Mosaic, ViewType.Blur};
        ViewType.$VALUES = arr_viewType;
        A.checkNotNullParameter(arr_viewType, "entries");
        ViewType.$ENTRIES = new EnumEntriesList(arr_viewType);
    }

    private ViewType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ViewType.$ENTRIES;
    }

    public static ViewType valueOf(String s) {
        return (ViewType)Enum.valueOf(ViewType.class, s);
    }

    public static ViewType[] values() {
        return (ViewType[])ViewType.$VALUES.clone();
    }
}

