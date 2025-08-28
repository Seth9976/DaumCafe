package net.daum.android.cafe.activity.webbrowser;

import Ib.y;
import U7.l;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import androidx.compose.animation.j0;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public final class g implements l {
    public final WebBrowserActivity b;

    public g(WebBrowserActivity webBrowserActivity0) {
        super();
        this.b = webBrowserActivity0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        boolean z = A.areEqual(((e)object0), c.INSTANCE);
        WebBrowserActivity webBrowserActivity0 = this.b;
        Kd.c c0 = null;
        if(z) {
            Kd.c c1 = webBrowserActivity0.t;
            if(c1 == null) {
                A.throwUninitializedPropertyAccessException("progressDialog");
            }
            else {
                c0 = c1;
            }
            c0.show();
            return L.INSTANCE;
        }
        if(((e)object0) instanceof d) {
            Kd.c c2 = webBrowserActivity0.t;
            if(c2 == null) {
                A.throwUninitializedPropertyAccessException("progressDialog");
                c2 = null;
            }
            c2.hide();
            String s = ((d)(((e)object0))).getUrl();
            if(s != null && s.length() != 0) {
                String s1 = ((d)(((e)object0))).getUrl();
                boolean z1 = webBrowserActivity0.h().getPcView();
                CookieManager.getInstance().setCookie("daum.net", j0.n(2, "%s=%s; path=/; expires=Fri, 20-Aug-2221 08:03:03 GMT; domain=.daum.net", "format(...)", new Object[]{"daumGlueApp", "daumcafe/6.5.1"}));
                if(z1) {
                    CookieSyncManager.createInstance(webBrowserActivity0);
                    CookieManager.getInstance().setCookie("https://cafe.daum.net", "M_P2M=N;domain=.daum.net;path=/;");
                }
                else {
                    CookieSyncManager.createInstance(webBrowserActivity0);
                    CookieManager.getInstance().setCookie("https://cafe.daum.net", "M_P2M=Y;domain=.daum.net;path=/;");
                }
                CookieSyncManager.getInstance().sync();
                y y0 = webBrowserActivity0.r;
                if(y0 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    c0 = y0;
                }
                c0.cafeWebContentView.loadUrl(s1);
                return L.INSTANCE;
            }
            webBrowserActivity0.finish();
            return L.INSTANCE;
        }
        if(!(((e)object0) instanceof b)) {
            throw new NoWhenBranchMatchedException();
        }
        webBrowserActivity0.finish();
        return L.INSTANCE;
    }
}

