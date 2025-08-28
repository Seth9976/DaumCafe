package net.daum.android.cafe.activity.notice;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001A\u00020\u0007J\u0006\u0010\b\u001A\u00020\u0007j\u0002\b\u0004j\u0002\b\u0005¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/activity/notice/MyNoticeChatSubTab;", "", "<init>", "(Ljava/lang/String;I)V", "Chat", "CafeChat", "isUserChat", "", "isCafeChat", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyNoticeChatSubTab extends Enum {
    private static final a $ENTRIES;
    private static final MyNoticeChatSubTab[] $VALUES;
    public static final enum MyNoticeChatSubTab CafeChat;
    public static final enum MyNoticeChatSubTab Chat;
    public static final k Companion;

    private static final MyNoticeChatSubTab[] $values() [...] // Inlined contents

    static {
        MyNoticeChatSubTab.Chat = new MyNoticeChatSubTab("Chat", 0);
        MyNoticeChatSubTab.CafeChat = new MyNoticeChatSubTab("CafeChat", 1);
        MyNoticeChatSubTab[] arr_myNoticeChatSubTab = {MyNoticeChatSubTab.Chat, MyNoticeChatSubTab.CafeChat};
        MyNoticeChatSubTab.$VALUES = arr_myNoticeChatSubTab;
        A.checkNotNullParameter(arr_myNoticeChatSubTab, "entries");
        MyNoticeChatSubTab.$ENTRIES = new EnumEntriesList(arr_myNoticeChatSubTab);
        MyNoticeChatSubTab.Companion = new k(null);
    }

    private MyNoticeChatSubTab(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return MyNoticeChatSubTab.$ENTRIES;
    }

    public final boolean isCafeChat() {
        return this == MyNoticeChatSubTab.CafeChat;
    }

    public final boolean isUserChat() {
        return this == MyNoticeChatSubTab.Chat;
    }

    public static MyNoticeChatSubTab valueOf(String s) {
        return (MyNoticeChatSubTab)Enum.valueOf(MyNoticeChatSubTab.class, s);
    }

    public static MyNoticeChatSubTab[] values() {
        return (MyNoticeChatSubTab[])MyNoticeChatSubTab.$VALUES.clone();
    }
}

