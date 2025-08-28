package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItem;
import com.kakao.keditor.plugin.pluginspec.imagegrid.layout.KeditorImageGridLayout;

public abstract class KeItemImageGridBinding extends W {
    public final KeditorImageGridLayout keImageGridLayout;
    public final View keItemImageGridBorderView;
    public final EditText keItemImageGridCaptionEditText;
    public final FrameLayout keItemImageGridLayoutWrapper;
    protected boolean mHasFocus;
    protected ImageGridItem mImageGridItem;

    public KeItemImageGridBinding(Object object0, View view0, int v, KeditorImageGridLayout keditorImageGridLayout0, View view1, EditText editText0, FrameLayout frameLayout0) {
        super(object0, view0, v);
        this.keImageGridLayout = keditorImageGridLayout0;
        this.keItemImageGridBorderView = view1;
        this.keItemImageGridCaptionEditText = editText0;
        this.keItemImageGridLayoutWrapper = frameLayout0;
    }

    public static KeItemImageGridBinding bind(View view0) {
        return KeItemImageGridBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemImageGridBinding bind(View view0, Object object0) {
        return (KeItemImageGridBinding)W.bind(object0, view0, layout.ke_item_image_grid);
    }

    public boolean getHasFocus() {
        return this.mHasFocus;
    }

    public ImageGridItem getImageGridItem() {
        return this.mImageGridItem;
    }

    public static KeItemImageGridBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemImageGridBinding.inflate(layoutInflater0, null);
    }

    public static KeItemImageGridBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemImageGridBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemImageGridBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemImageGridBinding)W.inflateInternal(layoutInflater0, layout.ke_item_image_grid, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemImageGridBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemImageGridBinding)W.inflateInternal(layoutInflater0, layout.ke_item_image_grid, null, false, object0);
    }

    public abstract void setHasFocus(boolean arg1);

    public abstract void setImageGridItem(ImageGridItem arg1);
}

