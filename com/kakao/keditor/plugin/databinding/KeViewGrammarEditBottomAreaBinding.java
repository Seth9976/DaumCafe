package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.grammarcheck.SingleGrammarCheck;

public abstract class KeViewGrammarEditBottomAreaBinding extends W {
    public final TextView keGrammarBtnEdit;
    public final TextView keGrammarBtnPass;
    public final EditText keGrammarEditText;
    public final TextView keGrammarErrorMessage;
    public final LinearLayout keGrammarIterateButtons;
    protected SingleGrammarCheck mCurrentGrammarError;

    public KeViewGrammarEditBottomAreaBinding(Object object0, View view0, int v, TextView textView0, TextView textView1, EditText editText0, TextView textView2, LinearLayout linearLayout0) {
        super(object0, view0, v);
        this.keGrammarBtnEdit = textView0;
        this.keGrammarBtnPass = textView1;
        this.keGrammarEditText = editText0;
        this.keGrammarErrorMessage = textView2;
        this.keGrammarIterateButtons = linearLayout0;
    }

    public static KeViewGrammarEditBottomAreaBinding bind(View view0) {
        return KeViewGrammarEditBottomAreaBinding.bind(view0, null);
    }

    @Deprecated
    public static KeViewGrammarEditBottomAreaBinding bind(View view0, Object object0) {
        return (KeViewGrammarEditBottomAreaBinding)W.bind(object0, view0, layout.ke_view_grammar_edit_bottom_area);
    }

    public SingleGrammarCheck getCurrentGrammarError() {
        return this.mCurrentGrammarError;
    }

    public static KeViewGrammarEditBottomAreaBinding inflate(LayoutInflater layoutInflater0) {
        return KeViewGrammarEditBottomAreaBinding.inflate(layoutInflater0, null);
    }

    public static KeViewGrammarEditBottomAreaBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeViewGrammarEditBottomAreaBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeViewGrammarEditBottomAreaBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeViewGrammarEditBottomAreaBinding)W.inflateInternal(layoutInflater0, layout.ke_view_grammar_edit_bottom_area, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeViewGrammarEditBottomAreaBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeViewGrammarEditBottomAreaBinding)W.inflateInternal(layoutInflater0, layout.ke_view_grammar_edit_bottom_area, null, false, object0);
    }

    public abstract void setCurrentGrammarError(SingleGrammarCheck arg1);
}

