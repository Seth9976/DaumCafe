package com.kakao.keditor.plugin.databinding;

import android.util.SparseIntArray;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.attrs.text.SelectableItem;
import com.kakao.keditor.plugin.generated.callback.OnClickListener.Listener;
import com.kakao.keditor.plugin.generated.callback.OnClickListener;
import com.kakao.keditor.standard.BindingAdapters;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuClickedListener;

public class KeToolbarTableStyleItemBindingImpl extends KeToolbarTableStyleItemBinding implements Listener {
    private final View.OnClickListener mCallback14;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;
    private final ImageView mboundView2;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    public KeToolbarTableStyleItemBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 3, KeToolbarTableStyleItemBindingImpl.sIncludes, KeToolbarTableStyleItemBindingImpl.sViewsWithIds));
    }

    private KeToolbarTableStyleItemBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((ImageView)arr_object[1]));
        this.mDirtyFlags = -1L;
        this.mboundView0 = (FrameLayout)arr_object[0];
        ((FrameLayout)arr_object[0]).setTag(null);
        this.mboundView2 = (ImageView)arr_object[2];
        ((ImageView)arr_object[2]).setTag(null);
        this.selectorImage.setTag(null);
        this.setRootTag(view0);
        this.mCallback14 = new OnClickListener(this, 1);
        this.invalidateAll();
    }

    @Override  // com.kakao.keditor.plugin.generated.callback.OnClickListener$Listener
    public final void _internalCallbackOnClick(int v, View view0) {
        SelectableItem selectableItem0 = this.mItem;
        ToolbarOverlayMenuClickedListener toolbarOverlayMenuClickedListener0 = this.mListener;
        if(toolbarOverlayMenuClickedListener0 != null) {
            toolbarOverlayMenuClickedListener0.onOverlayMenuClicked(selectableItem0);
        }
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        String s1;
        String s;
        int v3;
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        boolean z = this.mIsSelected;
        SelectableItem selectableItem0 = this.mItem;
        int v1 = Long.compare(9L & v, 0L);
        int v2 = Long.compare(10L & v, 0L);
        if(v2 == 0 || selectableItem0 == null) {
            v3 = 0;
            s1 = null;
            s = null;
        }
        else {
            v3 = selectableItem0.getImage();
            s = selectableItem0.getDescription(this.getRoot().getContext());
            s1 = selectableItem0.getHintText(this.getRoot().getContext());
        }
        if(v1 != 0) {
            BindingAdapters.setSelected(this.mboundView0, z);
            BindingAdapters.goneUnless(this.mboundView2, Boolean.valueOf(z));
        }
        if(v2 != 0) {
            if(W.getBuildSdkInt() >= 4) {
                this.mboundView0.setContentDescription(s);
            }
            BindingAdapters.applyAccessibilityInfo(this.mboundView0, true, s1, null);
            BindingAdapters.setSrc(this.selectorImage, v3);
        }
        if((v & 8L) != 0L) {
            this.mboundView0.setOnClickListener(this.mCallback14);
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
        this.mDirtyFlags = 8L;
        __monitor_exit(this);
        this.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean onFieldChange(int v, Object object0, int v1) {
        return false;
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarTableStyleItemBinding
    public void setIsSelected(boolean z) {
        this.mIsSelected = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.isSelected);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarTableStyleItemBinding
    public void setItem(SelectableItem selectableItem0) {
        this.mItem = selectableItem0;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarTableStyleItemBinding
    public void setListener(ToolbarOverlayMenuClickedListener toolbarOverlayMenuClickedListener0) {
        this.mListener = toolbarOverlayMenuClickedListener0;
        __monitor_enter(this);
        this.mDirtyFlags |= 4L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.isSelected == v) {
            this.setIsSelected(((Boolean)object0).booleanValue());
            return true;
        }
        if(BR.item == v) {
            this.setItem(((SelectableItem)object0));
            return true;
        }
        if(BR.listener == v) {
            this.setListener(((ToolbarOverlayMenuClickedListener)object0));
            return true;
        }
        return false;
    }
}

