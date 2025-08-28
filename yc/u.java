package yc;

import android.content.Context;
import android.net.Uri;
import bc.a;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;

public final class u extends f {
    public static final int $stable = 8;

    public u(Uri uri0) {
        A.checkNotNullParameter(uri0, "uri");
        super(uri0);
    }

    @Override  // yc.f
    public void startActivityByScheme(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Uri uri0 = this.a;
        String s = uri0.getQueryParameter("url");
        if(s == null) {
            return;
        }
        List list0 = uri0.getPathSegments();
        A.checkNotNullExpressionValue(list0, "getPathSegments(...)");
        if(A.areEqual(((String)s0.firstOrNull(list0)), "inappbrowser")) {
            try {
                String s1 = URLDecoder.decode(s, "UTF-8");
                A.checkNotNullExpressionValue(s1, "decode(...)");
                s = s1;
            }
            catch(UnsupportedEncodingException unused_ex) {
            }
            WebBrowserActivity.Companion.intent(context0).url(s).start();
            return;
        }
        a.w("It\'s an internal scheme but does not include inappbrowser paths.", new Object[0]);
    }
}

