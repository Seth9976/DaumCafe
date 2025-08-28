package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.HorizontalScrollView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.table.TableStyle;

public abstract class KeItemTableBinding extends W {
    public final GridLayout keTableItems;
    public final HorizontalScrollView keTableScrollview;
    protected TableStyle mStyle;

    public KeItemTableBinding(Object object0, View view0, int v, GridLayout gridLayout0, HorizontalScrollView horizontalScrollView0) {
        super(object0, view0, v);
        this.keTableItems = gridLayout0;
        this.keTableScrollview = horizontalScrollView0;
    }

    public static KeItemTableBinding bind(View view0) {
        return KeItemTableBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemTableBinding bind(View view0, Object object0) {
        return (KeItemTableBinding)W.bind(object0, view0, layout.ke_item_table);
    }

    public TableStyle getStyle() {
        return this.mStyle;
    }

    public static KeItemTableBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemTableBinding.inflate(layoutInflater0, null);
    }

    public static KeItemTableBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemTableBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemTableBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemTableBinding)W.inflateInternal(layoutInflater0, layout.ke_item_table, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemTableBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemTableBinding)W.inflateInternal(layoutInflater0, layout.ke_item_table, null, false, object0);
    }

    public abstract void setStyle(TableStyle arg1);
}

