package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentContainerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.CafeMainTabBarComposeView;

public final class i implements a {
    public final FrameLayout b;
    public final FrameLayout flRoot;
    public final FragmentContainerView fragmentContainer;
    public final CafeMainTabBarComposeView mainTabBar;

    public i(FrameLayout frameLayout0, FrameLayout frameLayout1, FragmentContainerView fragmentContainerView0, CafeMainTabBarComposeView cafeMainTabBarComposeView0) {
        super();
        this.b = frameLayout0;
        this.flRoot = frameLayout1;
        this.fragmentContainer = fragmentContainerView0;
        this.mainTabBar = cafeMainTabBarComposeView0;
    }

    public static i bind(View view0) {
        int v = T0.fragment_container;
        FragmentContainerView fragmentContainerView0 = (FragmentContainerView)b.findChildViewById(view0, v);
        if(fragmentContainerView0 != null) {
            v = T0.main_tab_bar;
            CafeMainTabBarComposeView cafeMainTabBarComposeView0 = (CafeMainTabBarComposeView)b.findChildViewById(view0, v);
            if(cafeMainTabBarComposeView0 != null) {
                return new i(((FrameLayout)view0), ((FrameLayout)view0), fragmentContainerView0, cafeMainTabBarComposeView0);
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public FrameLayout getRoot() {
        return this.b;
    }

    public static i inflate(LayoutInflater layoutInflater0) {
        return i.inflate(layoutInflater0, null, false);
    }

    public static i inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.activity_my_notice, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return i.bind(view0);
    }
}

