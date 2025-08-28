package com.kakao.keditor.databinding;

import android.util.SparseIntArray;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.BR;
import com.kakao.keditor.generated.callback.OnClickListener.Listener;
import com.kakao.keditor.generated.callback.OnClickListener;
import com.kakao.keditor.plugin.itemspec.menulistener.SimpleDeleteMenuClickListener;
import com.kakao.keditor.standard.BindingAdapters;

public class KeToolbarSimpleDeletionMenuBindingImpl extends KeToolbarSimpleDeletionMenuBinding implements Listener {
    private final View.OnClickListener mCallback19;
    private long mDirtyFlags;
    private final RelativeLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    public KeToolbarSimpleDeletionMenuBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 2, KeToolbarSimpleDeletionMenuBindingImpl.sIncludes, KeToolbarSimpleDeletionMenuBindingImpl.sViewsWithIds));
    }

    private KeToolbarSimpleDeletionMenuBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((ImageView)arr_object[1]));
        this.mDirtyFlags = -1L;
        this.keBtnDelete.setTag(null);
        this.mboundView0 = (RelativeLayout)arr_object[0];
        ((RelativeLayout)arr_object[0]).setTag(null);
        this.setRootTag(view0);
        this.mCallback19 = new OnClickListener(this, 1);
        this.invalidateAll();
    }

    @Override  // com.kakao.keditor.generated.callback.OnClickListener$Listener
    public final void _internalCallbackOnClick(int v, View view0) {
        SimpleDeleteMenuClickListener simpleDeleteMenuClickListener0 = this.mDeleteListener;
        if(simpleDeleteMenuClickListener0 != null) {
            simpleDeleteMenuClickListener0.onRemoveMenuClicked();
        }
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        boolean z = this.mDisplayMenu;
        int v1 = Long.compare(5L & v, 0L);
        if((v & 4L) != 0L) {
            this.keBtnDelete.setOnClickListener(this.mCallback19);
        }
        if(v1 != 0) {
            BindingAdapters.goneUnless(this.mboundView0, Boolean.valueOf(z));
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

    @Override  // com.kakao.keditor.databinding.KeToolbarSimpleDeletionMenuBinding
    public void setDeleteListener(SimpleDeleteMenuClickListener simpleDeleteMenuClickListener0) {
        this.mDeleteListener = simpleDeleteMenuClickListener0;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.deleteListener);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.databinding.KeToolbarSimpleDeletionMenuBinding
    public void setDisplayMenu(boolean z) {
        this.mDisplayMenu = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.displayMenu);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.displayMenu == v) {
            this.setDisplayMenu(((Boolean)object0).booleanValue());
            return true;
        }
        if(BR.deleteListener == v) {
            this.setDeleteListener(((SimpleDeleteMenuClickListener)object0));
            return true;
        }
        return false;
    }
}

