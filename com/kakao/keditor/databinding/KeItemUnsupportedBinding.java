package com.kakao.keditor.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.W;
import com.kakao.keditor.R.layout;
import com.kakao.keditor.plugin.itemspec.unsupport.UnSupportedItem;

public abstract class KeItemUnsupportedBinding extends W {
    public final View keItemHorizontalRuleBorderView;
    public final ImageView kePluginUnknownImage;
    public final TextView kePluginUnknownText;
    protected boolean mHasFocus;
    protected UnSupportedItem mUnSupportedItem;

    public KeItemUnsupportedBinding(Object object0, View view0, int v, View view1, ImageView imageView0, TextView textView0) {
        super(object0, view0, v);
        this.keItemHorizontalRuleBorderView = view1;
        this.kePluginUnknownImage = imageView0;
        this.kePluginUnknownText = textView0;
    }

    public static KeItemUnsupportedBinding bind(View view0) {
        return KeItemUnsupportedBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemUnsupportedBinding bind(View view0, Object object0) {
        return (KeItemUnsupportedBinding)W.bind(object0, view0, layout.ke_item_unsupported);
    }

    public boolean getHasFocus() {
        return this.mHasFocus;
    }

    public UnSupportedItem getUnSupportedItem() {
        return this.mUnSupportedItem;
    }

    public static KeItemUnsupportedBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemUnsupportedBinding.inflate(layoutInflater0, null);
    }

    public static KeItemUnsupportedBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemUnsupportedBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemUnsupportedBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemUnsupportedBinding)W.inflateInternal(layoutInflater0, layout.ke_item_unsupported, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemUnsupportedBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemUnsupportedBinding)W.inflateInternal(layoutInflater0, layout.ke_item_unsupported, null, false, object0);
    }

    public abstract void setHasFocus(boolean arg1);

    public abstract void setUnSupportedItem(UnSupportedItem arg1);
}

