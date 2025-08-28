package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.v5.presentation.screen.view.CafeSwitchComposeView;

public final class u2 implements a {
    public final ConstraintLayout b;
    public final ImageView ivHasNewValueBadge;
    public final ConstraintLayout settingItem;
    public final CafeSwitchComposeView swItemCheck;
    public final TextView tvIconIsCafeOnly;
    public final TextView tvIconIsNewSetting;
    public final TextView tvItemDesc;
    public final TextView tvItemTitle;

    public u2(ConstraintLayout constraintLayout0, ImageView imageView0, ConstraintLayout constraintLayout1, CafeSwitchComposeView cafeSwitchComposeView0, TextView textView0, TextView textView1, TextView textView2, TextView textView3) {
        super();
        this.b = constraintLayout0;
        this.ivHasNewValueBadge = imageView0;
        this.settingItem = constraintLayout1;
        this.swItemCheck = cafeSwitchComposeView0;
        this.tvIconIsCafeOnly = textView0;
        this.tvIconIsNewSetting = textView1;
        this.tvItemDesc = textView2;
        this.tvItemTitle = textView3;
    }

    public static u2 bind(View view0) {
        int v = T0.iv_has_new_value_badge;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageView)view1) != null) {
            v = T0.sw_item_check;
            View view2 = b.findChildViewById(view0, v);
            if(((CafeSwitchComposeView)view2) != null) {
                v = T0.tv_icon_is_cafe_only;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.tv_icon_is_new_setting;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        v = T0.tv_item_desc;
                        View view5 = b.findChildViewById(view0, v);
                        if(((TextView)view5) != null) {
                            v = T0.tv_item_title;
                            View view6 = b.findChildViewById(view0, v);
                            if(((TextView)view6) != null) {
                                return new u2(((ConstraintLayout)view0), ((ImageView)view1), ((ConstraintLayout)view0), ((CafeSwitchComposeView)view2), ((TextView)view3), ((TextView)view4), ((TextView)view5), ((TextView)view6));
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

    public ConstraintLayout getRoot() {
        return this.b;
    }

    public static u2 inflate(LayoutInflater layoutInflater0) {
        return u2.inflate(layoutInflater0, null, false);
    }

    public static u2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_setting_checkbox, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return u2.bind(view0);
    }
}

