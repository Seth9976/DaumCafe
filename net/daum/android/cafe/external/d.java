package net.daum.android.cafe.external;

import U7.a;
import android.content.Context;
import kotlin.L;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.activity.webbrowser.i;

public final class d implements a {
    public final int b;
    public final Context c;

    public d(Context context0, int v) {
        this.b = v;
        this.c = context0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            l.INSTANCE.openStoreForInstall-IoAF18A(this.c);
            return L.INSTANCE;
        }
        new i(this.c).type(WebBrowserType.Default).url("https://cs.daum.net/m/faq/faqlist/39116?pageNo=9&orderStr=READ_CNT_DESC").start();
        return L.INSTANCE;
    }
}

