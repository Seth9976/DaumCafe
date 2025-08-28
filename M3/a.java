package m3;

import android.webkit.CookieManager;
import androidx.compose.animation.j0;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.util.b;

public final class a implements Runnable {
    public final int b;

    public a(int v) {
        this.b = v;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            t.INSTANCE.getInstance().getSettings().setAdid(b.getId(), b.getLimitAdTrackingEnabled());
            CookieManager cookieManager0 = CookieManager.getInstance();
            cookieManager0.setCookie("daum.net", j0.n(2, "DaumKakaoAdID=%s; %s", "format(...)", new Object[]{b.getId(), "path=/; expires=Fri, 20-Aug-2221 08:03:03 GMT; domain=.daum.net"}));
            cookieManager0.setCookie("daum.net", j0.n(2, "DaumKakaoAdTrackingEnabled=%s; %s", "format(...)", new Object[]{((int)(!b.getLimitAdTrackingEnabled())), "path=/; expires=Fri, 20-Aug-2221 08:03:03 GMT; domain=.daum.net"}));
        }
    }
}

