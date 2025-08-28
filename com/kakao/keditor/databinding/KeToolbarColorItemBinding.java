package com.kakao.keditor.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.R.layout;
import com.kakao.keditor.plugin.attrs.text.ColorType;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuClickedListener;

public abstract class KeToolbarColorItemBinding extends W {
    public final ImageView itemCheck;
    protected boolean mIsSelected;
    protected ColorType mItem;
    protected ToolbarOverlayMenuClickedListener mListener;
    public final ImageView selectorImage;

    public KeToolbarColorItemBinding(Object object0, View view0, int v, ImageView imageView0, ImageView imageView1) {
        super(object0, view0, v);
        this.itemCheck = imageView0;
        this.selectorImage = imageView1;
    }

    public static KeToolbarColorItemBinding bind(View view0) {
        return KeToolbarColorItemBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarColorItemBinding bind(View view0, Object object0) {
        return (KeToolbarColorItemBinding)W.bind(object0, view0, layout.ke_toolbar_color_item);
    }

    public boolean getIsSelected() {
        return this.mIsSelected;
    }

    public ColorType getItem() {
        return this.mItem;
    }

    public ToolbarOverlayMenuClickedListener getListener() {
        return this.mListener;
    }

    public static KeToolbarColorItemBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarColorItemBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarColorItemBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarColorItemBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarColorItemBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarColorItemBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_color_item, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarColorItemBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarColorItemBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_color_item, null, false, object0);
    }

    public abstract void setIsSelected(boolean arg1);

    public abstract void setItem(ColorType arg1);

    public abstract void setListener(ToolbarOverlayMenuClickedListener arg1);
}

