package com.kakao.keditor.plugin.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.itemspec.horizontalrule.HorizontalRuleItem;
import com.kakao.keditor.standard.BindingAdapters;

public class KeItemHorizontalRuleBindingImpl extends KeItemHorizontalRuleBinding {
    private long mDirtyFlags;
    private final FrameLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    public KeItemHorizontalRuleBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 3, KeItemHorizontalRuleBindingImpl.sIncludes, KeItemHorizontalRuleBindingImpl.sViewsWithIds));
    }

    private KeItemHorizontalRuleBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((ImageView)arr_object[1]), ((View)arr_object[2]));
        this.mDirtyFlags = -1L;
        this.keItemHorizontalRule.setTag(null);
        this.keItemHorizontalRuleBorderView.setTag(null);
        this.mboundView0 = (FrameLayout)arr_object[0];
        ((FrameLayout)arr_object[0]).setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        boolean z = this.mHasFocus;
        int v1 = Long.compare(5L & v, 0L);
        int v2 = v1 == 0 || this.mHorizontalRule == null ? 0 : this.mHorizontalRule.imageSrc();
        int v3 = Long.compare(v & 6L, 0L);
        if(v1 != 0) {
            BindingAdapters.setSrc(this.keItemHorizontalRule, v2);
        }
        if(v3 != 0) {
            BindingAdapters.goneUnless(this.keItemHorizontalRuleBorderView, Boolean.valueOf(z));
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

    @Override  // com.kakao.keditor.plugin.databinding.KeItemHorizontalRuleBinding
    public void setHasFocus(boolean z) {
        this.mHasFocus = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.hasFocus);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeItemHorizontalRuleBinding
    public void setHorizontalRule(HorizontalRuleItem horizontalRuleItem0) {
        this.mHorizontalRule = horizontalRuleItem0;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.horizontalRule);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.horizontalRule == v) {
            this.setHorizontalRule(((HorizontalRuleItem)object0));
            return true;
        }
        if(BR.hasFocus == v) {
            this.setHasFocus(((Boolean)object0).booleanValue());
            return true;
        }
        return false;
    }
}

