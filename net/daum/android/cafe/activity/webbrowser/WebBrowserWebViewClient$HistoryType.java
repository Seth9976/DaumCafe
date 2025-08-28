package net.daum.android.cafe.activity.webbrowser;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0006\u001A\u00020\u00078F¢\u0006\u0006\u001A\u0004\b\u0006\u0010\bR\u0011\u0010\t\u001A\u00020\u00078F¢\u0006\u0006\u001A\u0004\b\t\u0010\bj\u0002\b\u0004j\u0002\b\u0005¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/activity/webbrowser/WebBrowserWebViewClient$HistoryType;", "", "<init>", "(Ljava/lang/String;I)V", "BACK", "FORWARD", "isBACK", "", "()Z", "isFORWARD", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WebBrowserWebViewClient.HistoryType extends Enum {
    private static final a $ENTRIES;
    private static final WebBrowserWebViewClient.HistoryType[] $VALUES;
    public static final enum WebBrowserWebViewClient.HistoryType BACK;
    public static final enum WebBrowserWebViewClient.HistoryType FORWARD;

    private static final WebBrowserWebViewClient.HistoryType[] $values() [...] // Inlined contents

    static {
        WebBrowserWebViewClient.HistoryType.BACK = new WebBrowserWebViewClient.HistoryType("BACK", 0);
        WebBrowserWebViewClient.HistoryType.FORWARD = new WebBrowserWebViewClient.HistoryType("FORWARD", 1);
        WebBrowserWebViewClient.HistoryType[] arr_webBrowserWebViewClient$HistoryType = {WebBrowserWebViewClient.HistoryType.BACK, WebBrowserWebViewClient.HistoryType.FORWARD};
        WebBrowserWebViewClient.HistoryType.$VALUES = arr_webBrowserWebViewClient$HistoryType;
        A.checkNotNullParameter(arr_webBrowserWebViewClient$HistoryType, "entries");
        WebBrowserWebViewClient.HistoryType.$ENTRIES = new EnumEntriesList(arr_webBrowserWebViewClient$HistoryType);
    }

    private WebBrowserWebViewClient.HistoryType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return WebBrowserWebViewClient.HistoryType.$ENTRIES;
    }

    public final boolean isBACK() {
        return this == WebBrowserWebViewClient.HistoryType.BACK;
    }

    public final boolean isFORWARD() {
        return this == WebBrowserWebViewClient.HistoryType.FORWARD;
    }

    public static WebBrowserWebViewClient.HistoryType valueOf(String s) {
        return (WebBrowserWebViewClient.HistoryType)Enum.valueOf(WebBrowserWebViewClient.HistoryType.class, s);
    }

    public static WebBrowserWebViewClient.HistoryType[] values() {
        return (WebBrowserWebViewClient.HistoryType[])WebBrowserWebViewClient.HistoryType.$VALUES.clone();
    }
}

