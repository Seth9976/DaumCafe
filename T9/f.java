package t9;

import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.search.suggest.j;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.widget.webview.CafeWebView;

public final class f {
    public final ViewGroup a;
    public final View b;
    public c c;
    public Gd.f d;
    public View.OnClickListener e;
    public boolean f;

    public f(ViewGroup viewGroup0, View view0) {
        super();
        this.a = viewGroup0;
        this.b = view0;
    }

    public f addScrollListener(Gd.f f0) {
        this.d = f0;
        return this;
    }

    public void attach() {
        ViewGroup viewGroup0 = this.a;
        if(viewGroup0 != null) {
            View view0 = this.b;
            if(view0 != null) {
                if(!(viewGroup0 instanceof FrameLayout) && !(viewGroup0 instanceof RelativeLayout) && !(viewGroup0 instanceof ConstraintLayout)) {
                    throw new IllegalArgumentException("targetViewGroup must be FrameLayout or RelativeLayout.");
                }
                if(!(view0 instanceof AbsListView) && !(view0 instanceof WebView) && !(view0 instanceof RecyclerView)) {
                    throw new IllegalArgumentException("scrollView must be AbsListView or WebView or RecyclerView.");
                }
                ImageView imageView0 = new ImageView(viewGroup0.getContext());
                imageView0.setImageResource(S0.ico_96_topbtn_selector);
                if(viewGroup0 instanceof FrameLayout) {
                    FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(z0.dp2px(0x30), z0.dp2px(61), 0x800055);
                    frameLayout$LayoutParams0.rightMargin = z0.dp2px(18);
                    imageView0.setLayoutParams(frameLayout$LayoutParams0);
                }
                else if(viewGroup0 instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(z0.dp2px(0x30), z0.dp2px(61));
                    relativeLayout$LayoutParams0.addRule(11, -1);
                    relativeLayout$LayoutParams0.addRule(12, -1);
                    relativeLayout$LayoutParams0.rightMargin = z0.dp2px(18);
                    imageView0.setLayoutParams(relativeLayout$LayoutParams0);
                }
                else if(viewGroup0 instanceof ConstraintLayout) {
                    e e0 = new e(z0.dp2px(0x30), z0.dp2px(61));
                    e0.bottomToBottom = 0;
                    e0.endToEnd = 0;
                    e0.rightMargin = z0.dp2px(18);
                    imageView0.setLayoutParams(e0);
                }
                imageView0.setPadding(0, 0, 0, z0.dp2px(13));
                imageView0.setContentDescription(imageView0.getContext().getString(Z0.popular_list_top));
                c c0 = new c(imageView0, new j(6, this, view0));
                this.c = c0;
                if(this.f) {
                    c0.noUseAutoHide();
                }
                if(view0 instanceof AbsListView) {
                    ((AbsListView)view0).setOnScrollListener(new d(this));
                }
                else if(view0 instanceof CafeWebView) {
                    ((CafeWebView)view0).setOnScrollChangedCallback(new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d(this, 8));
                }
                else if(view0 instanceof RecyclerView) {
                    ((RecyclerView)view0).setOnScrollListener(new t9.e(this));
                }
                viewGroup0.addView(imageView0);
            }
        }
    }

    public static f newInstance(ViewGroup viewGroup0, View view0) {
        return new f(viewGroup0, view0);
    }

    public static f newInstance(ViewGroup viewGroup0, View view0, View.OnClickListener view$OnClickListener0) {
        f f0 = new f(viewGroup0, view0);
        f0.e = view$OnClickListener0;
        return f0;
    }

    public f noUseAutoHide() {
        this.f = true;
        return this;
    }
}

