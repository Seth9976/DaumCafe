package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.ClearableEditText;

public final class y3 implements a {
    public final RelativeLayout b;
    public final CheckedTextView ctvSearchCheckGrpCode;
    public final ClearableEditText etClearableSearch;
    public final EditText etSearchQuery;
    public final ImageView ivBtnClose;
    public final ImageView ivBtnSearch;
    public final View viewSearchBarBackground;

    public y3(RelativeLayout relativeLayout0, CheckedTextView checkedTextView0, ClearableEditText clearableEditText0, EditText editText0, ImageView imageView0, ImageView imageView1, View view0) {
        super();
        this.b = relativeLayout0;
        this.ctvSearchCheckGrpCode = checkedTextView0;
        this.etClearableSearch = clearableEditText0;
        this.etSearchQuery = editText0;
        this.ivBtnClose = imageView0;
        this.ivBtnSearch = imageView1;
        this.viewSearchBarBackground = view0;
    }

    public static y3 bind(View view0) {
        int v = T0.ctv_search_check_grp_code;
        View view1 = b.findChildViewById(view0, v);
        if(((CheckedTextView)view1) != null) {
            v = T0.et_clearable_search;
            View view2 = b.findChildViewById(view0, v);
            if(((ClearableEditText)view2) != null) {
                v = T0.et_search_query;
                View view3 = b.findChildViewById(view0, v);
                if(((EditText)view3) != null) {
                    v = T0.iv_btn_close;
                    View view4 = b.findChildViewById(view0, v);
                    if(((ImageView)view4) != null) {
                        v = T0.iv_btn_search;
                        View view5 = b.findChildViewById(view0, v);
                        if(((ImageView)view5) != null) {
                            v = T0.view_search_bar_background;
                            View view6 = b.findChildViewById(view0, v);
                            if(view6 != null) {
                                return new y3(((RelativeLayout)view0), ((CheckedTextView)view1), ((ClearableEditText)view2), ((EditText)view3), ((ImageView)view4), ((ImageView)view5), view6);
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

    public RelativeLayout getRoot() {
        return this.b;
    }

    public static y3 inflate(LayoutInflater layoutInflater0) {
        return y3.inflate(layoutInflater0, null, false);
    }

    public static y3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_search_bar, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return y3.bind(view0);
    }
}

