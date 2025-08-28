package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.horizontalrule.HorizontalRuleItem;

public abstract class KeItemHorizontalRuleBinding extends W {
    public final ImageView keItemHorizontalRule;
    public final View keItemHorizontalRuleBorderView;
    protected boolean mHasFocus;
    protected HorizontalRuleItem mHorizontalRule;

    public KeItemHorizontalRuleBinding(Object object0, View view0, int v, ImageView imageView0, View view1) {
        super(object0, view0, v);
        this.keItemHorizontalRule = imageView0;
        this.keItemHorizontalRuleBorderView = view1;
    }

    public static KeItemHorizontalRuleBinding bind(View view0) {
        return KeItemHorizontalRuleBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemHorizontalRuleBinding bind(View view0, Object object0) {
        return (KeItemHorizontalRuleBinding)W.bind(object0, view0, layout.ke_item_horizontal_rule);
    }

    public boolean getHasFocus() {
        return this.mHasFocus;
    }

    public HorizontalRuleItem getHorizontalRule() {
        return this.mHorizontalRule;
    }

    public static KeItemHorizontalRuleBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemHorizontalRuleBinding.inflate(layoutInflater0, null);
    }

    public static KeItemHorizontalRuleBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemHorizontalRuleBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemHorizontalRuleBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemHorizontalRuleBinding)W.inflateInternal(layoutInflater0, layout.ke_item_horizontal_rule, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemHorizontalRuleBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemHorizontalRuleBinding)W.inflateInternal(layoutInflater0, layout.ke_item_horizontal_rule, null, false, object0);
    }

    public abstract void setHasFocus(boolean arg1);

    public abstract void setHorizontalRule(HorizontalRuleItem arg1);
}

