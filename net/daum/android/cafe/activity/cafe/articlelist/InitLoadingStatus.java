package net.daum.android.cafe.activity.cafe.articlelist;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/articlelist/InitLoadingStatus;", "", "<init>", "(Ljava/lang/String;I)V", "FirstPage", "Done", "NoticeDone", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class InitLoadingStatus extends Enum {
    private static final a $ENTRIES;
    private static final InitLoadingStatus[] $VALUES;
    public static final enum InitLoadingStatus Done;
    public static final enum InitLoadingStatus FirstPage;
    public static final enum InitLoadingStatus NoticeDone;

    private static final InitLoadingStatus[] $values() [...] // Inlined contents

    static {
        InitLoadingStatus.FirstPage = new InitLoadingStatus("FirstPage", 0);
        InitLoadingStatus.Done = new InitLoadingStatus("Done", 1);
        InitLoadingStatus.NoticeDone = new InitLoadingStatus("NoticeDone", 2);
        InitLoadingStatus[] arr_initLoadingStatus = {InitLoadingStatus.FirstPage, InitLoadingStatus.Done, InitLoadingStatus.NoticeDone};
        InitLoadingStatus.$VALUES = arr_initLoadingStatus;
        A.checkNotNullParameter(arr_initLoadingStatus, "entries");
        InitLoadingStatus.$ENTRIES = new EnumEntriesList(arr_initLoadingStatus);
    }

    private InitLoadingStatus(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return InitLoadingStatus.$ENTRIES;
    }

    public static InitLoadingStatus valueOf(String s) {
        return (InitLoadingStatus)Enum.valueOf(InitLoadingStatus.class, s);
    }

    public static InitLoadingStatus[] values() {
        return (InitLoadingStatus[])InitLoadingStatus.$VALUES.clone();
    }
}

