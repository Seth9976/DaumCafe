package net.daum.android.cafe.activity.myfeed.bookmark;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.event.TabBar;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001A\u00020\u0007j\u0002\b\u0004j\u0002\b\u0005¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/bookmark/Mode;", "", "<init>", "(Ljava/lang/String;I)V", "List", "Edit", "toTabBarEvent", "Lnet/daum/android/cafe/activity/myfeed/event/TabBar;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Mode extends Enum {
    private static final a $ENTRIES;
    private static final Mode[] $VALUES;
    public static final enum Mode Edit;
    public static final enum Mode List;

    private static final Mode[] $values() [...] // Inlined contents

    static {
        Mode.List = new Mode("List", 0);
        Mode.Edit = new Mode("Edit", 1);
        Mode[] arr_mode = {Mode.List, Mode.Edit};
        Mode.$VALUES = arr_mode;
        A.checkNotNullParameter(arr_mode, "entries");
        Mode.$ENTRIES = new EnumEntriesList(arr_mode);
    }

    private Mode(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return Mode.$ENTRIES;
    }

    public final TabBar toTabBarEvent() {
        return H.$EnumSwitchMapping$0[this.ordinal()] == 1 ? TabBar.EDIT_BOOKMARK : TabBar.DEFAULT;
    }

    public static Mode valueOf(String s) {
        return (Mode)Enum.valueOf(Mode.class, s);
    }

    public static Mode[] values() {
        return (Mode[])Mode.$VALUES.clone();
    }
}

