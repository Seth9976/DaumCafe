package net.daum.android.cafe.util.setting;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/util/setting/MyFeedTab;", "", "<init>", "(Ljava/lang/String;I)V", "SUBSCRIBE", "BOOKMARK", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyFeedTab extends Enum {
    private static final a $ENTRIES;
    private static final MyFeedTab[] $VALUES;
    public static final enum MyFeedTab BOOKMARK;
    public static final enum MyFeedTab SUBSCRIBE;

    private static final MyFeedTab[] $values() [...] // Inlined contents

    static {
        MyFeedTab.SUBSCRIBE = new MyFeedTab("SUBSCRIBE", 0);
        MyFeedTab.BOOKMARK = new MyFeedTab("BOOKMARK", 1);
        MyFeedTab[] arr_myFeedTab = {MyFeedTab.SUBSCRIBE, MyFeedTab.BOOKMARK};
        MyFeedTab.$VALUES = arr_myFeedTab;
        A.checkNotNullParameter(arr_myFeedTab, "entries");
        MyFeedTab.$ENTRIES = new EnumEntriesList(arr_myFeedTab);
    }

    private MyFeedTab(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return MyFeedTab.$ENTRIES;
    }

    public static MyFeedTab valueOf(String s) {
        return (MyFeedTab)Enum.valueOf(MyFeedTab.class, s);
    }

    public static MyFeedTab[] values() {
        return (MyFeedTab[])MyFeedTab.$VALUES.clone();
    }
}

