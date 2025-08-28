package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;

public final class x implements a {
    public final LinearLayout b;
    public final ImageView back;
    public final TextView btnDelete;
    public final ImageView close;
    public final RelativeLayout draftListEditNavBar;
    public final FrameLayout draftListGuide;
    public final LinearLayout draftListNavBar;
    public final ErrorLayout errorLayout;
    public final ToggleButton selectAll;
    public final TextView startEdit;
    public final RecyclerView tempArticles;

    public x(LinearLayout linearLayout0, ImageView imageView0, TextView textView0, ImageView imageView1, RelativeLayout relativeLayout0, FrameLayout frameLayout0, LinearLayout linearLayout1, ErrorLayout errorLayout0, ToggleButton toggleButton0, TextView textView1, RecyclerView recyclerView0) {
        super();
        this.b = linearLayout0;
        this.back = imageView0;
        this.btnDelete = textView0;
        this.close = imageView1;
        this.draftListEditNavBar = relativeLayout0;
        this.draftListGuide = frameLayout0;
        this.draftListNavBar = linearLayout1;
        this.errorLayout = errorLayout0;
        this.selectAll = toggleButton0;
        this.startEdit = textView1;
        this.tempArticles = recyclerView0;
    }

    public static x bind(View view0) {
        int v = T0.back;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageView)view1) != null) {
            v = T0.btn_delete;
            View view2 = b.findChildViewById(view0, v);
            if(((TextView)view2) != null) {
                v = T0.close;
                View view3 = b.findChildViewById(view0, v);
                if(((ImageView)view3) != null) {
                    v = T0.draft_list_edit_nav_bar;
                    View view4 = b.findChildViewById(view0, v);
                    if(((RelativeLayout)view4) != null) {
                        v = T0.draft_list_guide;
                        View view5 = b.findChildViewById(view0, v);
                        if(((FrameLayout)view5) != null) {
                            v = T0.draft_list_nav_bar;
                            View view6 = b.findChildViewById(view0, v);
                            if(((LinearLayout)view6) != null) {
                                v = T0.error_layout;
                                View view7 = b.findChildViewById(view0, v);
                                if(((ErrorLayout)view7) != null) {
                                    v = T0.select_all;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((ToggleButton)view8) != null) {
                                        v = T0.start_edit;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((TextView)view9) != null) {
                                            v = T0.temp_articles;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((RecyclerView)view10) != null) {
                                                return new x(((LinearLayout)view0), ((ImageView)view1), ((TextView)view2), ((ImageView)view3), ((RelativeLayout)view4), ((FrameLayout)view5), ((LinearLayout)view6), ((ErrorLayout)view7), ((ToggleButton)view8), ((TextView)view9), ((RecyclerView)view10));
                                            }
                                        }
                                    }
                                }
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

    public static x inflate(LayoutInflater layoutInflater0) {
        return x.inflate(layoutInflater0, null, false);
    }

    public static x inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.activity_temp_write_articles, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return x.bind(view0);
    }
}

