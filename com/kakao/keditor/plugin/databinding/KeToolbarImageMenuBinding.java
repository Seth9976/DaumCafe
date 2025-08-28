package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener;
import com.kakao.keditor.plugin.pluginspec.image.ImageItem;
import java.util.List;

public abstract class KeToolbarImageMenuBinding extends W {
    public final ImageView imageAlign;
    public final ImageView keBtnDelete;
    public final ImageView keBtnImageEdit;
    public final ImageView keBtnImageFitContent;
    public final ImageView keBtnImageMatchParent;
    public final ImageView keBtnImageOriginCenter;
    public final ImageView keBtnLink;
    public final LinearLayout keMenuImageEditLayout;
    protected boolean mDisplayMenu;
    protected ImageItem mImageItem;
    protected List mImageStyles;
    protected boolean mIsEnableImageEdit;
    protected MediaMenuClickListener mMediaMenuListener;

    public KeToolbarImageMenuBinding(Object object0, View view0, int v, ImageView imageView0, ImageView imageView1, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, LinearLayout linearLayout0) {
        super(object0, view0, v);
        this.imageAlign = imageView0;
        this.keBtnDelete = imageView1;
        this.keBtnImageEdit = imageView2;
        this.keBtnImageFitContent = imageView3;
        this.keBtnImageMatchParent = imageView4;
        this.keBtnImageOriginCenter = imageView5;
        this.keBtnLink = imageView6;
        this.keMenuImageEditLayout = linearLayout0;
    }

    public static KeToolbarImageMenuBinding bind(View view0) {
        return KeToolbarImageMenuBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarImageMenuBinding bind(View view0, Object object0) {
        return (KeToolbarImageMenuBinding)W.bind(object0, view0, layout.ke_toolbar_image_menu);
    }

    public boolean getDisplayMenu() {
        return this.mDisplayMenu;
    }

    public ImageItem getImageItem() {
        return this.mImageItem;
    }

    public List getImageStyles() {
        return this.mImageStyles;
    }

    public boolean getIsEnableImageEdit() {
        return this.mIsEnableImageEdit;
    }

    public MediaMenuClickListener getMediaMenuListener() {
        return this.mMediaMenuListener;
    }

    public static KeToolbarImageMenuBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarImageMenuBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarImageMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarImageMenuBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarImageMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarImageMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_image_menu, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarImageMenuBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarImageMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_image_menu, null, false, object0);
    }

    public abstract void setDisplayMenu(boolean arg1);

    public abstract void setImageItem(ImageItem arg1);

    public abstract void setImageStyles(List arg1);

    public abstract void setIsEnableImageEdit(boolean arg1);

    public abstract void setMediaMenuListener(MediaMenuClickListener arg1);
}

