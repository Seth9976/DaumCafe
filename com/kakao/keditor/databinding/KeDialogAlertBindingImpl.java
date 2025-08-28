package com.kakao.keditor.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.BR;
import com.kakao.keditor.R.id;
import com.kakao.keditor.standard.BindingAdapters;

public class KeDialogAlertBindingImpl extends KeDialogAlertBinding {
    private long mDirtyFlags;
    private final View mboundView3;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        KeDialogAlertBindingImpl.sViewsWithIds = sparseIntArray0;
        sparseIntArray0.put(id.ke_edit_link_title_layout, 4);
        sparseIntArray0.put(id.ke_dialog_title_text_view, 5);
        sparseIntArray0.put(id.ke_dialog_confirm, 6);
    }

    public KeDialogAlertBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 7, KeDialogAlertBindingImpl.sIncludes, KeDialogAlertBindingImpl.sViewsWithIds));
    }

    private KeDialogAlertBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((TextView)arr_object[2]), ((TextView)arr_object[6]), ((TextView)arr_object[1]), ((FrameLayout)arr_object[0]), ((TextView)arr_object[5]), ((LinearLayout)arr_object[4]));
        this.mDirtyFlags = -1L;
        this.keDialogCancel.setTag(null);
        this.keDialogContentTextView.setTag(null);
        this.keDialogOutsideClickArea.setTag(null);
        this.mboundView3 = (View)arr_object[3];
        ((View)arr_object[3]).setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        boolean z = this.mIsCancelable;
        int v1 = Long.compare(v & 6L, 0L);
        boolean z1 = v1 != 0 && !this.mIsTitleOnly;
        if(Long.compare(5L & v, 0L) != 0) {
            BindingAdapters.goneUnless(this.keDialogCancel, Boolean.valueOf(z));
            BindingAdapters.goneUnless(this.mboundView3, Boolean.valueOf(z));
        }
        if(v1 != 0) {
            BindingAdapters.goneUnless(this.keDialogContentTextView, Boolean.valueOf(z1));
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

    @Override  // com.kakao.keditor.databinding.KeDialogAlertBinding
    public void setIsCancelable(boolean z) {
        this.mIsCancelable = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.isCancelable);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.databinding.KeDialogAlertBinding
    public void setIsTitleOnly(boolean z) {
        this.mIsTitleOnly = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.isTitleOnly);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.isCancelable == v) {
            this.setIsCancelable(((Boolean)object0).booleanValue());
            return true;
        }
        if(BR.isTitleOnly == v) {
            this.setIsTitleOnly(((Boolean)object0).booleanValue());
            return true;
        }
        return false;
    }
}

