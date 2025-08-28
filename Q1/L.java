package Q1;

import P1.k;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort.WebMessageCallback;
import android.webkit.WebMessagePort;

public final class l extends WebMessagePort.WebMessageCallback {
    public final P1.l a;

    public l(P1.l l0) {
        this.a = l0;
        super();
    }

    @Override  // android.webkit.WebMessagePort$WebMessageCallback
    public void onMessage(WebMessagePort webMessagePort0, WebMessage webMessage0) {
        M m0 = new M(webMessagePort0);
        k k0 = M.frameworkMessageToCompat(webMessage0);
        this.a.onMessage(m0, k0);
    }
}

