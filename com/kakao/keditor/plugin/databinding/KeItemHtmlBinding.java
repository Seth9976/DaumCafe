package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;

public abstract class KeItemHtmlBinding extends W {
    public final View keItemBorderView;
    public final ImageView kePluginHtmlImage;
    public final TextView kePluginHtmlText;
    protected boolean mHasFocus;

    public KeItemHtmlBinding(Object object0, View view0, int v, View view1, ImageView imageView0, TextView textView0) {
        super(object0, view0, v);
        this.keItemBorderView = view1;
        this.kePluginHtmlImage = imageView0;
        this.kePluginHtmlText = textView0;
    }

    public static KeItemHtmlBinding bind(View view0) {
        return KeItemHtmlBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemHtmlBinding bind(View view0, Object object0) {
        return (KeItemHtmlBinding)W.bind(object0, view0, layout.ke_item_html);
    }

    public boolean getHasFocus() {
        return this.mHasFocus;
    }

    public static KeItemHtmlBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemHtmlBinding.inflate(layoutInflater0, null);
    }

    public static KeItemHtmlBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemHtmlBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemHtmlBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemHtmlBinding)W.inflateInternal(layoutInflater0, layout.ke_item_html, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemHtmlBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemHtmlBinding)W.inflateInternal(layoutInflater0, layout.ke_item_html, null, false, object0);
    }

    public abstract void setHasFocus(boolean arg1);
}

