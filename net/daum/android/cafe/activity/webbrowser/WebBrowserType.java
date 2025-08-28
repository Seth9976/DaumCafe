package net.daum.android.cafe.activity.webbrowser;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/activity/webbrowser/WebBrowserType;", "", "<init>", "(Ljava/lang/String;I)V", "Default", "NotOpenToday", "NotOpenForever", "RecentNotice", "InitNotice", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WebBrowserType extends Enum {
    private static final a $ENTRIES;
    private static final WebBrowserType[] $VALUES;
    public static final enum WebBrowserType Default;
    public static final enum WebBrowserType InitNotice;
    public static final enum WebBrowserType NotOpenForever;
    public static final enum WebBrowserType NotOpenToday;
    public static final enum WebBrowserType RecentNotice;

    private static final WebBrowserType[] $values() [...] // Inlined contents

    static {
        WebBrowserType.Default = new WebBrowserType("Default", 0);
        WebBrowserType.NotOpenToday = new WebBrowserType("NotOpenToday", 1);
        WebBrowserType.NotOpenForever = new WebBrowserType("NotOpenForever", 2);
        WebBrowserType.RecentNotice = new WebBrowserType("RecentNotice", 3);
        WebBrowserType.InitNotice = new WebBrowserType("InitNotice", 4);
        WebBrowserType[] arr_webBrowserType = {WebBrowserType.Default, WebBrowserType.NotOpenToday, WebBrowserType.NotOpenForever, WebBrowserType.RecentNotice, WebBrowserType.InitNotice};
        WebBrowserType.$VALUES = arr_webBrowserType;
        A.checkNotNullParameter(arr_webBrowserType, "entries");
        WebBrowserType.$ENTRIES = new EnumEntriesList(arr_webBrowserType);
    }

    private WebBrowserType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return WebBrowserType.$ENTRIES;
    }

    public static WebBrowserType valueOf(String s) {
        return (WebBrowserType)Enum.valueOf(WebBrowserType.class, s);
    }

    public static WebBrowserType[] values() {
        return (WebBrowserType[])WebBrowserType.$VALUES.clone();
    }
}

