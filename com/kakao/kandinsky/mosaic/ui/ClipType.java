package com.kakao.kandinsky.mosaic.ui;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/mosaic/ui/ClipType;", "", "(Ljava/lang/String;I)V", "Circle", "Rectangle", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
final class ClipType extends Enum {
    private static final a $ENTRIES;
    private static final ClipType[] $VALUES;
    public static final enum ClipType Circle;
    public static final enum ClipType Rectangle;

    private static final ClipType[] $values() [...] // Inlined contents

    static {
        ClipType.Circle = new ClipType("Circle", 0);
        ClipType.Rectangle = new ClipType("Rectangle", 1);
        ClipType[] arr_clipType = {ClipType.Circle, ClipType.Rectangle};
        ClipType.$VALUES = arr_clipType;
        A.checkNotNullParameter(arr_clipType, "entries");
        ClipType.$ENTRIES = new EnumEntriesList(arr_clipType);
    }

    private ClipType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ClipType.$ENTRIES;
    }

    public static ClipType valueOf(String s) {
        return (ClipType)Enum.valueOf(ClipType.class, s);
    }

    public static ClipType[] values() {
        return (ClipType[])ClipType.$VALUES.clone();
    }
}

