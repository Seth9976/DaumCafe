package net.daum.android.cafe.activity.setting;

import android.content.Context;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;

public final class v0 {
    public v0(s s0) {
        super();
    }

    public final void goCustomerCenter(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this.openWithInnerBrowser(context0, "https://cs.daum.net/m/ask?serviceId=283");
    }

    public final void openWithInnerBrowser(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "url");
        WebBrowserActivity.Companion.intent(context0).type(WebBrowserType.Default).url(s).pcView(false).start();
    }
}

