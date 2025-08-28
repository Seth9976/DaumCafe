package net.daum.android.cafe.activity.cafe.articlelist;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/articlelist/MoreLoadingStatus;", "", "<init>", "(Ljava/lang/String;I)V", "HasMoreItem", "Hide", "Retry", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MoreLoadingStatus extends Enum {
    private static final a $ENTRIES;
    private static final MoreLoadingStatus[] $VALUES;
    public static final enum MoreLoadingStatus HasMoreItem;
    public static final enum MoreLoadingStatus Hide;
    public static final enum MoreLoadingStatus Retry;

    private static final MoreLoadingStatus[] $values() [...] // Inlined contents

    static {
        MoreLoadingStatus.HasMoreItem = new MoreLoadingStatus("HasMoreItem", 0);
        MoreLoadingStatus.Hide = new MoreLoadingStatus("Hide", 1);
        MoreLoadingStatus.Retry = new MoreLoadingStatus("Retry", 2);
        MoreLoadingStatus[] arr_moreLoadingStatus = {MoreLoadingStatus.HasMoreItem, MoreLoadingStatus.Hide, MoreLoadingStatus.Retry};
        MoreLoadingStatus.$VALUES = arr_moreLoadingStatus;
        A.checkNotNullParameter(arr_moreLoadingStatus, "entries");
        MoreLoadingStatus.$ENTRIES = new EnumEntriesList(arr_moreLoadingStatus);
    }

    private MoreLoadingStatus(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return MoreLoadingStatus.$ENTRIES;
    }

    public static MoreLoadingStatus valueOf(String s) {
        return (MoreLoadingStatus)Enum.valueOf(MoreLoadingStatus.class, s);
    }

    public static MoreLoadingStatus[] values() {
        return (MoreLoadingStatus[])MoreLoadingStatus.$VALUES.clone();
    }
}

