package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class u3 implements a {
    public final LinearLayout b;
    public final RelativeLayout blockButton;
    public final RelativeLayout deleteButton;
    public final RelativeLayout editButton;
    public final RelativeLayout reportButton;
    public final RelativeLayout suspendProfileButton;
    public final RelativeLayout unsuspendProfileButton;

    public u3(LinearLayout linearLayout0, RelativeLayout relativeLayout0, RelativeLayout relativeLayout1, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, RelativeLayout relativeLayout5) {
        super();
        this.b = linearLayout0;
        this.blockButton = relativeLayout0;
        this.deleteButton = relativeLayout1;
        this.editButton = relativeLayout2;
        this.reportButton = relativeLayout3;
        this.suspendProfileButton = relativeLayout4;
        this.unsuspendProfileButton = relativeLayout5;
    }

    public static u3 bind(View view0) {
        int v = T0.block_button;
        View view1 = b.findChildViewById(view0, v);
        if(((RelativeLayout)view1) != null) {
            v = T0.delete_button;
            View view2 = b.findChildViewById(view0, v);
            if(((RelativeLayout)view2) != null) {
                v = T0.edit_button;
                View view3 = b.findChildViewById(view0, v);
                if(((RelativeLayout)view3) != null) {
                    v = T0.report_button;
                    View view4 = b.findChildViewById(view0, v);
                    if(((RelativeLayout)view4) != null) {
                        v = T0.suspend_profile_button;
                        View view5 = b.findChildViewById(view0, v);
                        if(((RelativeLayout)view5) != null) {
                            v = T0.unsuspend_profile_button;
                            View view6 = b.findChildViewById(view0, v);
                            if(((RelativeLayout)view6) != null) {
                                return new u3(((LinearLayout)view0), ((RelativeLayout)view1), ((RelativeLayout)view2), ((RelativeLayout)view3), ((RelativeLayout)view4), ((RelativeLayout)view5), ((RelativeLayout)view6));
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

    public static u3 inflate(LayoutInflater layoutInflater0) {
        return u3.inflate(layoutInflater0, null, false);
    }

    public static u3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_otable_comment_popup, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return u3.bind(view0);
    }
}

