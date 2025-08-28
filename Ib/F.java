package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentContainerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.CafeMainTabBarComposeView;

public final class f implements a {
    public final DrawerLayout b;
    public final FragmentContainerView contentView;
    public final DrawerLayout drawerLayout;
    public final FrameLayout drawerLeftPopular;
    public final FrameLayout drawerRightOcafe;
    public final FrameLayout flFullContent;
    public final CafeMainTabBarComposeView mainTabBar;

    public f(DrawerLayout drawerLayout0, FragmentContainerView fragmentContainerView0, DrawerLayout drawerLayout1, FrameLayout frameLayout0, FrameLayout frameLayout1, FrameLayout frameLayout2, CafeMainTabBarComposeView cafeMainTabBarComposeView0) {
        super();
        this.b = drawerLayout0;
        this.contentView = fragmentContainerView0;
        this.drawerLayout = drawerLayout1;
        this.drawerLeftPopular = frameLayout0;
        this.drawerRightOcafe = frameLayout1;
        this.flFullContent = frameLayout2;
        this.mainTabBar = cafeMainTabBarComposeView0;
    }

    public static f bind(View view0) {
        int v = T0.content_view;
        View view1 = b.findChildViewById(view0, v);
        if(((FragmentContainerView)view1) != null) {
            v = T0.drawer_left_popular;
            View view2 = b.findChildViewById(view0, v);
            if(((FrameLayout)view2) != null) {
                v = T0.drawer_right_ocafe;
                View view3 = b.findChildViewById(view0, v);
                if(((FrameLayout)view3) != null) {
                    v = T0.fl_full_content;
                    View view4 = b.findChildViewById(view0, v);
                    if(((FrameLayout)view4) != null) {
                        v = T0.main_tab_bar;
                        View view5 = b.findChildViewById(view0, v);
                        if(((CafeMainTabBarComposeView)view5) != null) {
                            return new f(((DrawerLayout)view0), ((FragmentContainerView)view1), ((DrawerLayout)view0), ((FrameLayout)view2), ((FrameLayout)view3), ((FrameLayout)view4), ((CafeMainTabBarComposeView)view5));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public DrawerLayout getRoot() {
        return this.b;
    }

    public static f inflate(LayoutInflater layoutInflater0) {
        return f.inflate(layoutInflater0, null, false);
    }

    public static f inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.activity_home_main, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return f.bind(view0);
    }
}

