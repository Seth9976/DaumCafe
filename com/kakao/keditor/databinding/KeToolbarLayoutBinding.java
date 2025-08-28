package com.kakao.keditor.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.W;
import com.kakao.keditor.R.layout;
import com.kakao.keditor.toolbar.category.OverlayCategory;
import com.kakao.keditor.toolbar.category.ToolbarCategory;

public abstract class KeToolbarLayoutBinding extends W {
    public final ImageView keBtnExtra;
    public final LinearLayout keMenuContainer;
    public final ImageView keMenuMore;
    public final FrameLayout keMenuRoot;
    protected ToolbarCategory mActiveCategory;
    protected OverlayCategory mActiveOverlayCategory;
    protected int mExtraButtonContentDescriptionSrc;
    protected int mExtraButtonSrc;
    protected boolean mIsEnableExtra;
    public final FrameLayout overlay;

    public KeToolbarLayoutBinding(Object object0, View view0, int v, ImageView imageView0, LinearLayout linearLayout0, ImageView imageView1, FrameLayout frameLayout0, FrameLayout frameLayout1) {
        super(object0, view0, v);
        this.keBtnExtra = imageView0;
        this.keMenuContainer = linearLayout0;
        this.keMenuMore = imageView1;
        this.keMenuRoot = frameLayout0;
        this.overlay = frameLayout1;
    }

    public static KeToolbarLayoutBinding bind(View view0) {
        return KeToolbarLayoutBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarLayoutBinding bind(View view0, Object object0) {
        return (KeToolbarLayoutBinding)W.bind(object0, view0, layout.ke_toolbar_layout);
    }

    public ToolbarCategory getActiveCategory() {
        return this.mActiveCategory;
    }

    public OverlayCategory getActiveOverlayCategory() {
        return this.mActiveOverlayCategory;
    }

    public int getExtraButtonContentDescriptionSrc() {
        return this.mExtraButtonContentDescriptionSrc;
    }

    public int getExtraButtonSrc() {
        return this.mExtraButtonSrc;
    }

    public boolean getIsEnableExtra() {
        return this.mIsEnableExtra;
    }

    public static KeToolbarLayoutBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarLayoutBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarLayoutBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarLayoutBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarLayoutBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarLayoutBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_layout, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarLayoutBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarLayoutBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_layout, null, false, object0);
    }

    public abstract void setActiveCategory(ToolbarCategory arg1);

    public abstract void setActiveOverlayCategory(OverlayCategory arg1);

    public abstract void setExtraButtonContentDescriptionSrc(int arg1);

    public abstract void setExtraButtonSrc(int arg1);

    public abstract void setIsEnableExtra(boolean arg1);
}

