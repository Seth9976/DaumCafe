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

public final class b1 implements a {
    public final LinearLayout b;
    public final LinearLayout cafeLayoutContent;
    public final TabLayout tabLayout;
    public final ViewPager2 viewPager;

    public b1(LinearLayout linearLayout0, LinearLayout linearLayout1, TabLayout tabLayout0, ViewPager2 viewPager20) {
        super();
        this.b = linearLayout0;
        this.cafeLayoutContent = linearLayout1;
        this.tabLayout = tabLayout0;
        this.viewPager = viewPager20;
    }

    public static b1 bind(View view0) {
        int v = T0.tab_layout;
        TabLayout tabLayout0 = (TabLayout)b.findChildViewById(view0, v);
        if(tabLayout0 != null) {
            v = T0.view_pager;
            ViewPager2 viewPager20 = (ViewPager2)b.findChildViewById(view0, v);
            if(viewPager20 != null) {
                return new b1(((LinearLayout)view0), ((LinearLayout)view0), tabLayout0, viewPager20);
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

    public static b1 inflate(LayoutInflater layoutInflater0) {
        return b1.inflate(layoutInflater0, null, false);
    }

    public static b1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_search_result, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return b1.bind(view0);
    }
}

