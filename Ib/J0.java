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

public final class j0 implements a {
    public final TabLayout activityMyHomeTabwidget;
    public final ViewPager2 activityMyHomeViewpager;
    public final LinearLayout b;
    public final CafeComposeView navigationBar;

    public j0(LinearLayout linearLayout0, ViewPager2 viewPager20, TabLayout tabLayout0, CafeComposeView cafeComposeView0) {
        super();
        this.b = linearLayout0;
        this.activityMyHomeTabwidget = tabLayout0;
        this.activityMyHomeViewpager = viewPager20;
        this.navigationBar = cafeComposeView0;
    }

    public static j0 bind(View view0) {
        int v = T0.activity_my_home_tabwidget;
        TabLayout tabLayout0 = (TabLayout)b.findChildViewById(view0, v);
        if(tabLayout0 != null) {
            v = T0.activity_my_home_viewpager;
            ViewPager2 viewPager20 = (ViewPager2)b.findChildViewById(view0, v);
            if(viewPager20 != null) {
                v = T0.navigation_bar;
                CafeComposeView cafeComposeView0 = (CafeComposeView)b.findChildViewById(view0, v);
                if(cafeComposeView0 != null) {
                    return new j0(((LinearLayout)view0), viewPager20, tabLayout0, cafeComposeView0);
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

    public static j0 inflate(LayoutInflater layoutInflater0) {
        return j0.inflate(layoutInflater0, null, false);
    }

    public static j0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_my_home, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return j0.bind(view0);
    }
}

