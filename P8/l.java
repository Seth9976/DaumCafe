package P8;

import U8.m;
import android.content.Context;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.activity.webbrowser.i;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.SpamReportInfo;
import net.daum.android.cafe.util.x0;

public final class l extends d {
    public static final int $stable;
    public static final k Companion;

    static {
        l.Companion = new k(null);
    }

    public l() {
        super();
    }

    @Override  // P8.d
    public void doAction(Context context0, Comment comment0, m m0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(m0, "listener");
        SpamReportInfo spamReportInfo0 = m0.getSpamInfo();
        if(spamReportInfo0 == null) {
            return;
        }
        if(comment0.isMine()) {
            x0.showToast(context0, Z0.alert_report_cannot_report_my_comment);
            return;
        }
        i i0 = WebBrowserActivity.Companion.intent(context0).type(WebBrowserType.Default);
        String s = String.format("https://m.cafe.daum.net/_spam/report?isApp=true&siteId=%s&bbsId=%s&articleId=%s&commentId=%d", Arrays.copyOf(new Object[]{spamReportInfo0.getGrpId(), spamReportInfo0.getFldid(), spamReportInfo0.getDataId(), comment0.seq}, 4));
        A.checkNotNullExpressionValue(s, "format(...)");
        i0.url(s + "&serviceCode=1&platformCode=CAFE&contentType=COMMENT&returnUrl=https://m.daum.net").returnUrl("https://m.daum.net/").start();
    }
}

