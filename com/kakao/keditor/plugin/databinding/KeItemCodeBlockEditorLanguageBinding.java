package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;

public abstract class KeItemCodeBlockEditorLanguageBinding extends W {
    public final TextView languageName;
    protected boolean mIsSelected;
    protected String mLanguage;

    public KeItemCodeBlockEditorLanguageBinding(Object object0, View view0, int v, TextView textView0) {
        super(object0, view0, v);
        this.languageName = textView0;
    }

    public static KeItemCodeBlockEditorLanguageBinding bind(View view0) {
        return KeItemCodeBlockEditorLanguageBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemCodeBlockEditorLanguageBinding bind(View view0, Object object0) {
        return (KeItemCodeBlockEditorLanguageBinding)W.bind(object0, view0, layout.ke_item_code_block_editor_language);
    }

    public boolean getIsSelected() {
        return this.mIsSelected;
    }

    public String getLanguage() {
        return this.mLanguage;
    }

    public static KeItemCodeBlockEditorLanguageBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemCodeBlockEditorLanguageBinding.inflate(layoutInflater0, null);
    }

    public static KeItemCodeBlockEditorLanguageBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemCodeBlockEditorLanguageBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemCodeBlockEditorLanguageBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemCodeBlockEditorLanguageBinding)W.inflateInternal(layoutInflater0, layout.ke_item_code_block_editor_language, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemCodeBlockEditorLanguageBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemCodeBlockEditorLanguageBinding)W.inflateInternal(layoutInflater0, layout.ke_item_code_block_editor_language, null, false, object0);
    }

    public abstract void setIsSelected(boolean arg1);

    public abstract void setLanguage(String arg1);
}

