package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.cafelayout.tabbar.CafeBottomTabBarComposeView;
import net.daum.android.cafe.widget.webview.CafeWebContentView;

public final class y implements a {
    public final LinearLayout b;
    public final CafeBottomTabBarComposeView bottomTabBar;
    public final CafeWebContentView cafeWebContentView;

    public y(LinearLayout linearLayout0, CafeBottomTabBarComposeView cafeBottomTabBarComposeView0, CafeWebContentView cafeWebContentView0) {
        super();
        this.b = linearLayout0;
        this.bottomTabBar = cafeBottomTabBarComposeView0;
        this.cafeWebContentView = cafeWebContentView0;
    }

    public static y bind(View view0) {
        int v = T0.bottom_tab_bar;
        CafeBottomTabBarComposeView cafeBottomTabBarComposeView0 = (CafeBottomTabBarComposeView)b.findChildViewById(view0, v);
        if(cafeBottomTabBarComposeView0 != null) {
            v = T0.cafe_web_content_view;
            CafeWebContentView cafeWebContentView0 = (CafeWebContentView)b.findChildViewById(view0, v);
            if(cafeWebContentView0 != null) {
                return new y(((LinearLayout)view0), cafeBottomTabBarComposeView0, cafeWebContentView0);
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public LinearLayout getRoot() {
        return this.b;
    }

    public static y inflate(LayoutInflater layoutInflater0) {
        return y.inflate(layoutInflater0, null, false);
    }

    public static y inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.activity_web_browser, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return y.bind(view0);
    }
}

