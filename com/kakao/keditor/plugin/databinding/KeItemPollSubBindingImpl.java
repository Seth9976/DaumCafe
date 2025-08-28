package com.kakao.keditor.plugin.databinding;

import P0.g;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.itemspec.poll.PollSubItem;

public class KeItemPollSubBindingImpl extends KeItemPollSubBinding {
    private long mDirtyFlags;
    private final LinearLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        KeItemPollSubBindingImpl.sViewsWithIds = sparseIntArray0;
        sparseIntArray0.put(id.ke_plugin_poll_item_image, 2);
    }

    public KeItemPollSubBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 3, KeItemPollSubBindingImpl.sIncludes, KeItemPollSubBindingImpl.sViewsWithIds));
    }

    private KeItemPollSubBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((ImageView)arr_object[2]), ((TextView)arr_object[1]));
        this.mDirtyFlags = -1L;
        this.kePluginPollItemText.setTag(null);
        this.mboundView0 = (LinearLayout)arr_object[0];
        ((LinearLayout)arr_object[0]).setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        int v1 = Long.compare(v & 3L, 0L);
        String s = v1 == 0 || this.mPollSubItem == null ? null : this.mPollSubItem.getTitle();
        if(v1 != 0) {
            g.setText(this.kePluginPollItemText, s);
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

    @Override  // com.kakao.keditor.plugin.databinding.KeItemPollSubBinding
    public void setPollSubItem(PollSubItem pollSubItem0) {
        this.mPollSubItem = pollSubItem0;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.pollSubItem);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.pollSubItem == v) {
            this.setPollSubItem(((PollSubItem)object0));
            return true;
        }
        return false;
    }
}

