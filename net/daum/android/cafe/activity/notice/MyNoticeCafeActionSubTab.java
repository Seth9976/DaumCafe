package net.daum.android.cafe.activity.notice;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/notice/MyNoticeCafeActionSubTab;", "", "<init>", "(Ljava/lang/String;I)V", "Action", "NewComment", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyNoticeCafeActionSubTab extends Enum {
    private static final a $ENTRIES;
    private static final MyNoticeCafeActionSubTab[] $VALUES;
    public static final enum MyNoticeCafeActionSubTab Action;
    public static final j Companion;
    public static final enum MyNoticeCafeActionSubTab NewComment;

    private static final MyNoticeCafeActionSubTab[] $values() [...] // Inlined contents

    static {
        MyNoticeCafeActionSubTab.Action = new MyNoticeCafeActionSubTab("Action", 0);
        MyNoticeCafeActionSubTab.NewComment = new MyNoticeCafeActionSubTab("NewComment", 1);
        MyNoticeCafeActionSubTab[] arr_myNoticeCafeActionSubTab = {MyNoticeCafeActionSubTab.Action, MyNoticeCafeActionSubTab.NewComment};
        MyNoticeCafeActionSubTab.$VALUES = arr_myNoticeCafeActionSubTab;
        A.checkNotNullParameter(arr_myNoticeCafeActionSubTab, "entries");
        MyNoticeCafeActionSubTab.$ENTRIES = new EnumEntriesList(arr_myNoticeCafeActionSubTab);
        MyNoticeCafeActionSubTab.Companion = new j(null);
    }

    private MyNoticeCafeActionSubTab(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return MyNoticeCafeActionSubTab.$ENTRIES;
    }

    public static MyNoticeCafeActionSubTab valueOf(String s) {
        return (MyNoticeCafeActionSubTab)Enum.valueOf(MyNoticeCafeActionSubTab.class, s);
    }

    public static MyNoticeCafeActionSubTab[] values() {
        return (MyNoticeCafeActionSubTab[])MyNoticeCafeActionSubTab.$VALUES.clone();
    }
}

