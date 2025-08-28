package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.ClearableEditText;

public final class t3 implements a {
    public final LinearLayout b;
    public final ImageView btnSearchInput;
    public final ClearableEditText cetSearchInput;
    public final EditText etSearchInput;
    public final LinearLayout llSearchInput;
    public final RelativeLayout rlLayout;

    public t3(LinearLayout linearLayout0, ImageView imageView0, ClearableEditText clearableEditText0, EditText editText0, LinearLayout linearLayout1, RelativeLayout relativeLayout0) {
        super();
        this.b = linearLayout0;
        this.btnSearchInput = imageView0;
        this.cetSearchInput = clearableEditText0;
        this.etSearchInput = editText0;
        this.llSearchInput = linearLayout1;
        this.rlLayout = relativeLayout0;
    }

    public static t3 bind(View view0) {
        int v = T0.btn_search_input;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageView)view1) != null) {
            v = T0.cet_search_input;
            View view2 = b.findChildViewById(view0, v);
            if(((ClearableEditText)view2) != null) {
                v = T0.et_search_input;
                View view3 = b.findChildViewById(view0, v);
                if(((EditText)view3) != null) {
                    v = T0.rl_layout;
                    View view4 = b.findChildViewById(view0, v);
                    if(((RelativeLayout)view4) != null) {
                        return new t3(((LinearLayout)view0), ((ImageView)view1), ((ClearableEditText)view2), ((EditText)view3), ((LinearLayout)view0), ((RelativeLayout)view4));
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

    public static t3 inflate(LayoutInflater layoutInflater0) {
        return t3.inflate(layoutInflater0, null, false);
    }

    public static t3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_ocafe_search_input_keyword, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return t3.bind(view0);
    }
}

