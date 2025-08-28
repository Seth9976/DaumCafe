package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.v5.presentation.screen.view.CafeTab2DepthLayoutComposeView;

public final class n0 implements a {
    public final LinearLayout b;
    public final CafeTab2DepthLayoutComposeView noticeCafeActionTab2DepthLayout;
    public final ViewPager2 viewPager;

    public n0(LinearLayout linearLayout0, CafeTab2DepthLayoutComposeView cafeTab2DepthLayoutComposeView0, ViewPager2 viewPager20) {
        super();
        this.b = linearLayout0;
        this.noticeCafeActionTab2DepthLayout = cafeTab2DepthLayoutComposeView0;
        this.viewPager = viewPager20;
    }

    public static n0 bind(View view0) {
        int v = T0.notice_cafe_action_tab_2_depth_layout;
        CafeTab2DepthLayoutComposeView cafeTab2DepthLayoutComposeView0 = (CafeTab2DepthLayoutComposeView)b.findChildViewById(view0, v);
        if(cafeTab2DepthLayoutComposeView0 != null) {
            v = T0.view_pager;
            ViewPager2 viewPager20 = (ViewPager2)b.findChildViewById(view0, v);
            if(viewPager20 != null) {
                return new n0(((LinearLayout)view0), cafeTab2DepthLayoutComposeView0, viewPager20);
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

    public static n0 inflate(LayoutInflater layoutInflater0) {
        return n0.inflate(layoutInflater0, null, false);
    }

    public static n0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_notice_cafe_action, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return n0.bind(view0);
    }
}

