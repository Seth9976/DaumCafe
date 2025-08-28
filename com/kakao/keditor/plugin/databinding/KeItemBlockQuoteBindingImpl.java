package com.kakao.keditor.plugin.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.itemspec.blockquote.BlockQuoteItem;
import com.kakao.keditor.widget.KeditorEditText;

public class KeItemBlockQuoteBindingImpl extends KeItemBlockQuoteBinding {
    private long mDirtyFlags;
    private final LinearLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        KeItemBlockQuoteBindingImpl.sViewsWithIds = sparseIntArray0;
        sparseIntArray0.put(id.quote_image, 1);
        sparseIntArray0.put(id.ke_item_edit, 2);
    }

    public KeItemBlockQuoteBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 3, KeItemBlockQuoteBindingImpl.sIncludes, KeItemBlockQuoteBindingImpl.sViewsWithIds));
    }

    private KeItemBlockQuoteBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((KeditorEditText)arr_object[2]), ((ImageView)arr_object[1]));
        this.mDirtyFlags = -1L;
        this.mboundView0 = (LinearLayout)arr_object[0];
        ((LinearLayout)arr_object[0]).setTag(null);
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

    @Override  // com.kakao.keditor.plugin.databinding.KeItemBlockQuoteBinding
    public void setItem(BlockQuoteItem blockQuoteItem0) {
        this.mItem = blockQuoteItem0;
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.item == v) {
            this.setItem(((BlockQuoteItem)object0));
            return true;
        }
        return false;
    }
}

