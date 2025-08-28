package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.plugin.R.layout;

public abstract class KeItemImageGridSingleBinding extends W {
    public final View keItemBorder;
    public final ImageView keItemImage;
    public final ImageView keItemImageRepresentImageBtn;
    protected EventFlow mFlow;
    protected boolean mHasFocus;
    protected boolean mIsEditable;
    protected boolean mIsRepresent;
    protected boolean mRepresentativeImageEnabled;

    public KeItemImageGridSingleBinding(Object object0, View view0, int v, View view1, ImageView imageView0, ImageView imageView1) {
        super(object0, view0, v);
        this.keItemBorder = view1;
        this.keItemImage = imageView0;
        this.keItemImageRepresentImageBtn = imageView1;
    }

    public static KeItemImageGridSingleBinding bind(View view0) {
        return KeItemImageGridSingleBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemImageGridSingleBinding bind(View view0, Object object0) {
        return (KeItemImageGridSingleBinding)W.bind(object0, view0, layout.ke_item_image_grid_single);
    }

    public EventFlow getFlow() {
        return this.mFlow;
    }

    public boolean getHasFocus() {
        return this.mHasFocus;
    }

    public boolean getIsEditable() {
        return this.mIsEditable;
    }

    public boolean getIsRepresent() {
        return this.mIsRepresent;
    }

    public boolean getRepresentativeImageEnabled() {
        return this.mRepresentativeImageEnabled;
    }

    public static KeItemImageGridSingleBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemImageGridSingleBinding.inflate(layoutInflater0, null);
    }

    public static KeItemImageGridSingleBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemImageGridSingleBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemImageGridSingleBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemImageGridSingleBinding)W.inflateInternal(layoutInflater0, layout.ke_item_image_grid_single, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemImageGridSingleBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemImageGridSingleBinding)W.inflateInternal(layoutInflater0, layout.ke_item_image_grid_single, null, false, object0);
    }

    public abstract void setFlow(EventFlow arg1);

    public abstract void setHasFocus(boolean arg1);

    public abstract void setIsEditable(boolean arg1);

    public abstract void setIsRepresent(boolean arg1);

    public abstract void setRepresentativeImageEnabled(boolean arg1);
}

