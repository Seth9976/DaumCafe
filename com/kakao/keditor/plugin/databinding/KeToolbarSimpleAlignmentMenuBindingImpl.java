package com.kakao.keditor.plugin.databinding;

import android.util.SparseIntArray;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.generated.callback.OnClickListener.Listener;
import com.kakao.keditor.plugin.generated.callback.OnClickListener;
import com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener;
import com.kakao.keditor.standard.BindingAdapters;

public class KeToolbarSimpleAlignmentMenuBindingImpl extends KeToolbarSimpleAlignmentMenuBinding implements Listener {
    private final View.OnClickListener mCallback26;
    private final View.OnClickListener mCallback27;
    private long mDirtyFlags;
    private final RelativeLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    public KeToolbarSimpleAlignmentMenuBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 3, KeToolbarSimpleAlignmentMenuBindingImpl.sIncludes, KeToolbarSimpleAlignmentMenuBindingImpl.sViewsWithIds));
    }

    private KeToolbarSimpleAlignmentMenuBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((ImageView)arr_object[1]), ((ImageView)arr_object[2]));
        this.mDirtyFlags = -1L;
        this.keBtnAlign.setTag(null);
        this.keBtnDelete.setTag(null);
        this.mboundView0 = (RelativeLayout)arr_object[0];
        ((RelativeLayout)arr_object[0]).setTag(null);
        this.setRootTag(view0);
        this.mCallback27 = new OnClickListener(this, 2);
        this.mCallback26 = new OnClickListener(this, 1);
        this.invalidateAll();
    }

    @Override  // com.kakao.keditor.plugin.generated.callback.OnClickListener$Listener
    public final void _internalCallbackOnClick(int v, View view0) {
        switch(v) {
            case 1: {
                Alignment alignment0 = this.mAlignment;
                SimpleAlignMenuClickListener simpleAlignMenuClickListener0 = this.mAlignMenuClickListener;
                if(simpleAlignMenuClickListener0 != null) {
                    simpleAlignMenuClickListener0.onAlignmentClicked(alignment0);
                    return;
                }
                break;
            }
            case 2: {
                SimpleAlignMenuClickListener simpleAlignMenuClickListener1 = this.mAlignMenuClickListener;
                if(simpleAlignMenuClickListener1 != null) {
                    simpleAlignMenuClickListener1.onRemoveMenuClicked();
                    return;
                }
                break;
            }
        }
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        Alignment alignment0 = this.mAlignment;
        boolean z = this.mDisplayMenu;
        int v1 = Long.compare(10L & v, 0L);
        if(Long.compare(9L & v, 0L) != 0) {
            BindingAdapters.alignment(this.keBtnAlign, alignment0);
        }
        if((v & 8L) != 0L) {
            this.keBtnAlign.setOnClickListener(this.mCallback26);
            this.keBtnDelete.setOnClickListener(this.mCallback27);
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
        this.mDirtyFlags = 8L;
        __monitor_exit(this);
        this.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean onFieldChange(int v, Object object0, int v1) {
        return false;
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarSimpleAlignmentMenuBinding
    public void setAlignMenuClickListener(SimpleAlignMenuClickListener simpleAlignMenuClickListener0) {
        this.mAlignMenuClickListener = simpleAlignMenuClickListener0;
        __monitor_enter(this);
        this.mDirtyFlags |= 4L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.alignMenuClickListener);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarSimpleAlignmentMenuBinding
    public void setAlignment(Alignment alignment0) {
        this.mAlignment = alignment0;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.alignment);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarSimpleAlignmentMenuBinding
    public void setDisplayMenu(boolean z) {
        this.mDisplayMenu = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.displayMenu);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.alignment == v) {
            this.setAlignment(((Alignment)object0));
            return true;
        }
        if(BR.displayMenu == v) {
            this.setDisplayMenu(((Boolean)object0).booleanValue());
            return true;
        }
        if(BR.alignMenuClickListener == v) {
            this.setAlignMenuClickListener(((SimpleAlignMenuClickListener)object0));
            return true;
        }
        return false;
    }
}

