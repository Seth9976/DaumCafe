package net.daum.android.cafe.util.setting;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/util/setting/MyCafeTab;", "", "<init>", "(Ljava/lang/String;I)V", "CAFE", "BOARD", "FRIEND", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyCafeTab extends Enum {
    private static final a $ENTRIES;
    private static final MyCafeTab[] $VALUES;
    public static final enum MyCafeTab BOARD;
    public static final enum MyCafeTab CAFE;
    public static final m Companion;
    public static final enum MyCafeTab FRIEND;

    private static final MyCafeTab[] $values() [...] // Inlined contents

    static {
        MyCafeTab.CAFE = new MyCafeTab("CAFE", 0);
        MyCafeTab.BOARD = new MyCafeTab("BOARD", 1);
        MyCafeTab.FRIEND = new MyCafeTab("FRIEND", 2);
        MyCafeTab[] arr_myCafeTab = {MyCafeTab.CAFE, MyCafeTab.BOARD, MyCafeTab.FRIEND};
        MyCafeTab.$VALUES = arr_myCafeTab;
        A.checkNotNullParameter(arr_myCafeTab, "entries");
        MyCafeTab.$ENTRIES = new EnumEntriesList(arr_myCafeTab);
        MyCafeTab.Companion = new m(null);
    }

    private MyCafeTab(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return MyCafeTab.$ENTRIES;
    }

    public static MyCafeTab valueOf(String s) {
        return (MyCafeTab)Enum.valueOf(MyCafeTab.class, s);
    }

    public static MyCafeTab[] values() {
        return (MyCafeTab[])MyCafeTab.$VALUES.clone();
    }
}

