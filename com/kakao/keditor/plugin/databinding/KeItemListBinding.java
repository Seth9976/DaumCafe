package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;

public abstract class KeItemListBinding extends W {
    public final LinearLayout keListItems;

    public KeItemListBinding(Object object0, View view0, int v, LinearLayout linearLayout0) {
        super(object0, view0, v);
        this.keListItems = linearLayout0;
    }

    public static KeItemListBinding bind(View view0) {
        return KeItemListBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemListBinding bind(View view0, Object object0) {
        return (KeItemListBinding)W.bind(object0, view0, layout.ke_item_list);
    }

    public static KeItemListBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemListBinding.inflate(layoutInflater0, null);
    }

    public static KeItemListBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemListBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemListBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemListBinding)W.inflateInternal(layoutInflater0, layout.ke_item_list, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemListBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemListBinding)W.inflateInternal(layoutInflater0, layout.ke_item_list, null, false, object0);
    }
}

