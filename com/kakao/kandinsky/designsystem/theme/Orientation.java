package com.kakao.kandinsky.designsystem.theme;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/designsystem/theme/Orientation;", "", "(Ljava/lang/String;I)V", "Portrait", "Landscape", "designsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class Orientation extends Enum {
    private static final a $ENTRIES;
    private static final Orientation[] $VALUES;
    public static final enum Orientation Landscape;
    public static final enum Orientation Portrait;

    private static final Orientation[] $values() [...] // Inlined contents

    static {
        Orientation.Portrait = new Orientation("Portrait", 0);
        Orientation.Landscape = new Orientation("Landscape", 1);
        Orientation[] arr_orientation = {Orientation.Portrait, Orientation.Landscape};
        Orientation.$VALUES = arr_orientation;
        A.checkNotNullParameter(arr_orientation, "entries");
        Orientation.$ENTRIES = new EnumEntriesList(arr_orientation);
    }

    private Orientation(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return Orientation.$ENTRIES;
    }

    public static Orientation valueOf(String s) {
        return (Orientation)Enum.valueOf(Orientation.class, s);
    }

    public static Orientation[] values() {
        return (Orientation[])Orientation.$VALUES.clone();
    }
}

