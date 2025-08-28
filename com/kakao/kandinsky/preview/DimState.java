package com.kakao.kandinsky.preview;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/kandinsky/preview/DimState;", "", "(Ljava/lang/String;I)V", "None", "Image", "Decoration", "preview_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DimState extends Enum {
    private static final a $ENTRIES;
    private static final DimState[] $VALUES;
    public static final enum DimState Decoration;
    public static final enum DimState Image;
    public static final enum DimState None;

    private static final DimState[] $values() [...] // Inlined contents

    static {
        DimState.None = new DimState("None", 0);
        DimState.Image = new DimState("Image", 1);
        DimState.Decoration = new DimState("Decoration", 2);
        DimState[] arr_dimState = {DimState.None, DimState.Image, DimState.Decoration};
        DimState.$VALUES = arr_dimState;
        A.checkNotNullParameter(arr_dimState, "entries");
        DimState.$ENTRIES = new EnumEntriesList(arr_dimState);
    }

    private DimState(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return DimState.$ENTRIES;
    }

    public static DimState valueOf(String s) {
        return (DimState)Enum.valueOf(DimState.class, s);
    }

    public static DimState[] values() {
        return (DimState[])DimState.$VALUES.clone();
    }
}

