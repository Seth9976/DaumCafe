package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.opengraph.OpenGraphItem;

public abstract class KeItemOpengraphBinding extends W {
    public final View keItemOpengraphBorder;
    public final TextView keItemOpengraphHostText;
    public final View keItemOpengraphLine;
    public final TextView keItemOpengraphLoading;
    public final ImageView keItemOpengraphThumbnail;
    public final TextView keItemOpengraphTitleText;
    public final RelativeLayout keItemOpengraphWrapper;
    protected boolean mHasFocus;
    protected boolean mIsNowLoading;
    protected OpenGraphItem mItem;

    public KeItemOpengraphBinding(Object object0, View view0, int v, View view1, TextView textView0, View view2, TextView textView1, ImageView imageView0, TextView textView2, RelativeLayout relativeLayout0) {
        super(object0, view0, v);
        this.keItemOpengraphBorder = view1;
        this.keItemOpengraphHostText = textView0;
        this.keItemOpengraphLine = view2;
        this.keItemOpengraphLoading = textView1;
        this.keItemOpengraphThumbnail = imageView0;
        this.keItemOpengraphTitleText = textView2;
        this.keItemOpengraphWrapper = relativeLayout0;
    }

    public static KeItemOpengraphBinding bind(View view0) {
        return KeItemOpengraphBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemOpengraphBinding bind(View view0, Object object0) {
        return (KeItemOpengraphBinding)W.bind(object0, view0, layout.ke_item_opengraph);
    }

    public boolean getHasFocus() {
        return this.mHasFocus;
    }

    public boolean getIsNowLoading() {
        return this.mIsNowLoading;
    }

    public OpenGraphItem getItem() {
        return this.mItem;
    }

    public static KeItemOpengraphBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemOpengraphBinding.inflate(layoutInflater0, null);
    }

    public static KeItemOpengraphBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemOpengraphBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemOpengraphBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemOpengraphBinding)W.inflateInternal(layoutInflater0, layout.ke_item_opengraph, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemOpengraphBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemOpengraphBinding)W.inflateInternal(layoutInflater0, layout.ke_item_opengraph, null, false, object0);
    }

    public abstract void setHasFocus(boolean arg1);

    public abstract void setIsNowLoading(boolean arg1);

    public abstract void setItem(OpenGraphItem arg1);
}

