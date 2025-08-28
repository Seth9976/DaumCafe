package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.widget.ContentLoadingProgressBar;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.webview.CafeWebView;

public final class f3 implements a {
    public final RelativeLayout b;
    public final ContentLoadingProgressBar pbContentLoading;
    public final CafeWebView wvWebView;

    public f3(RelativeLayout relativeLayout0, ContentLoadingProgressBar contentLoadingProgressBar0, CafeWebView cafeWebView0) {
        super();
        this.b = relativeLayout0;
        this.pbContentLoading = contentLoadingProgressBar0;
        this.wvWebView = cafeWebView0;
    }

    public static f3 bind(View view0) {
        int v = T0.pb_content_loading;
        ContentLoadingProgressBar contentLoadingProgressBar0 = (ContentLoadingProgressBar)b.findChildViewById(view0, v);
        if(contentLoadingProgressBar0 != null) {
            v = T0.wv_web_view;
            CafeWebView cafeWebView0 = (CafeWebView)b.findChildViewById(view0, v);
            if(cafeWebView0 != null) {
                return new f3(((RelativeLayout)view0), contentLoadingProgressBar0, cafeWebView0);
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public RelativeLayout getRoot() {
        return this.b;
    }

    public static f3 inflate(LayoutInflater layoutInflater0) {
        return f3.inflate(layoutInflater0, null, false);
    }

    public static f3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_cafe_web_content, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return f3.bind(view0);
    }
}

