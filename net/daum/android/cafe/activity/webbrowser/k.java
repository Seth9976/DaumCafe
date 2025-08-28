package net.daum.android.cafe.activity.webbrowser;

import Ib.y;
import androidx.activity.G;
import kotlin.jvm.internal.A;

public final class k extends G {
    public final WebBrowserActivity a;

    public k(WebBrowserActivity webBrowserActivity0) {
        this.a = webBrowserActivity0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        WebBrowserActivity webBrowserActivity0 = this.a;
        y y0 = webBrowserActivity0.r;
        if(y0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            y0 = null;
        }
        if(!y0.cafeWebContentView.consumeBackPress()) {
            webBrowserActivity0.finish();
        }
    }
}

