package net.daum.android.cafe.activity.cafe.articlelist;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/articlelist/ShowDialogEvent;", "", "<init>", "(Ljava/lang/String;I)V", "NeedJoin", "SelectHotplyOrKeyWord", "KeywordNotiWithoutDialog", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ShowDialogEvent extends Enum {
    private static final a $ENTRIES;
    private static final ShowDialogEvent[] $VALUES;
    public static final enum ShowDialogEvent KeywordNotiWithoutDialog;
    public static final enum ShowDialogEvent NeedJoin;
    public static final enum ShowDialogEvent SelectHotplyOrKeyWord;

    private static final ShowDialogEvent[] $values() [...] // Inlined contents

    static {
        ShowDialogEvent.NeedJoin = new ShowDialogEvent("NeedJoin", 0);
        ShowDialogEvent.SelectHotplyOrKeyWord = new ShowDialogEvent("SelectHotplyOrKeyWord", 1);
        ShowDialogEvent.KeywordNotiWithoutDialog = new ShowDialogEvent("KeywordNotiWithoutDialog", 2);
        ShowDialogEvent[] arr_showDialogEvent = {ShowDialogEvent.NeedJoin, ShowDialogEvent.SelectHotplyOrKeyWord, ShowDialogEvent.KeywordNotiWithoutDialog};
        ShowDialogEvent.$VALUES = arr_showDialogEvent;
        A.checkNotNullParameter(arr_showDialogEvent, "entries");
        ShowDialogEvent.$ENTRIES = new EnumEntriesList(arr_showDialogEvent);
    }

    private ShowDialogEvent(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ShowDialogEvent.$ENTRIES;
    }

    public static ShowDialogEvent valueOf(String s) {
        return (ShowDialogEvent)Enum.valueOf(ShowDialogEvent.class, s);
    }

    public static ShowDialogEvent[] values() {
        return (ShowDialogEvent[])ShowDialogEvent.$VALUES.clone();
    }
}

