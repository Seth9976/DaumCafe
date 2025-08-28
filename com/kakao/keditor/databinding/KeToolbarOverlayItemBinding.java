package com.kakao.keditor.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.W;
import com.kakao.keditor.R.layout;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuClickedListener;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuItem;

public abstract class KeToolbarOverlayItemBinding extends W {
    protected boolean mIsSelected;
    protected ToolbarOverlayMenuItem mItem;
    protected ToolbarOverlayMenuClickedListener mListener;

    public KeToolbarOverlayItemBinding(Object object0, View view0, int v) {
        super(object0, view0, v);
    }

    public static KeToolbarOverlayItemBinding bind(View view0) {
        return KeToolbarOverlayItemBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarOverlayItemBinding bind(View view0, Object object0) {
        return (KeToolbarOverlayItemBinding)W.bind(object0, view0, layout.ke_toolbar_overlay_item);
    }

    public boolean getIsSelected() {
        return this.mIsSelected;
    }

    public ToolbarOverlayMenuItem getItem() {
        return this.mItem;
    }

    public ToolbarOverlayMenuClickedListener getListener() {
        return this.mListener;
    }

    public static KeToolbarOverlayItemBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarOverlayItemBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarOverlayItemBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarOverlayItemBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarOverlayItemBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarOverlayItemBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_overlay_item, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarOverlayItemBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarOverlayItemBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_overlay_item, null, false, object0);
    }

    public abstract void setIsSelected(boolean arg1);

    public abstract void setItem(ToolbarOverlayMenuItem arg1);

    public abstract void setListener(ToolbarOverlayMenuClickedListener arg1);
}

