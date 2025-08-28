package com.kakao.keditor.plugin.databinding;

import P0.g;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.R.string;
import com.kakao.keditor.plugin.itemspec.poll.PollItem;
import com.kakao.keditor.standard.BindingAdapters;

public class KeActivityPollCreatorBindingImpl extends KeActivityPollCreatorBinding {
    private long mDirtyFlags;
    private final LinearLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        KeActivityPollCreatorBindingImpl.sViewsWithIds = sparseIntArray0;
        sparseIntArray0.put(id.close, 3);
        sparseIntArray0.put(id.title_input, 4);
        sparseIntArray0.put(id.title_del_btn, 5);
        sparseIntArray0.put(id.scroll_view, 6);
        sparseIntArray0.put(id.poll_items, 7);
    }

    public KeActivityPollCreatorBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 8, KeActivityPollCreatorBindingImpl.sIncludes, KeActivityPollCreatorBindingImpl.sViewsWithIds));
    }

    private KeActivityPollCreatorBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((TextView)arr_object[2]), ((ImageView)arr_object[3]), ((TextView)arr_object[1]), ((RecyclerView)arr_object[7]), ((NestedScrollView)arr_object[6]), ((ImageView)arr_object[5]), ((EditText)arr_object[4]));
        this.mDirtyFlags = -1L;
        this.attachPoll.setTag(null);
        this.mboundView0 = (LinearLayout)arr_object[0];
        ((LinearLayout)arr_object[0]).setTag(null);
        this.navigationTitle.setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        if((v & 2L) != 0L) {
            BindingAdapters.applyAccessibilityInfo(this.attachPoll, true, null, null);
            String s = this.navigationTitle.getResources().getString(string.title_poll);
            g.setText(this.navigationTitle, s);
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

    @Override  // com.kakao.keditor.plugin.databinding.KeActivityPollCreatorBinding
    public void setPollItem(PollItem pollItem0) {
        this.mPollItem = pollItem0;
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.pollItem == v) {
            this.setPollItem(((PollItem)object0));
            return true;
        }
        return false;
    }
}

