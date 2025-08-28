package com.kakao.keditor.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.R.layout;
import com.kakao.keditor.plugin.attrs.text.SelectableItem;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuClickedListener;

public abstract class KeToolbarSelectableItemBinding extends W {
    public final ImageView itemCheck;
    protected boolean mIsSelected;
    protected SelectableItem mItem;
    protected ToolbarOverlayMenuClickedListener mListener;
    public final ImageView selectorImage;

    public KeToolbarSelectableItemBinding(Object object0, View view0, int v, ImageView imageView0, ImageView imageView1) {
        super(object0, view0, v);
        this.itemCheck = imageView0;
        this.selectorImage = imageView1;
    }

    public static KeToolbarSelectableItemBinding bind(View view0) {
        return KeToolbarSelectableItemBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarSelectableItemBinding bind(View view0, Object object0) {
        return (KeToolbarSelectableItemBinding)W.bind(object0, view0, layout.ke_toolbar_selectable_item);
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

    public static KeToolbarSelectableItemBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarSelectableItemBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarSelectableItemBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarSelectableItemBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarSelectableItemBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarSelectableItemBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_selectable_item, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarSelectableItemBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarSelectableItemBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_selectable_item, null, false, object0);
    }

    public abstract void setIsSelected(boolean arg1);

    public abstract void setItem(SelectableItem arg1);

    public abstract void setListener(ToolbarOverlayMenuClickedListener arg1);
}

