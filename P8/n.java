package P8;

import A7.g;
import U7.a;
import U7.r;
import android.content.Context;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.model.ChangeCafeImageResult;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.SpamReportInfo;

public final class n implements g {
    public final int b;
    public final Object c;
    public final Object d;
    public final Serializable e;
    public final Object f;

    public n(Object object0, Object object1, Serializable serializable0, Object object2, int v) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        this.e = serializable0;
        this.f = object2;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            if(((ChangeCafeImageResult)object0).isResultOk()) {
                String s = ((ChangeCafeImageResult)object0).getIconImage();
                A.checkNotNullExpressionValue(s, "getIconImage(...)");
                String s1 = ((ChangeCafeImageResult)object0).getHomeImage();
                A.checkNotNullExpressionValue(s1, "getHomeImage(...)");
                ((r)this.c).invoke(s, s1, ((String)this.d), ((String)this.e));
                return;
            }
            ((a)this.f).invoke();
            return;
        }
        RequestResult requestResult0 = (RequestResult)object0;
        ((p)this.c).getClass();
        String s2 = String.format("https://m.cafe.daum.net/_report?grpid=%s&fldid=%s&dataid=%s&commentid=%d", Arrays.copyOf(new Object[]{((SpamReportInfo)this.e).getGrpId(), ((SpamReportInfo)this.e).getFldid(), ((SpamReportInfo)this.e).getDataId(), ((Comment)this.f).seq}, 4));
        A.checkNotNullExpressionValue(s2, "format(...)");
        WebBrowserActivity.Companion.intent(((Context)this.d)).type(WebBrowserType.Default).url(s2 + "&platformCode=CAFE&returnUrl=https%3A%2F%2Fm.daum.net").returnUrl("https://m.daum.net/").needRequestFocus().start();
    }
}

