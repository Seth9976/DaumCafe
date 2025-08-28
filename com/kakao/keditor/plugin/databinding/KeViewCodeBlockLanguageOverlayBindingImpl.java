package com.kakao.keditor.plugin.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import androidx.recyclerview.widget.RecyclerView;

public class KeViewCodeBlockLanguageOverlayBindingImpl extends KeViewCodeBlockLanguageOverlayBinding {
    private long mDirtyFlags;
    private final FrameLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        KeViewCodeBlockLanguageOverlayBindingImpl.sViewsWithIds = sparseIntArray0;
        sparseIntArray0.put(0x102000A, 1);
    }

    public KeViewCodeBlockLanguageOverlayBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 2, KeViewCodeBlockLanguageOverlayBindingImpl.sIncludes, KeViewCodeBlockLanguageOverlayBindingImpl.sViewsWithIds));
    }

    private KeViewCodeBlockLanguageOverlayBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((RecyclerView)arr_object[1]));
        this.mDirtyFlags = -1L;
        this.mboundView0 = (FrameLayout)arr_object[0];
        ((FrameLayout)arr_object[0]).setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        __monitor_enter(this);
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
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
        this.mDirtyFlags = 1L;
        __monitor_exit(this);
        this.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean onFieldChange(int v, Object object0, int v1) {
        return false;
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        return true;
    }
}

