package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.W;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.pluginspec.image.ImageItem;

public abstract class KeItemImageBinding extends W {
    public final ImageView keItemImage;
    public final EditText keItemImageCaptionEditText;
    public final ImageView keItemImageGifBadge;
    public final FrameLayout keItemImageLayout;
    public final LinearLayout keItemImageLayoutWrapper;
    public final View keItemImageLoadingLayout;
    public final ImageView keItemImageRepresentImageBtn;
    public final FrameLayout keItemImageWrapper;
    protected EventFlow mFlow;
    protected boolean mHasFocus;
    protected ImageItem mImageItem;
    protected int mPosition;
    protected boolean mRepresentativeImageEnable;
    protected boolean mTooSmallToShow;

    public KeItemImageBinding(Object object0, View view0, int v, ImageView imageView0, EditText editText0, ImageView imageView1, FrameLayout frameLayout0, LinearLayout linearLayout0, View view1, ImageView imageView2, FrameLayout frameLayout1) {
        super(object0, view0, v);
        this.keItemImage = imageView0;
        this.keItemImageCaptionEditText = editText0;
        this.keItemImageGifBadge = imageView1;
        this.keItemImageLayout = frameLayout0;
        this.keItemImageLayoutWrapper = linearLayout0;
        this.keItemImageLoadingLayout = view1;
        this.keItemImageRepresentImageBtn = imageView2;
        this.keItemImageWrapper = frameLayout1;
    }

    public static KeItemImageBinding bind(View view0) {
        return KeItemImageBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemImageBinding bind(View view0, Object object0) {
        return (KeItemImageBinding)W.bind(object0, view0, layout.ke_item_image);
    }

    public EventFlow getFlow() {
        return this.mFlow;
    }

    public boolean getHasFocus() {
        return this.mHasFocus;
    }

    public ImageItem getImageItem() {
        return this.mImageItem;
    }

    public int getPosition() {
        return this.mPosition;
    }

    public boolean getRepresentativeImageEnable() {
        return this.mRepresentativeImageEnable;
    }

    public boolean getTooSmallToShow() {
        return this.mTooSmallToShow;
    }

    public static KeItemImageBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemImageBinding.inflate(layoutInflater0, null);
    }

    public static KeItemImageBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemImageBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemImageBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemImageBinding)W.inflateInternal(layoutInflater0, layout.ke_item_image, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemImageBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemImageBinding)W.inflateInternal(layoutInflater0, layout.ke_item_image, null, false, object0);
    }

    public abstract void setFlow(EventFlow arg1);

    public abstract void setHasFocus(boolean arg1);

    public abstract void setImageItem(ImageItem arg1);

    public abstract void setPosition(int arg1);

    public abstract void setRepresentativeImageEnable(boolean arg1);

    public abstract void setTooSmallToShow(boolean arg1);
}

