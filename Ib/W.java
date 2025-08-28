package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentContainerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.search.view.SearchBar;
import net.daum.android.cafe.v5.presentation.screen.view.CafeSwitchComposeView;

public final class w implements a {
    public final LinearLayout b;
    public final CafeSwitchComposeView cbUseRecentQuery;
    public final FragmentContainerView frameSearchMain;
    public final RelativeLayout rlRecentQueryBar;
    public final TextView tvBtnClearRecentQuery;
    public final View viewDimmedArea;
    public final SearchBar viewSearchBar;

    public w(LinearLayout linearLayout0, CafeSwitchComposeView cafeSwitchComposeView0, FragmentContainerView fragmentContainerView0, RelativeLayout relativeLayout0, TextView textView0, View view0, SearchBar searchBar0) {
        super();
        this.b = linearLayout0;
        this.cbUseRecentQuery = cafeSwitchComposeView0;
        this.frameSearchMain = fragmentContainerView0;
        this.rlRecentQueryBar = relativeLayout0;
        this.tvBtnClearRecentQuery = textView0;
        this.viewDimmedArea = view0;
        this.viewSearchBar = searchBar0;
    }

    public static w bind(View view0) {
        int v = T0.cb_use_recent_query;
        View view1 = b.findChildViewById(view0, v);
        if(((CafeSwitchComposeView)view1) != null) {
            v = T0.frame_search_main;
            View view2 = b.findChildViewById(view0, v);
            if(((FragmentContainerView)view2) != null) {
                v = T0.rl_recent_query_bar;
                View view3 = b.findChildViewById(view0, v);
                if(((RelativeLayout)view3) != null) {
                    v = T0.tv_btn_clear_recent_query;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        v = T0.view_dimmed_area;
                        View view5 = b.findChildViewById(view0, v);
                        if(view5 != null) {
                            v = T0.view_search_bar;
                            View view6 = b.findChildViewById(view0, v);
                            if(((SearchBar)view6) != null) {
                                return new w(((LinearLayout)view0), ((CafeSwitchComposeView)view1), ((FragmentContainerView)view2), ((RelativeLayout)view3), ((TextView)view4), view5, ((SearchBar)view6));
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

    public static w inflate(LayoutInflater layoutInflater0) {
        return w.inflate(layoutInflater0, null, false);
    }

    public static w inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.activity_search, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return w.bind(view0);
    }
}

