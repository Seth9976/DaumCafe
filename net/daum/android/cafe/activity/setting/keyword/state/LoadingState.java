package net.daum.android.cafe.activity.setting.keyword.state;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/activity/setting/keyword/state/LoadingState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "LOAD", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LoadingState extends Enum {
    private static final a $ENTRIES;
    private static final LoadingState[] $VALUES;
    public static final enum LoadingState IDLE;
    public static final enum LoadingState LOAD;

    private static final LoadingState[] $values() [...] // Inlined contents

    static {
        LoadingState.IDLE = new LoadingState("IDLE", 0);
        LoadingState.LOAD = new LoadingState("LOAD", 1);
        LoadingState[] arr_loadingState = {LoadingState.IDLE, LoadingState.LOAD};
        LoadingState.$VALUES = arr_loadingState;
        A.checkNotNullParameter(arr_loadingState, "entries");
        LoadingState.$ENTRIES = new EnumEntriesList(arr_loadingState);
    }

    private LoadingState(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return LoadingState.$ENTRIES;
    }

    public static LoadingState valueOf(String s) {
        return (LoadingState)Enum.valueOf(LoadingState.class, s);
    }

    public static LoadingState[] values() {
        return (LoadingState[])LoadingState.$VALUES.clone();
    }
}

