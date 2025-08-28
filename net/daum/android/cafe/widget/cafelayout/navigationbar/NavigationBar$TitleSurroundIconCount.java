package net.daum.android.cafe.widget.cafelayout.navigationbar;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleSurroundIconCount;", "", "<init>", "(Ljava/lang/String;I)V", "AUTOMATIC", "NONE", "ONE", "TWO", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NavigationBar.TitleSurroundIconCount extends Enum {
    private static final a $ENTRIES;
    private static final NavigationBar.TitleSurroundIconCount[] $VALUES;
    public static final enum NavigationBar.TitleSurroundIconCount AUTOMATIC;
    public static final enum NavigationBar.TitleSurroundIconCount NONE;
    public static final enum NavigationBar.TitleSurroundIconCount ONE;
    public static final enum NavigationBar.TitleSurroundIconCount TWO;

    private static final NavigationBar.TitleSurroundIconCount[] $values() [...] // Inlined contents

    static {
        NavigationBar.TitleSurroundIconCount.AUTOMATIC = new NavigationBar.TitleSurroundIconCount("AUTOMATIC", 0);
        NavigationBar.TitleSurroundIconCount.NONE = new NavigationBar.TitleSurroundIconCount("NONE", 1);
        NavigationBar.TitleSurroundIconCount.ONE = new NavigationBar.TitleSurroundIconCount("ONE", 2);
        NavigationBar.TitleSurroundIconCount.TWO = new NavigationBar.TitleSurroundIconCount("TWO", 3);
        NavigationBar.TitleSurroundIconCount[] arr_navigationBar$TitleSurroundIconCount = {NavigationBar.TitleSurroundIconCount.AUTOMATIC, NavigationBar.TitleSurroundIconCount.NONE, NavigationBar.TitleSurroundIconCount.ONE, NavigationBar.TitleSurroundIconCount.TWO};
        NavigationBar.TitleSurroundIconCount.$VALUES = arr_navigationBar$TitleSurroundIconCount;
        A.checkNotNullParameter(arr_navigationBar$TitleSurroundIconCount, "entries");
        NavigationBar.TitleSurroundIconCount.$ENTRIES = new EnumEntriesList(arr_navigationBar$TitleSurroundIconCount);
    }

    private NavigationBar.TitleSurroundIconCount(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return NavigationBar.TitleSurroundIconCount.$ENTRIES;
    }

    public static NavigationBar.TitleSurroundIconCount valueOf(String s) {
        return (NavigationBar.TitleSurroundIconCount)Enum.valueOf(NavigationBar.TitleSurroundIconCount.class, s);
    }

    public static NavigationBar.TitleSurroundIconCount[] values() {
        return (NavigationBar.TitleSurroundIconCount[])NavigationBar.TitleSurroundIconCount.$VALUES.clone();
    }
}

