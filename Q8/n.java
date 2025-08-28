package Q8;

import U8.l;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.activity.webbrowser.i;
import net.daum.android.cafe.dao.base.a;
import net.daum.android.cafe.model.Article;

public final class n extends j {
    public static final int $stable;

    public n() {
        super();
    }

    @Override  // Q8.j
    public void doAction(O o0, Article article0, l l0) {
        A.checkNotNullParameter(o0, "activity");
        if(article0 == null) {
            return;
        }
        i i0 = WebBrowserActivity.Companion.intent(o0).type(WebBrowserType.Default);
        String s = article0.getCafeInfo().getGrpcode();
        A.checkNotNull(s);
        i0.url(a.INSTANCE.getDesktopSiteUrl(s, article0.getFldid(), article0.getDataidToString())).pcView(true).start();
    }
}

