package net.daum.android.cafe.activity.webbrowser;

import A7.g;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.InitInfo;

public final class p implements g {
    public final int b;
    public final WebBrowserViewModel c;

    public p(WebBrowserViewModel webBrowserViewModel0, int v) {
        this.b = v;
        this.c = webBrowserViewModel0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            A.checkNotNull(((Throwable)object0));
            b b0 = new b(((Throwable)object0));
            this.c.e.setValue(b0);
            return;
        }
        boolean z = ((InitInfo)object0).isResultOk();
        WebBrowserViewModel webBrowserViewModel0 = this.c;
        if(z && ((InitInfo)object0).getNotice() != null) {
            webBrowserViewModel0.setUrl(((InitInfo)object0).getNotice().getPermlink());
            return;
        }
        webBrowserViewModel0.setUrl(null);
    }
}

