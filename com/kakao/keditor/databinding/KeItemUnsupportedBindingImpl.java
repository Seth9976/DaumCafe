package com.kakao.keditor.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.BR;
import com.kakao.keditor.plugin.itemspec.unsupport.UnSupportedItem;
import com.kakao.keditor.plugin.itemspec.unsupport.UnSupportedType;
import com.kakao.keditor.standard.BindingAdapters;

public class KeItemUnsupportedBindingImpl extends KeItemUnsupportedBinding {
    private long mDirtyFlags;
    private final FrameLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    public KeItemUnsupportedBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 4, KeItemUnsupportedBindingImpl.sIncludes, KeItemUnsupportedBindingImpl.sViewsWithIds));
    }

    private KeItemUnsupportedBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((View)arr_object[3]), ((ImageView)arr_object[1]), ((TextView)arr_object[2]));
        this.mDirtyFlags = -1L;
        this.keItemHorizontalRuleBorderView.setTag(null);
        this.kePluginUnknownImage.setTag(null);
        this.kePluginUnknownText.setTag(null);
        this.mboundView0 = (FrameLayout)arr_object[0];
        ((FrameLayout)arr_object[0]).setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        int v3;
        int v2;
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        UnSupportedItem unSupportedItem0 = this.mUnSupportedItem;
        boolean z = this.mHasFocus;
        int v1 = Long.compare(5L & v, 0L);
        if(v1 == 0) {
            v2 = 0;
            v3 = 0;
        }
        else {
            UnSupportedType unSupportedType0 = unSupportedItem0 == null ? null : unSupportedItem0.getUnSupportedType();
            if(unSupportedType0 == null) {
                v2 = 0;
                v3 = 0;
            }
            else {
                v2 = unSupportedType0.getStrResId();
                v3 = unSupportedType0.getImgResId();
            }
        }
        if((v & 6L) != 0L) {
            BindingAdapters.goneUnless(this.keItemHorizontalRuleBorderView, Boolean.valueOf(z));
        }
        if(v1 != 0) {
            BindingAdapters.setSrc(this.kePluginUnknownImage, v3);
            this.kePluginUnknownText.setText(v2);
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

    @Override  // com.kakao.keditor.databinding.KeItemUnsupportedBinding
    public void setHasFocus(boolean z) {
        this.mHasFocus = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.hasFocus);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.databinding.KeItemUnsupportedBinding
    public void setUnSupportedItem(UnSupportedItem unSupportedItem0) {
        this.mUnSupportedItem = unSupportedItem0;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.unSupportedItem);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.unSupportedItem == v) {
            this.setUnSupportedItem(((UnSupportedItem)object0));
            return true;
        }
        if(BR.hasFocus == v) {
            this.setHasFocus(((Boolean)object0).booleanValue());
            return true;
        }
        return false;
    }
}

