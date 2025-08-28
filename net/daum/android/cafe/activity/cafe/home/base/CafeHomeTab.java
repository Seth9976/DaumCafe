package net.daum.android.cafe.activity.cafe.home.base;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeTab;", "", "<init>", "(Ljava/lang/String;I)V", "Latest", "Popular", "Gallery", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeHomeTab extends Enum {
    private static final a $ENTRIES;
    private static final CafeHomeTab[] $VALUES;
    public static final enum CafeHomeTab Gallery;
    public static final enum CafeHomeTab Latest;
    public static final enum CafeHomeTab Popular;

    private static final CafeHomeTab[] $values() [...] // Inlined contents

    static {
        CafeHomeTab.Latest = new CafeHomeTab("Latest", 0);
        CafeHomeTab.Popular = new CafeHomeTab("Popular", 1);
        CafeHomeTab.Gallery = new CafeHomeTab("Gallery", 2);
        CafeHomeTab[] arr_cafeHomeTab = {CafeHomeTab.Latest, CafeHomeTab.Popular, CafeHomeTab.Gallery};
        CafeHomeTab.$VALUES = arr_cafeHomeTab;
        A.checkNotNullParameter(arr_cafeHomeTab, "entries");
        CafeHomeTab.$ENTRIES = new EnumEntriesList(arr_cafeHomeTab);
    }

    private CafeHomeTab(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CafeHomeTab.$ENTRIES;
    }

    public static CafeHomeTab valueOf(String s) {
        return (CafeHomeTab)Enum.valueOf(CafeHomeTab.class, s);
    }

    public static CafeHomeTab[] values() {
        return (CafeHomeTab[])CafeHomeTab.$VALUES.clone();
    }
}

