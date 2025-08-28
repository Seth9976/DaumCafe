package net.daum.android.cafe.v5.presentation.screen.composable.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/composable/common/TooltipAlignment;", "", "<init>", "(Ljava/lang/String;I)V", "BottomCenter", "BottomEnd", "TopCenter", "TopEnd", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TooltipAlignment extends Enum {
    private static final a $ENTRIES;
    private static final TooltipAlignment[] $VALUES;
    public static final enum TooltipAlignment BottomCenter;
    public static final enum TooltipAlignment BottomEnd;
    public static final enum TooltipAlignment TopCenter;
    public static final enum TooltipAlignment TopEnd;

    private static final TooltipAlignment[] $values() [...] // Inlined contents

    static {
        TooltipAlignment.BottomCenter = new TooltipAlignment("BottomCenter", 0);
        TooltipAlignment.BottomEnd = new TooltipAlignment("BottomEnd", 1);
        TooltipAlignment.TopCenter = new TooltipAlignment("TopCenter", 2);
        TooltipAlignment.TopEnd = new TooltipAlignment("TopEnd", 3);
        TooltipAlignment[] arr_tooltipAlignment = {TooltipAlignment.BottomCenter, TooltipAlignment.BottomEnd, TooltipAlignment.TopCenter, TooltipAlignment.TopEnd};
        TooltipAlignment.$VALUES = arr_tooltipAlignment;
        A.checkNotNullParameter(arr_tooltipAlignment, "entries");
        TooltipAlignment.$ENTRIES = new EnumEntriesList(arr_tooltipAlignment);
    }

    private TooltipAlignment(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return TooltipAlignment.$ENTRIES;
    }

    public static TooltipAlignment valueOf(String s) {
        return (TooltipAlignment)Enum.valueOf(TooltipAlignment.class, s);
    }

    public static TooltipAlignment[] values() {
        return (TooltipAlignment[])TooltipAlignment.$VALUES.clone();
    }
}

