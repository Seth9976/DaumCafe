package net.daum.android.cafe.v5.presentation.event;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/event/ViewPagerEvent;", "", "<init>", "(Ljava/lang/String;I)V", "TabReselected", "RefreshCurrentTab", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ViewPagerEvent extends Enum {
    private static final a $ENTRIES;
    private static final ViewPagerEvent[] $VALUES;
    public static final enum ViewPagerEvent RefreshCurrentTab;
    public static final enum ViewPagerEvent TabReselected;

    private static final ViewPagerEvent[] $values() [...] // Inlined contents

    static {
        ViewPagerEvent.TabReselected = new ViewPagerEvent("TabReselected", 0);
        ViewPagerEvent.RefreshCurrentTab = new ViewPagerEvent("RefreshCurrentTab", 1);
        ViewPagerEvent[] arr_viewPagerEvent = {ViewPagerEvent.TabReselected, ViewPagerEvent.RefreshCurrentTab};
        ViewPagerEvent.$VALUES = arr_viewPagerEvent;
        A.checkNotNullParameter(arr_viewPagerEvent, "entries");
        ViewPagerEvent.$ENTRIES = new EnumEntriesList(arr_viewPagerEvent);
    }

    private ViewPagerEvent(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ViewPagerEvent.$ENTRIES;
    }

    public static ViewPagerEvent valueOf(String s) {
        return (ViewPagerEvent)Enum.valueOf(ViewPagerEvent.class, s);
    }

    public static ViewPagerEvent[] values() {
        return (ViewPagerEvent[])ViewPagerEvent.$VALUES.clone();
    }
}

