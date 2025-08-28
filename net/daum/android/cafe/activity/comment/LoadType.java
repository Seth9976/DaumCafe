package net.daum.android.cafe.activity.comment;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/comment/LoadType;", "", "<init>", "(Ljava/lang/String;I)V", "Refresh", "Previous", "Next", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LoadType extends Enum {
    private static final a $ENTRIES;
    private static final LoadType[] $VALUES;
    public static final enum LoadType Next;
    public static final enum LoadType Previous;
    public static final enum LoadType Refresh;

    private static final LoadType[] $values() [...] // Inlined contents

    static {
        LoadType.Refresh = new LoadType("Refresh", 0);
        LoadType.Previous = new LoadType("Previous", 1);
        LoadType.Next = new LoadType("Next", 2);
        LoadType[] arr_loadType = {LoadType.Refresh, LoadType.Previous, LoadType.Next};
        LoadType.$VALUES = arr_loadType;
        A.checkNotNullParameter(arr_loadType, "entries");
        LoadType.$ENTRIES = new EnumEntriesList(arr_loadType);
    }

    private LoadType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return LoadType.$ENTRIES;
    }

    public static LoadType valueOf(String s) {
        return (LoadType)Enum.valueOf(LoadType.class, s);
    }

    public static LoadType[] values() {
        return (LoadType[])LoadType.$VALUES.clone();
    }
}

