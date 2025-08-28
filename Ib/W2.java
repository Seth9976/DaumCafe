package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class w2 implements a {
    public final ConstraintLayout b;
    public final ConstraintLayout settingItem;
    public final TextView tvIconIsCafeOnly;
    public final TextView tvIconIsNewSetting;
    public final TextView tvItemDesc;
    public final TextView tvItemTitle;

    public w2(ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1, TextView textView0, TextView textView1, TextView textView2, TextView textView3) {
        super();
        this.b = constraintLayout0;
        this.settingItem = constraintLayout1;
        this.tvIconIsCafeOnly = textView0;
        this.tvIconIsNewSetting = textView1;
        this.tvItemDesc = textView2;
        this.tvItemTitle = textView3;
    }

    public static w2 bind(View view0) {
        int v = T0.tv_icon_is_cafe_only;
        View view1 = b.findChildViewById(view0, v);
        if(((TextView)view1) != null) {
            v = T0.tv_icon_is_new_setting;
            View view2 = b.findChildViewById(view0, v);
            if(((TextView)view2) != null) {
                v = T0.tv_item_desc;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.tv_item_title;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        return new w2(((ConstraintLayout)view0), ((ConstraintLayout)view0), ((TextView)view1), ((TextView)view2), ((TextView)view3), ((TextView)view4));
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

    public ConstraintLayout getRoot() {
        return this.b;
    }

    public static w2 inflate(LayoutInflater layoutInflater0) {
        return w2.inflate(layoutInflater0, null, false);
    }

    public static w2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_setting_text, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return w2.bind(view0);
    }
}

