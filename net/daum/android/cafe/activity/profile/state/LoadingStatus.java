package net.daum.android.cafe.activity.profile.state;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/activity/profile/state/LoadingStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Idle", "LoadInit", "LoadInitError", "LoadMore", "LoadMoreError", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LoadingStatus extends Enum {
    private static final a $ENTRIES;
    private static final LoadingStatus[] $VALUES;
    public static final enum LoadingStatus Idle;
    public static final enum LoadingStatus LoadInit;
    public static final enum LoadingStatus LoadInitError;
    public static final enum LoadingStatus LoadMore;
    public static final enum LoadingStatus LoadMoreError;

    private static final LoadingStatus[] $values() [...] // Inlined contents

    static {
        LoadingStatus.Idle = new LoadingStatus("Idle", 0);
        LoadingStatus.LoadInit = new LoadingStatus("LoadInit", 1);
        LoadingStatus.LoadInitError = new LoadingStatus("LoadInitError", 2);
        LoadingStatus.LoadMore = new LoadingStatus("LoadMore", 3);
        LoadingStatus.LoadMoreError = new LoadingStatus("LoadMoreError", 4);
        LoadingStatus[] arr_loadingStatus = {LoadingStatus.Idle, LoadingStatus.LoadInit, LoadingStatus.LoadInitError, LoadingStatus.LoadMore, LoadingStatus.LoadMoreError};
        LoadingStatus.$VALUES = arr_loadingStatus;
        A.checkNotNullParameter(arr_loadingStatus, "entries");
        LoadingStatus.$ENTRIES = new EnumEntriesList(arr_loadingStatus);
    }

    private LoadingStatus(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return LoadingStatus.$ENTRIES;
    }

    public static LoadingStatus valueOf(String s) {
        return (LoadingStatus)Enum.valueOf(LoadingStatus.class, s);
    }

    public static LoadingStatus[] values() {
        return (LoadingStatus[])LoadingStatus.$VALUES.clone();
    }
}

