package net.daum.android.cafe.activity.write.article;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/DraftEvent;", "", "<init>", "(Ljava/lang/String;I)V", "Success", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class DraftEvent extends Enum {
    private static final a $ENTRIES;
    private static final DraftEvent[] $VALUES;
    public static final enum DraftEvent Success;

    private static final DraftEvent[] $values() [...] // Inlined contents

    static {
        DraftEvent.Success = new DraftEvent("Success", 0);
        DraftEvent[] arr_draftEvent = {DraftEvent.Success};
        DraftEvent.$VALUES = arr_draftEvent;
        A.checkNotNullParameter(arr_draftEvent, "entries");
        DraftEvent.$ENTRIES = new EnumEntriesList(arr_draftEvent);
    }

    private DraftEvent(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return DraftEvent.$ENTRIES;
    }

    public static DraftEvent valueOf(String s) {
        return (DraftEvent)Enum.valueOf(DraftEvent.class, s);
    }

    public static DraftEvent[] values() {
        return (DraftEvent[])DraftEvent.$VALUES.clone();
    }
}

