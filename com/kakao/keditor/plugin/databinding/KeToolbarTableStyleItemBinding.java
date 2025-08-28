package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.attrs.text.SelectableItem;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuClickedListener;

public abstract class KeToolbarTableStyleItemBinding extends W {
    protected boolean mIsSelected;
    protected SelectableItem mItem;
    protected ToolbarOverlayMenuClickedListener mListener;
    public final ImageView selectorImage;

    public KeToolbarTableStyleItemBinding(Object object0, View view0, int v, ImageView imageView0) {
        super(object0, view0, v);
        this.selectorImage = imageView0;
    }

    public static KeToolbarTableStyleItemBinding bind(View view0) {
        return KeToolbarTableStyleItemBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarTableStyleItemBinding bind(View view0, Object object0) {
        return (KeToolbarTableStyleItemBinding)W.bind(object0, view0, layout.ke_toolbar_table_style_item);
    }

    public boolean getIsSelected() {
        return this.mIsSelected;
    }

    public SelectableItem getItem() {
        return this.mItem;
    }

    public ToolbarOverlayMenuClickedListener getListener() {
        return this.mListener;
    }

    public static KeToolbarTableStyleItemBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarTableStyleItemBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarTableStyleItemBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarTableStyleItemBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarTableStyleItemBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarTableStyleItemBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_table_style_item, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarTableStyleItemBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarTableStyleItemBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_table_style_item, null, false, object0);
    }

    public abstract void setIsSelected(boolean arg1);

    public abstract void setItem(SelectableItem arg1);

    public abstract void setListener(ToolbarOverlayMenuClickedListener arg1);
}

