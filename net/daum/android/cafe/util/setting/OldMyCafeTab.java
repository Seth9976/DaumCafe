package net.daum.android.cafe.util.setting;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/util/setting/OldMyCafeTab;", "", "<init>", "(Ljava/lang/String;I)V", "CAFE", "BOARD", "FRIEND", "BOOKMARK", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OldMyCafeTab extends Enum {
    private static final a $ENTRIES;
    private static final OldMyCafeTab[] $VALUES;
    public static final enum OldMyCafeTab BOARD;
    public static final enum OldMyCafeTab BOOKMARK;
    public static final enum OldMyCafeTab CAFE;
    public static final n Companion;
    public static final enum OldMyCafeTab FRIEND;

    private static final OldMyCafeTab[] $values() [...] // Inlined contents

    static {
        OldMyCafeTab.CAFE = new OldMyCafeTab("CAFE", 0);
        OldMyCafeTab.BOARD = new OldMyCafeTab("BOARD", 1);
        OldMyCafeTab.FRIEND = new OldMyCafeTab("FRIEND", 2);
        OldMyCafeTab.BOOKMARK = new OldMyCafeTab("BOOKMARK", 3);
        OldMyCafeTab[] arr_oldMyCafeTab = {OldMyCafeTab.CAFE, OldMyCafeTab.BOARD, OldMyCafeTab.FRIEND, OldMyCafeTab.BOOKMARK};
        OldMyCafeTab.$VALUES = arr_oldMyCafeTab;
        A.checkNotNullParameter(arr_oldMyCafeTab, "entries");
        OldMyCafeTab.$ENTRIES = new EnumEntriesList(arr_oldMyCafeTab);
        OldMyCafeTab.Companion = new n(null);
    }

    private OldMyCafeTab(String s, int v) {
        super(s, v);
    }

    public static final OldMyCafeTab get(int v) {
        return OldMyCafeTab.Companion.get(v);
    }

    public static a getEntries() {
        return OldMyCafeTab.$ENTRIES;
    }

    public static OldMyCafeTab valueOf(String s) {
        return (OldMyCafeTab)Enum.valueOf(OldMyCafeTab.class, s);
    }

    public static OldMyCafeTab[] values() {
        return (OldMyCafeTab[])OldMyCafeTab.$VALUES.clone();
    }
}

