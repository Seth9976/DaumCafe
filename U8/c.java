package U8;

import Ab.f;
import android.app.Activity;
import android.os.Message;
import android.webkit.WebView.HitTestResult;
import android.webkit.WebView;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.util.z;
import xd.m;

public final class c {
    public static final int $stable;
    public static final a Companion;
    public final Activity a;
    public boolean b;
    public final b c;

    static {
        c.Companion = new a(null);
        c.$stable = 8;
    }

    public c(Activity activity0, s s0) {
        super();
        this.a = activity0;
        this.c = new b(this);
    }

    public final void a(String s, boolean z) {
        if(s.length() == 0 || z.isNotShowingImageContent(s)) {
            return;
        }
        Activity activity0 = this.a;
        if(!z) {
            int v = Z0.alert_dialog_image_save_disabled;
            new m(activity0, 0, 2, null).setMessage(v).setPositiveButton(Z0.ok, new f(23)).show();
        }
        else if(C0.isEnableToShowDialog(activity0)) {
            m m0 = new m(activity0, 0, 2, null);
            String s1 = activity0.getString(Z0.ArticleImageDownloadHelper_save_image);
            A.checkNotNullExpressionValue(s1, "getString(...)");
            String s2 = activity0.getResources().getString(Z0.ArticleImageDownloadHelper_share);
            A.checkNotNullExpressionValue(s2, "getString(...)");
            Bb.m m1 = new Bb.m(5, this, s);
            m0.setItems(new String[]{s1, s2}, m1).show();
        }
    }

    public static final boolean access$isCopy$p(c c0) {
        return c0.b;
    }

    public static final void access$showDownloadDialog(c c0, String s, boolean z) {
        c0.a(s, z);
    }

    public final void download(WebView webView0, boolean z) {
        A.checkNotNullParameter(webView0, "webView");
        WebView.HitTestResult webView$HitTestResult0 = webView0.getHitTestResult();
        A.checkNotNullExpressionValue(webView$HitTestResult0, "getHitTestResult(...)");
        this.b = z;
        if(webView$HitTestResult0.getType() == 0) {
            Message message0 = new Message();
            message0.setTarget(this.c);
            webView0.requestFocusNodeHref(message0);
        }
        String s = webView$HitTestResult0.getExtra();
        if(s != null) {
            switch(webView$HitTestResult0.getType()) {
                case 5: 
                case 8: {
                    this.a(s, z);
                    break;
                }
            }
        }
    }

    public static final c getInstance(Activity activity0) {
        return c.Companion.getInstance(activity0);
    }
}

