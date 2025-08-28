package com.kakao.keditor.plugin.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.GridLayout;
import android.widget.HorizontalScrollView;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.itemspec.table.TableStyle;

public class KeItemTableBindingImpl extends KeItemTableBinding {
    private long mDirtyFlags;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        KeItemTableBindingImpl.sViewsWithIds = sparseIntArray0;
        sparseIntArray0.put(id.ke_table_items, 1);
    }

    public KeItemTableBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 2, KeItemTableBindingImpl.sIncludes, KeItemTableBindingImpl.sViewsWithIds));
    }

    private KeItemTableBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((GridLayout)arr_object[1]), ((HorizontalScrollView)arr_object[0]));
        this.mDirtyFlags = -1L;
        this.keTableScrollview.setTag(null);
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
        this.mDirtyFlags = 2L;
        __monitor_exit(this);
        this.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean onFieldChange(int v, Object object0, int v1) {
        return false;
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeItemTableBinding
    public void setStyle(TableStyle tableStyle0) {
        this.mStyle = tableStyle0;
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.style == v) {
            this.setStyle(((TableStyle)object0));
            return true;
        }
        return false;
    }
}

