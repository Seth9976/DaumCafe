package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.horizontalrule.HorizontalRuleItem;
import com.kakao.keditor.plugin.itemspec.horizontalrule.HorizontalRuleMenuClickListener;
import com.kakao.keditor.toolbar.category.ToolbarCategory;

public abstract class KeToolbarHorizontalRuleMenuBinding extends W {
    public final ImageView keBtnDelete;
    public final HorizontalScrollView keMenuHorizontalRuleScrollView;
    public final ImageView keMenuHorizontalRuleStyle1;
    public final ImageView keMenuHorizontalRuleStyle2;
    public final ImageView keMenuHorizontalRuleStyle3;
    public final ImageView keMenuHorizontalRuleStyle4;
    public final ImageView keMenuHorizontalRuleStyle5;
    public final ImageView keMenuHorizontalRuleStyle6;
    public final ImageView keMenuHorizontalRuleStyle7;
    public final ImageView keMenuHorizontalRuleStyle8;
    protected ToolbarCategory mActiveCategory;
    protected boolean mDisplayMenu;
    protected HorizontalRuleItem mHorizontalRule;
    protected HorizontalRuleMenuClickListener mListener;

    public KeToolbarHorizontalRuleMenuBinding(Object object0, View view0, int v, ImageView imageView0, HorizontalScrollView horizontalScrollView0, ImageView imageView1, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8) {
        super(object0, view0, v);
        this.keBtnDelete = imageView0;
        this.keMenuHorizontalRuleScrollView = horizontalScrollView0;
        this.keMenuHorizontalRuleStyle1 = imageView1;
        this.keMenuHorizontalRuleStyle2 = imageView2;
        this.keMenuHorizontalRuleStyle3 = imageView3;
        this.keMenuHorizontalRuleStyle4 = imageView4;
        this.keMenuHorizontalRuleStyle5 = imageView5;
        this.keMenuHorizontalRuleStyle6 = imageView6;
        this.keMenuHorizontalRuleStyle7 = imageView7;
        this.keMenuHorizontalRuleStyle8 = imageView8;
    }

    public static KeToolbarHorizontalRuleMenuBinding bind(View view0) {
        return KeToolbarHorizontalRuleMenuBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarHorizontalRuleMenuBinding bind(View view0, Object object0) {
        return (KeToolbarHorizontalRuleMenuBinding)W.bind(object0, view0, layout.ke_toolbar_horizontal_rule_menu);
    }

    public ToolbarCategory getActiveCategory() {
        return this.mActiveCategory;
    }

    public boolean getDisplayMenu() {
        return this.mDisplayMenu;
    }

    public HorizontalRuleItem getHorizontalRule() {
        return this.mHorizontalRule;
    }

    public HorizontalRuleMenuClickListener getListener() {
        return this.mListener;
    }

    public static KeToolbarHorizontalRuleMenuBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarHorizontalRuleMenuBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarHorizontalRuleMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarHorizontalRuleMenuBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarHorizontalRuleMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarHorizontalRuleMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_horizontal_rule_menu, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarHorizontalRuleMenuBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarHorizontalRuleMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_horizontal_rule_menu, null, false, object0);
    }

    public abstract void setActiveCategory(ToolbarCategory arg1);

    public abstract void setDisplayMenu(boolean arg1);

    public abstract void setHorizontalRule(HorizontalRuleItem arg1);

    public abstract void setListener(HorizontalRuleMenuClickListener arg1);
}

