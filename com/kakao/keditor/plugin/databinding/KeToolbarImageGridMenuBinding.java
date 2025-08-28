package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItem;
import com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener;

public abstract class KeToolbarImageGridMenuBinding extends W {
    public final ImageView keBtnDelete;
    public final HorizontalScrollView keMenuHorizontalRuleScrollView;
    public final ImageView keMenuImageGridOpenEditor;
    protected boolean mDisplayMenu;
    protected ImageGridItem mImageGrid;
    protected MediaMenuClickListener mMediaMenuListener;

    public KeToolbarImageGridMenuBinding(Object object0, View view0, int v, ImageView imageView0, HorizontalScrollView horizontalScrollView0, ImageView imageView1) {
        super(object0, view0, v);
        this.keBtnDelete = imageView0;
        this.keMenuHorizontalRuleScrollView = horizontalScrollView0;
        this.keMenuImageGridOpenEditor = imageView1;
    }

    public static KeToolbarImageGridMenuBinding bind(View view0) {
        return KeToolbarImageGridMenuBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarImageGridMenuBinding bind(View view0, Object object0) {
        return (KeToolbarImageGridMenuBinding)W.bind(object0, view0, layout.ke_toolbar_image_grid_menu);
    }

    public boolean getDisplayMenu() {
        return this.mDisplayMenu;
    }

    public ImageGridItem getImageGrid() {
        return this.mImageGrid;
    }

    public MediaMenuClickListener getMediaMenuListener() {
        return this.mMediaMenuListener;
    }

    public static KeToolbarImageGridMenuBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarImageGridMenuBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarImageGridMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarImageGridMenuBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarImageGridMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarImageGridMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_image_grid_menu, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarImageGridMenuBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarImageGridMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_image_grid_menu, null, false, object0);
    }

    public abstract void setDisplayMenu(boolean arg1);

    public abstract void setImageGrid(ImageGridItem arg1);

    public abstract void setMediaMenuListener(MediaMenuClickListener arg1);
}

