package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import androidx.databinding.W;
import com.kakao.common.widget.ScrollWrapperLinearLayout;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.codeblock.CodeBlockItem;

public abstract class KeItemCodeBlockBinding extends W {
    public final TextView keCode;
    public final ScrollWrapperLinearLayout keCodeBlockLayout;
    public final HorizontalScrollView keCodeHorizontalScrollView;
    protected boolean mHasFocus;
    protected CodeBlockItem mItem;

    public KeItemCodeBlockBinding(Object object0, View view0, int v, TextView textView0, ScrollWrapperLinearLayout scrollWrapperLinearLayout0, HorizontalScrollView horizontalScrollView0) {
        super(object0, view0, v);
        this.keCode = textView0;
        this.keCodeBlockLayout = scrollWrapperLinearLayout0;
        this.keCodeHorizontalScrollView = horizontalScrollView0;
    }

    public static KeItemCodeBlockBinding bind(View view0) {
        return KeItemCodeBlockBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemCodeBlockBinding bind(View view0, Object object0) {
        return (KeItemCodeBlockBinding)W.bind(object0, view0, layout.ke_item_code_block);
    }

    public boolean getHasFocus() {
        return this.mHasFocus;
    }

    public CodeBlockItem getItem() {
        return this.mItem;
    }

    public static KeItemCodeBlockBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemCodeBlockBinding.inflate(layoutInflater0, null);
    }

    public static KeItemCodeBlockBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemCodeBlockBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemCodeBlockBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemCodeBlockBinding)W.inflateInternal(layoutInflater0, layout.ke_item_code_block, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemCodeBlockBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemCodeBlockBinding)W.inflateInternal(layoutInflater0, layout.ke_item_code_block, null, false, object0);
    }

    public abstract void setHasFocus(boolean arg1);

    public abstract void setItem(CodeBlockItem arg1);
}

