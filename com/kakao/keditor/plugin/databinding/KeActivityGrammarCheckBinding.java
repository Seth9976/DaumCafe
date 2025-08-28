package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.W;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarEditBottomView;

public abstract class KeActivityGrammarCheckBinding extends W {
    public final ImageView keClose;
    public final FrameLayout keGrammarCheckerTop;
    public final GrammarEditBottomView keGrammarEditWindow;
    public final KeditorView keGrammarEditorView;
    public final LinearLayout keGrammarIndex;
    protected int mCurrentIndex;
    protected int mTotalCount;

    public KeActivityGrammarCheckBinding(Object object0, View view0, int v, ImageView imageView0, FrameLayout frameLayout0, GrammarEditBottomView grammarEditBottomView0, KeditorView keditorView0, LinearLayout linearLayout0) {
        super(object0, view0, v);
        this.keClose = imageView0;
        this.keGrammarCheckerTop = frameLayout0;
        this.keGrammarEditWindow = grammarEditBottomView0;
        this.keGrammarEditorView = keditorView0;
        this.keGrammarIndex = linearLayout0;
    }

    public static KeActivityGrammarCheckBinding bind(View view0) {
        return KeActivityGrammarCheckBinding.bind(view0, null);
    }

    @Deprecated
    public static KeActivityGrammarCheckBinding bind(View view0, Object object0) {
        return (KeActivityGrammarCheckBinding)W.bind(object0, view0, layout.ke_activity_grammar_check);
    }

    public int getCurrentIndex() {
        return this.mCurrentIndex;
    }

    public int getTotalCount() {
        return this.mTotalCount;
    }

    public static KeActivityGrammarCheckBinding inflate(LayoutInflater layoutInflater0) {
        return KeActivityGrammarCheckBinding.inflate(layoutInflater0, null);
    }

    public static KeActivityGrammarCheckBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeActivityGrammarCheckBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeActivityGrammarCheckBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeActivityGrammarCheckBinding)W.inflateInternal(layoutInflater0, layout.ke_activity_grammar_check, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeActivityGrammarCheckBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeActivityGrammarCheckBinding)W.inflateInternal(layoutInflater0, layout.ke_activity_grammar_check, null, false, object0);
    }

    public abstract void setCurrentIndex(int arg1);

    public abstract void setTotalCount(int arg1);
}

