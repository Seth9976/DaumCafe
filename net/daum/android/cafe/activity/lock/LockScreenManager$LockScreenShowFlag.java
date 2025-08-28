package net.daum.android.cafe.activity.lock;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/lock/LockScreenManager$LockScreenShowFlag;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "SKIP_ONCE", "SHOW_ON_START_ACTIVITY", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LockScreenManager.LockScreenShowFlag extends Enum {
    private static final a $ENTRIES;
    private static final LockScreenManager.LockScreenShowFlag[] $VALUES;
    public static final enum LockScreenManager.LockScreenShowFlag DEFAULT;
    public static final enum LockScreenManager.LockScreenShowFlag SHOW_ON_START_ACTIVITY;
    public static final enum LockScreenManager.LockScreenShowFlag SKIP_ONCE;

    private static final LockScreenManager.LockScreenShowFlag[] $values() [...] // Inlined contents

    static {
        LockScreenManager.LockScreenShowFlag.DEFAULT = new LockScreenManager.LockScreenShowFlag("DEFAULT", 0);
        LockScreenManager.LockScreenShowFlag.SKIP_ONCE = new LockScreenManager.LockScreenShowFlag("SKIP_ONCE", 1);
        LockScreenManager.LockScreenShowFlag.SHOW_ON_START_ACTIVITY = new LockScreenManager.LockScreenShowFlag("SHOW_ON_START_ACTIVITY", 2);
        LockScreenManager.LockScreenShowFlag[] arr_lockScreenManager$LockScreenShowFlag = {LockScreenManager.LockScreenShowFlag.DEFAULT, LockScreenManager.LockScreenShowFlag.SKIP_ONCE, LockScreenManager.LockScreenShowFlag.SHOW_ON_START_ACTIVITY};
        LockScreenManager.LockScreenShowFlag.$VALUES = arr_lockScreenManager$LockScreenShowFlag;
        A.checkNotNullParameter(arr_lockScreenManager$LockScreenShowFlag, "entries");
        LockScreenManager.LockScreenShowFlag.$ENTRIES = new EnumEntriesList(arr_lockScreenManager$LockScreenShowFlag);
    }

    private LockScreenManager.LockScreenShowFlag(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return LockScreenManager.LockScreenShowFlag.$ENTRIES;
    }

    public static LockScreenManager.LockScreenShowFlag valueOf(String s) {
        return (LockScreenManager.LockScreenShowFlag)Enum.valueOf(LockScreenManager.LockScreenShowFlag.class, s);
    }

    public static LockScreenManager.LockScreenShowFlag[] values() {
        return (LockScreenManager.LockScreenShowFlag[])LockScreenManager.LockScreenShowFlag.$VALUES.clone();
    }
}

