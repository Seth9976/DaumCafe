package com.kakao.kandinsky.crop.contract;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/FlipType;", "", "(Ljava/lang/String;I)V", "Horizontal", "Vertical", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FlipType extends Enum {
    private static final a $ENTRIES;
    private static final FlipType[] $VALUES;
    public static final enum FlipType Horizontal;
    public static final enum FlipType Vertical;

    private static final FlipType[] $values() [...] // Inlined contents

    static {
        FlipType.Horizontal = new FlipType("Horizontal", 0);
        FlipType.Vertical = new FlipType("Vertical", 1);
        FlipType[] arr_flipType = {FlipType.Horizontal, FlipType.Vertical};
        FlipType.$VALUES = arr_flipType;
        A.checkNotNullParameter(arr_flipType, "entries");
        FlipType.$ENTRIES = new EnumEntriesList(arr_flipType);
    }

    private FlipType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return FlipType.$ENTRIES;
    }

    public static FlipType valueOf(String s) {
        return (FlipType)Enum.valueOf(FlipType.class, s);
    }

    public static FlipType[] values() {
        return (FlipType[])FlipType.$VALUES.clone();
    }
}

