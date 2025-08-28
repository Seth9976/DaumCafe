package net.daum.android.cafe.v5.presentation.screen.composable.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/composable/common/CafeScaffoldLayoutContent;", "", "<init>", "(Ljava/lang/String;I)V", "TopBar", "Content", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
final class CafeScaffoldLayoutContent extends Enum {
    private static final a $ENTRIES;
    private static final CafeScaffoldLayoutContent[] $VALUES;
    public static final enum CafeScaffoldLayoutContent Content;
    public static final enum CafeScaffoldLayoutContent TopBar;

    private static final CafeScaffoldLayoutContent[] $values() [...] // Inlined contents

    static {
        CafeScaffoldLayoutContent.TopBar = new CafeScaffoldLayoutContent("TopBar", 0);
        CafeScaffoldLayoutContent.Content = new CafeScaffoldLayoutContent("Content", 1);
        CafeScaffoldLayoutContent[] arr_cafeScaffoldLayoutContent = {CafeScaffoldLayoutContent.TopBar, CafeScaffoldLayoutContent.Content};
        CafeScaffoldLayoutContent.$VALUES = arr_cafeScaffoldLayoutContent;
        A.checkNotNullParameter(arr_cafeScaffoldLayoutContent, "entries");
        CafeScaffoldLayoutContent.$ENTRIES = new EnumEntriesList(arr_cafeScaffoldLayoutContent);
    }

    private CafeScaffoldLayoutContent(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CafeScaffoldLayoutContent.$ENTRIES;
    }

    public static CafeScaffoldLayoutContent valueOf(String s) {
        return (CafeScaffoldLayoutContent)Enum.valueOf(CafeScaffoldLayoutContent.class, s);
    }

    public static CafeScaffoldLayoutContent[] values() {
        return (CafeScaffoldLayoutContent[])CafeScaffoldLayoutContent.$VALUES.clone();
    }
}

