package com.kakao.keditor.plugin.databinding;

import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.table.TableCellBackgroundView;
import com.kakao.keditor.widget.KeditorEditText;

public abstract class KeItemTableCellBinding extends W {
    public final TableCellBackgroundView keTableCellBackground;
    public final KeditorEditText keTableCellContent;
    protected double mCellWidth;
    protected int mFontColor;
    protected SpannableStringBuilder mText;

    public KeItemTableCellBinding(Object object0, View view0, int v, TableCellBackgroundView tableCellBackgroundView0, KeditorEditText keditorEditText0) {
        super(object0, view0, v);
        this.keTableCellBackground = tableCellBackgroundView0;
        this.keTableCellContent = keditorEditText0;
    }

    public static KeItemTableCellBinding bind(View view0) {
        return KeItemTableCellBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemTableCellBinding bind(View view0, Object object0) {
        return (KeItemTableCellBinding)W.bind(object0, view0, layout.ke_item_table_cell);
    }

    public double getCellWidth() {
        return this.mCellWidth;
    }

    public int getFontColor() {
        return this.mFontColor;
    }

    public SpannableStringBuilder getText() {
        return this.mText;
    }

    public static KeItemTableCellBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemTableCellBinding.inflate(layoutInflater0, null);
    }

    public static KeItemTableCellBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemTableCellBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemTableCellBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemTableCellBinding)W.inflateInternal(layoutInflater0, layout.ke_item_table_cell, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemTableCellBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemTableCellBinding)W.inflateInternal(layoutInflater0, layout.ke_item_table_cell, null, false, object0);
    }

    public abstract void setCellWidth(double arg1);

    public abstract void setFontColor(int arg1);

    public abstract void setText(SpannableStringBuilder arg1);
}

