package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.v5.presentation.screen.view.CafeComposeView;

public final class k0 implements a {
    public final LinearLayout b;
    public final CafeComposeView bottomBar;
    public final CafeComposeView navigationBar;
    public final TabLayout tabMyNotice;
    public final ViewPager2 vpMyNotice;

    public k0(LinearLayout linearLayout0, CafeComposeView cafeComposeView0, CafeComposeView cafeComposeView1, TabLayout tabLayout0, ViewPager2 viewPager20) {
        super();
        this.b = linearLayout0;
        this.bottomBar = cafeComposeView0;
        this.navigationBar = cafeComposeView1;
        this.tabMyNotice = tabLayout0;
        this.vpMyNotice = viewPager20;
    }

    public static k0 bind(View view0) {
        int v = T0.bottom_bar;
        View view1 = b.findChildViewById(view0, v);
        if(((CafeComposeView)view1) != null) {
            v = T0.navigation_bar;
            View view2 = b.findChildViewById(view0, v);
            if(((CafeComposeView)view2) != null) {
                v = T0.tab_my_notice;
                View view3 = b.findChildViewById(view0, v);
                if(((TabLayout)view3) != null) {
                    v = T0.vp_my_notice;
                    View view4 = b.findChildViewById(view0, v);
                    if(((ViewPager2)view4) != null) {
                        return new k0(((LinearLayout)view0), ((CafeComposeView)view1), ((CafeComposeView)view2), ((TabLayout)view3), ((ViewPager2)view4));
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

    public LinearLayout getRoot() {
        return this.b;
    }

    public static k0 inflate(LayoutInflater layoutInflater0) {
        return k0.inflate(layoutInflater0, null, false);
    }

    public static k0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_my_notice, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return k0.bind(view0);
    }
}

