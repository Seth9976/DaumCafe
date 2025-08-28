package Oc;

import android.net.Uri.Builder;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class f {
    public static final int $stable;
    public static final b Companion;
    public final boolean a;

    static {
        f.Companion = new b(null);
    }

    public f(boolean z, s s0) {
        super();
        this.a = z;
    }

    public final Uri.Builder a() {
        Uri.Builder uri$Builder0 = new Uri.Builder().scheme("https").authority(net.daum.android.cafe.dao.base.b.INSTANCE.getTableServer().apiHost()).path("/sh/spam/report").appendQueryParameter("returnUrl", "https://m.daum.net/").appendQueryParameter("isApp", "true").appendQueryParameter("testNotAllowedUser", String.valueOf(this.getTestNotAllowedUser()));
        A.checkNotNullExpressionValue(uri$Builder0, "appendQueryParameter(...)");
        return uri$Builder0;
    }

    public boolean getTestNotAllowedUser() {
        return this.a;
    }

    public abstract String toReportUrl();
}

