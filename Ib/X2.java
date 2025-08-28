package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class x2 implements a {
    public final ConstraintLayout b;
    public final Group groupSettingItemValue;
    public final ImageView ivArrowMore;
    public final ImageView ivHasNewValueBadge;
    public final ConstraintLayout settingItem;
    public final TextView tvIconIsCafeOnly;
    public final TextView tvIconIsNewSetting;
    public final TextView tvItemDesc;
    public final TextView tvItemTitle;
    public final TextView tvItemValue;

    public x2(ConstraintLayout constraintLayout0, Group group0, ImageView imageView0, ImageView imageView1, ConstraintLayout constraintLayout1, TextView textView0, TextView textView1, TextView textView2, TextView textView3, TextView textView4) {
        super();
        this.b = constraintLayout0;
        this.groupSettingItemValue = group0;
        this.ivArrowMore = imageView0;
        this.ivHasNewValueBadge = imageView1;
        this.settingItem = constraintLayout1;
        this.tvIconIsCafeOnly = textView0;
        this.tvIconIsNewSetting = textView1;
        this.tvItemDesc = textView2;
        this.tvItemTitle = textView3;
        this.tvItemValue = textView4;
    }

    public static x2 bind(View view0) {
        int v = T0.group_setting_item_value;
        View view1 = b.findChildViewById(view0, v);
        if(((Group)view1) != null) {
            v = T0.iv_arrow_more;
            View view2 = b.findChildViewById(view0, v);
            if(((ImageView)view2) != null) {
                v = T0.iv_has_new_value_badge;
                View view3 = b.findChildViewById(view0, v);
                if(((ImageView)view3) != null) {
                    v = T0.tv_icon_is_cafe_only;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        v = T0.tv_icon_is_new_setting;
                        View view5 = b.findChildViewById(view0, v);
                        if(((TextView)view5) != null) {
                            v = T0.tv_item_desc;
                            View view6 = b.findChildViewById(view0, v);
                            if(((TextView)view6) != null) {
                                v = T0.tv_item_title;
                                View view7 = b.findChildViewById(view0, v);
                                if(((TextView)view7) != null) {
                                    v = T0.tv_item_value;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((TextView)view8) != null) {
                                        return new x2(((ConstraintLayout)view0), ((Group)view1), ((ImageView)view2), ((ImageView)view3), ((ConstraintLayout)view0), ((TextView)view4), ((TextView)view5), ((TextView)view6), ((TextView)view7), ((TextView)view8));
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

    public ConstraintLayout getRoot() {
        return this.b;
    }

    public static x2 inflate(LayoutInflater layoutInflater0) {
        return x2.inflate(layoutInflater0, null, false);
    }

    public static x2 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_setting_value, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return x2.bind(view0);
    }
}

