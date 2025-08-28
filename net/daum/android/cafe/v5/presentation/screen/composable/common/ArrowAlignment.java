package net.daum.android.cafe.v5.presentation.screen.composable.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/composable/common/ArrowAlignment;", "", "<init>", "(Ljava/lang/String;I)V", "BottomCenter", "TopCenter", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ArrowAlignment extends Enum {
    private static final a $ENTRIES;
    private static final ArrowAlignment[] $VALUES;
    public static final enum ArrowAlignment BottomCenter;
    public static final enum ArrowAlignment TopCenter;

    private static final ArrowAlignment[] $values() [...] // Inlined contents

    static {
        ArrowAlignment.BottomCenter = new ArrowAlignment("BottomCenter", 0);
        ArrowAlignment.TopCenter = new ArrowAlignment("TopCenter", 1);
        ArrowAlignment[] arr_arrowAlignment = {ArrowAlignment.BottomCenter, ArrowAlignment.TopCenter};
        ArrowAlignment.$VALUES = arr_arrowAlignment;
        A.checkNotNullParameter(arr_arrowAlignment, "entries");
        ArrowAlignment.$ENTRIES = new EnumEntriesList(arr_arrowAlignment);
    }

    private ArrowAlignment(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ArrowAlignment.$ENTRIES;
    }

    public static ArrowAlignment valueOf(String s) {
        return (ArrowAlignment)Enum.valueOf(ArrowAlignment.class, s);
    }

    public static ArrowAlignment[] values() {
        return (ArrowAlignment[])ArrowAlignment.$VALUES.clone();
    }
}

