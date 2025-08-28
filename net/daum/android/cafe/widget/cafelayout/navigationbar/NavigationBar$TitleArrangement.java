package net.daum.android.cafe.widget.cafelayout.navigationbar;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleArrangement;", "", "<init>", "(Ljava/lang/String;I)V", "CENTER_BLANK", "CENTER_PARENT", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NavigationBar.TitleArrangement extends Enum {
    private static final a $ENTRIES;
    private static final NavigationBar.TitleArrangement[] $VALUES;
    public static final enum NavigationBar.TitleArrangement CENTER_BLANK;
    public static final enum NavigationBar.TitleArrangement CENTER_PARENT;

    private static final NavigationBar.TitleArrangement[] $values() [...] // Inlined contents

    static {
        NavigationBar.TitleArrangement.CENTER_BLANK = new NavigationBar.TitleArrangement("CENTER_BLANK", 0);
        NavigationBar.TitleArrangement.CENTER_PARENT = new NavigationBar.TitleArrangement("CENTER_PARENT", 1);
        NavigationBar.TitleArrangement[] arr_navigationBar$TitleArrangement = {NavigationBar.TitleArrangement.CENTER_BLANK, NavigationBar.TitleArrangement.CENTER_PARENT};
        NavigationBar.TitleArrangement.$VALUES = arr_navigationBar$TitleArrangement;
        A.checkNotNullParameter(arr_navigationBar$TitleArrangement, "entries");
        NavigationBar.TitleArrangement.$ENTRIES = new EnumEntriesList(arr_navigationBar$TitleArrangement);
    }

    private NavigationBar.TitleArrangement(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return NavigationBar.TitleArrangement.$ENTRIES;
    }

    public static NavigationBar.TitleArrangement valueOf(String s) {
        return (NavigationBar.TitleArrangement)Enum.valueOf(NavigationBar.TitleArrangement.class, s);
    }

    public static NavigationBar.TitleArrangement[] values() {
        return (NavigationBar.TitleArrangement[])NavigationBar.TitleArrangement.$VALUES.clone();
    }
}

