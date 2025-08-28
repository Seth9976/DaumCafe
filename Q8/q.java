package Q8;

import U8.l;
import androidx.fragment.app.O;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.activity.webbrowser.i;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;

public final class q extends j {
    public static final int $stable;
    public static final p Companion;

    static {
        q.Companion = new p(null);
    }

    public q() {
        super();
    }

    public static String a(Article article0, String s) {
        A.checkNotNull(article0);
        String s1 = String.format("https://m.cafe.daum.net/_spam/report?isApp=true&siteId=%s&bbsId=%s&articleId=%s&contentType=%s", Arrays.copyOf(new Object[]{s, article0.getFldid(), article0.getDataidToString(), (article0.isMemo() ? "MEMO" : "ARTICLE")}, 4));
        A.checkNotNullExpressionValue(s1, "format(...)");
        return s1 + "&serviceCode=1&platformCode=CAFE&returnUrl=https%3A%2F%2Fm.daum.net";
    }

    @Override  // Q8.j
    public void doAction(O o0, Article article0, l l0) {
        A.checkNotNullParameter(o0, "activity");
        if(article0 == null) {
            return;
        }
        if(article0.isMine()) {
            x0.showToast(o0, Z0.alert_report_cannot_report_my_article);
            return;
        }
        i i0 = WebBrowserActivity.Companion.intent(o0).type(WebBrowserType.Default);
        String s = article0.getCafeInfo().getGrpid();
        A.checkNotNull(s);
        i0.url(q.a(article0, s)).returnUrl("https://m.daum.net/").start();
    }

    public final void doActionWithGrpId(O o0, Article article0, String s) {
        A.checkNotNullParameter(o0, "activity");
        A.checkNotNullParameter(s, "grpId");
        if(article0 == null && z.isEmpty(s)) {
            return;
        }
        if(article0 != null && !article0.isMine()) {
            WebBrowserActivity.Companion.intent(o0).type(WebBrowserType.Default).url(q.a(article0, s)).returnUrl("https://m.daum.net/").start();
            return;
        }
        x0.showToast(o0, Z0.alert_report_cannot_report_my_article);
    }
}

