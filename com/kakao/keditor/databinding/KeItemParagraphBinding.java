package com.kakao.keditor.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.W;
import com.kakao.keditor.R.layout;
import com.kakao.keditor.widget.KeditorEditText;

public abstract class KeItemParagraphBinding extends W {
    public final KeditorEditText keParagraphEdit;

    public KeItemParagraphBinding(Object object0, View view0, int v, KeditorEditText keditorEditText0) {
        super(object0, view0, v);
        this.keParagraphEdit = keditorEditText0;
    }

    public static KeItemParagraphBinding bind(View view0) {
        return KeItemParagraphBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemParagraphBinding bind(View view0, Object object0) {
        return (KeItemParagraphBinding)W.bind(object0, view0, layout.ke_item_paragraph);
    }

    public static KeItemParagraphBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemParagraphBinding.inflate(layoutInflater0, null);
    }

    public static KeItemParagraphBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemParagraphBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemParagraphBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemParagraphBinding)W.inflateInternal(layoutInflater0, layout.ke_item_paragraph, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemParagraphBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemParagraphBinding)W.inflateInternal(layoutInflater0, layout.ke_item_paragraph, null, false, object0);
    }
}

