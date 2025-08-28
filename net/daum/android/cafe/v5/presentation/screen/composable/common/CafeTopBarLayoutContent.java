package net.daum.android.cafe.v5.presentation.screen.composable.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/composable/common/CafeTopBarLayoutContent;", "", "<init>", "(Ljava/lang/String;I)V", "Pinned", "Collapsing", "TopBar", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeTopBarLayoutContent extends Enum {
    private static final a $ENTRIES;
    private static final CafeTopBarLayoutContent[] $VALUES;
    public static final enum CafeTopBarLayoutContent Collapsing;
    public static final enum CafeTopBarLayoutContent Pinned;
    public static final enum CafeTopBarLayoutContent TopBar;

    private static final CafeTopBarLayoutContent[] $values() [...] // Inlined contents

    static {
        CafeTopBarLayoutContent.Pinned = new CafeTopBarLayoutContent("Pinned", 0);
        CafeTopBarLayoutContent.Collapsing = new CafeTopBarLayoutContent("Collapsing", 1);
        CafeTopBarLayoutContent.TopBar = new CafeTopBarLayoutContent("TopBar", 2);
        CafeTopBarLayoutContent[] arr_cafeTopBarLayoutContent = {CafeTopBarLayoutContent.Pinned, CafeTopBarLayoutContent.Collapsing, CafeTopBarLayoutContent.TopBar};
        CafeTopBarLayoutContent.$VALUES = arr_cafeTopBarLayoutContent;
        A.checkNotNullParameter(arr_cafeTopBarLayoutContent, "entries");
        CafeTopBarLayoutContent.$ENTRIES = new EnumEntriesList(arr_cafeTopBarLayoutContent);
    }

    private CafeTopBarLayoutContent(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CafeTopBarLayoutContent.$ENTRIES;
    }

    public static CafeTopBarLayoutContent valueOf(String s) {
        return (CafeTopBarLayoutContent)Enum.valueOf(CafeTopBarLayoutContent.class, s);
    }

    public static CafeTopBarLayoutContent[] values() {
        return (CafeTopBarLayoutContent[])CafeTopBarLayoutContent.$VALUES.clone();
    }
}

