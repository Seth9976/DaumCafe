package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class z3 implements a {
    public final LinearLayout b;
    public final ImageView btnTutorialClose;
    public final FrameLayout flHeaderWrapper;
    public final FrameLayout flTutorial;
    public final LinearLayout llHotplyBoardArea;
    public final TextView tvHotplyBoardCount;
    public final TextView tvOverLimitDesc;

    public z3(LinearLayout linearLayout0, ImageView imageView0, FrameLayout frameLayout0, FrameLayout frameLayout1, LinearLayout linearLayout1, TextView textView0, TextView textView1) {
        super();
        this.b = linearLayout0;
        this.btnTutorialClose = imageView0;
        this.flHeaderWrapper = frameLayout0;
        this.flTutorial = frameLayout1;
        this.llHotplyBoardArea = linearLayout1;
        this.tvHotplyBoardCount = textView0;
        this.tvOverLimitDesc = textView1;
    }

    public static z3 bind(View view0) {
        int v = T0.btn_tutorial_close;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageView)view1) != null) {
            v = T0.fl_header_wrapper;
            View view2 = b.findChildViewById(view0, v);
            if(((FrameLayout)view2) != null) {
                v = T0.fl_tutorial;
                View view3 = b.findChildViewById(view0, v);
                if(((FrameLayout)view3) != null) {
                    v = T0.ll_hotply_board_area;
                    View view4 = b.findChildViewById(view0, v);
                    if(((LinearLayout)view4) != null) {
                        v = T0.tv_hotply_board_count;
                        View view5 = b.findChildViewById(view0, v);
                        if(((TextView)view5) != null) {
                            v = T0.tv_over_limit_desc;
                            View view6 = b.findChildViewById(view0, v);
                            if(((TextView)view6) != null) {
                                return new z3(((LinearLayout)view0), ((ImageView)view1), ((FrameLayout)view2), ((FrameLayout)view3), ((LinearLayout)view4), ((TextView)view5), ((TextView)view6));
                            }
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

    public LinearLayout getRoot() {
        return this.b;
    }

    public static z3 inflate(LayoutInflater layoutInflater0) {
        return z3.inflate(layoutInflater0, null, false);
    }

    public static z3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_setting_hotply_header, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return z3.bind(view0);
    }
}

