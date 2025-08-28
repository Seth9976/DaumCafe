package U8;

import Bd.g;
import X8.a;
import android.content.Context;
import android.os.Build.VERSION;
import android.webkit.WebSettings;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.widget.webview.CafeWebContentView;
import t9.f;

public final class j extends CafeWebContentView {
    public static final int $stable = 8;
    public final a g;
    public n h;
    public boolean i;

    public j(Context context0, a a0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "articleViewHelper");
        super(context0, null, 0, 6, null);
        this.g = a0;
        this.addJavascriptInterface(new e(a0), "CAFE_APP");
        this.getWebView().requestFocus(130);
    }

    public static final boolean access$doUrlAction(j j0, String s) {
        return j0.g.doAction(s);
    }

    @Override  // net.daum.android.cafe.widget.webview.CafeWebContentView
    public void initWebView() {
        super.initWebView();
        this.setWebChromeClient(new h(this));
        this.setWebViewClient(new i(this));
        this.getWebView().setOnTouchUpCallback(new g(this, 8));
        f.newInstance(this, this.getWebView(), new Bb.h(this, 6)).attach();
        WebSettings webSettings0 = this.getWebView().getSettings();
        String s = String.format("%s aCafe/%s OS(Android %s)", Arrays.copyOf(new Object[]{webSettings0.getUserAgentString(), "6.5.1", Build.VERSION.RELEASE}, 3));
        A.checkNotNullExpressionValue(s, "format(...)");
        webSettings0.setUserAgentString(s);
    }

    public final boolean isEnablePager() {
        return this.i;
    }

    public final void loadCommentScript(String s) {
        A.checkNotNullParameter(s, "commentRenderScript");
        this.loadScript(s);
    }

    public final void setEnablePager(boolean z) {
        this.i = z;
    }

    public final void setTiaraSection(n n0) {
        this.h = n0;
    }

    public final void updateInterestArticleScript(String s) {
        A.checkNotNullParameter(s, "updateInterestArticleScript");
        this.loadScript(s);
    }

    public final void updateViewModeScript(String s) {
        A.checkNotNullParameter(s, "viewModeScript");
        this.loadScript(s);
    }
}

