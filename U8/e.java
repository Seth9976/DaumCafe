package U8;

import X8.a;
import android.webkit.JavascriptInterface;
import kotlin.jvm.internal.A;
import kotlinx.serialization.json.b;
import net.daum.android.cafe.external.tiara.m;

public final class e {
    public static final int $stable = 0;
    public static final d Companion = null;
    public static final String INTERFACE_NAME = "CAFE_APP";
    public final a a;

    static {
        e.Companion = new d(null);
        e.$stable = 8;
    }

    public e(a a0) {
        A.checkNotNullParameter(a0, "articleViewHelper");
        super();
        this.a = a0;
    }

    @JavascriptInterface
    public final void scrollLock() {
        this.a.lockScrollPager(true);
    }

    @JavascriptInterface
    public final void trackTiara(String s) {
        A.checkNotNullParameter(s, "tiaraJson");
        b.Default.getSerializersModule();
        m m0 = (m)b.Default.decodeFromString(m.Companion.serializer(), s);
        this.a.trackTiara(m0);
    }
}

