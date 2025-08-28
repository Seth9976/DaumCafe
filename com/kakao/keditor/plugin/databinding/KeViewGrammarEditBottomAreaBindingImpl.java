package com.kakao.keditor.plugin.databinding;

import P0.g;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.itemspec.grammarcheck.SingleGrammarCheck;
import com.kakao.keditor.standard.BindingAdapters;

public class KeViewGrammarEditBottomAreaBindingImpl extends KeViewGrammarEditBottomAreaBinding {
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        KeViewGrammarEditBottomAreaBindingImpl.sViewsWithIds = sparseIntArray0;
        sparseIntArray0.put(id.ke_grammar_iterate_buttons, 5);
    }

    public KeViewGrammarEditBottomAreaBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 6, KeViewGrammarEditBottomAreaBindingImpl.sIncludes, KeViewGrammarEditBottomAreaBindingImpl.sViewsWithIds));
    }

    private KeViewGrammarEditBottomAreaBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((TextView)arr_object[4]), ((TextView)arr_object[3]), ((EditText)arr_object[1]), ((TextView)arr_object[2]), ((LinearLayout)arr_object[5]));
        this.mDirtyFlags = -1L;
        this.keGrammarBtnEdit.setTag(null);
        this.keGrammarBtnPass.setTag(null);
        this.keGrammarEditText.setTag(null);
        this.keGrammarErrorMessage.setTag(null);
        this.mboundView0 = (ConstraintLayout)arr_object[0];
        ((ConstraintLayout)arr_object[0]).setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        String s1;
        String s;
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        SingleGrammarCheck singleGrammarCheck0 = this.mCurrentGrammarError;
        int v1 = Long.compare(3L & v, 0L);
        if(v1 == 0 || singleGrammarCheck0 == null) {
            s1 = null;
            s = null;
        }
        else {
            s = singleGrammarCheck0.getOutput();
            s1 = singleGrammarCheck0.getErrorMessage(this.getRoot().getContext());
        }
        if((v & 2L) != 0L) {
            BindingAdapters.applyAccessibilityInfo(this.keGrammarBtnEdit, true, null, null);
            BindingAdapters.applyAccessibilityInfo(this.keGrammarBtnPass, true, null, null);
        }
        if(v1 != 0) {
            g.setText(this.keGrammarEditText, s);
            g.setText(this.keGrammarErrorMessage, s1);
        }
    }

    @Override  // androidx.databinding.W
    public boolean hasPendingBindings() {
        __monitor_enter(this);
        if(this.mDirtyFlags != 0L) {
            __monitor_exit(this);
            return true;
        }
        __monitor_exit(this);
        return false;
    }

    @Override  // androidx.databinding.W
    public void invalidateAll() {
        __monitor_enter(this);
        this.mDirtyFlags = 2L;
        __monitor_exit(this);
        this.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean onFieldChange(int v, Object object0, int v1) {
        return false;
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeViewGrammarEditBottomAreaBinding
    public void setCurrentGrammarError(SingleGrammarCheck singleGrammarCheck0) {
        this.mCurrentGrammarError = singleGrammarCheck0;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.currentGrammarError);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.currentGrammarError == v) {
            this.setCurrentGrammarError(((SingleGrammarCheck)object0));
            return true;
        }
        return false;
    }
}

