package com.kakao.keditor.plugin.databinding;

import P0.g;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.standard.BindingAdapters;

public class KeItemCodeBlockEditorLanguageBindingImpl extends KeItemCodeBlockEditorLanguageBinding {
    private long mDirtyFlags;
    private final FrameLayout mboundView0;
    private final ImageView mboundView1;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    public KeItemCodeBlockEditorLanguageBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 3, KeItemCodeBlockEditorLanguageBindingImpl.sIncludes, KeItemCodeBlockEditorLanguageBindingImpl.sViewsWithIds));
    }

    private KeItemCodeBlockEditorLanguageBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((TextView)arr_object[2]));
        this.mDirtyFlags = -1L;
        this.languageName.setTag(null);
        this.mboundView0 = (FrameLayout)arr_object[0];
        ((FrameLayout)arr_object[0]).setTag(null);
        this.mboundView1 = (ImageView)arr_object[1];
        ((ImageView)arr_object[1]).setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        float f;
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        boolean z = this.mIsSelected;
        String s = this.mLanguage;
        if(Long.compare(v & 5L, 0L) == 0) {
            f = 0.0f;
        }
        else {
            v |= (z ? 16L : 8L);
            f = z ? 1.0f : 0.5f;
        }
        int v1 = Long.compare(6L & v, 0L);
        if((v & 5L) != 0L) {
            if(W.getBuildSdkInt() >= 11) {
                this.languageName.setAlpha(f);
            }
            BindingAdapters.goneUnless(this.mboundView1, Boolean.valueOf(z));
        }
        if(v1 != 0) {
            g.setText(this.languageName, s);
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
        this.mDirtyFlags = 4L;
        __monitor_exit(this);
        this.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean onFieldChange(int v, Object object0, int v1) {
        return false;
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeItemCodeBlockEditorLanguageBinding
    public void setIsSelected(boolean z) {
        this.mIsSelected = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.isSelected);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeItemCodeBlockEditorLanguageBinding
    public void setLanguage(String s) {
        this.mLanguage = s;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.language);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.isSelected == v) {
            this.setIsSelected(((Boolean)object0).booleanValue());
            return true;
        }
        if(BR.language == v) {
            this.setLanguage(((String)object0));
            return true;
        }
        return false;
    }
}

