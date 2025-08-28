package net.daum.android.cafe.activity.write.article.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/util/AppBarStateChangeListener$State;", "", "<init>", "(Ljava/lang/String;I)V", "EXPANDED", "COLLAPSED", "IDLE", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class AppBarStateChangeListener.State extends Enum {
    private static final a $ENTRIES;
    private static final AppBarStateChangeListener.State[] $VALUES;
    public static final enum AppBarStateChangeListener.State COLLAPSED;
    public static final enum AppBarStateChangeListener.State EXPANDED;
    public static final enum AppBarStateChangeListener.State IDLE;

    private static final AppBarStateChangeListener.State[] $values() [...] // Inlined contents

    static {
        AppBarStateChangeListener.State.EXPANDED = new AppBarStateChangeListener.State("EXPANDED", 0);
        AppBarStateChangeListener.State.COLLAPSED = new AppBarStateChangeListener.State("COLLAPSED", 1);
        AppBarStateChangeListener.State.IDLE = new AppBarStateChangeListener.State("IDLE", 2);
        AppBarStateChangeListener.State[] arr_appBarStateChangeListener$State = {AppBarStateChangeListener.State.EXPANDED, AppBarStateChangeListener.State.COLLAPSED, AppBarStateChangeListener.State.IDLE};
        AppBarStateChangeListener.State.$VALUES = arr_appBarStateChangeListener$State;
        A.checkNotNullParameter(arr_appBarStateChangeListener$State, "entries");
        AppBarStateChangeListener.State.$ENTRIES = new EnumEntriesList(arr_appBarStateChangeListener$State);
    }

    private AppBarStateChangeListener.State(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return AppBarStateChangeListener.State.$ENTRIES;
    }

    public static AppBarStateChangeListener.State valueOf(String s) {
        return (AppBarStateChangeListener.State)Enum.valueOf(AppBarStateChangeListener.State.class, s);
    }

    public static AppBarStateChangeListener.State[] values() {
        return (AppBarStateChangeListener.State[])AppBarStateChangeListener.State.$VALUES.clone();
    }
}

