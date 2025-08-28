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
import com.kakao.keditor.plugin.itemspec.menulistener.CodeMenuClickListener;
import com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener;
import com.kakao.keditor.standard.BindingAdapters;

public class KeToolbarPollMenuBindingImpl extends KeToolbarPollMenuBinding implements Listener {
    private final View.OnClickListener mCallback46;
    private final View.OnClickListener mCallback47;
    private final View.OnClickListener mCallback48;
    private long mDirtyFlags;
    private final RelativeLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    public KeToolbarPollMenuBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 4, KeToolbarPollMenuBindingImpl.sIncludes, KeToolbarPollMenuBindingImpl.sViewsWithIds));
    }

    private KeToolbarPollMenuBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((ImageView)arr_object[2]), ((ImageView)arr_object[3]), ((ImageView)arr_object[1]));
        this.mDirtyFlags = -1L;
        this.keBtnAlign.setTag(null);
        this.keBtnDelete.setTag(null);
        this.keBtnEditPoll.setTag(null);
        this.mboundView0 = (RelativeLayout)arr_object[0];
        ((RelativeLayout)arr_object[0]).setTag(null);
        this.setRootTag(view0);
        this.mCallback47 = new OnClickListener(this, 2);
        this.mCallback48 = new OnClickListener(this, 3);
        this.mCallback46 = new OnClickListener(this, 1);
        this.invalidateAll();
    }

    @Override  // com.kakao.keditor.plugin.generated.callback.OnClickListener$Listener
    public final void _internalCallbackOnClick(int v, View view0) {
        switch(v) {
            case 1: {
                CodeMenuClickListener codeMenuClickListener0 = this.mCodeMenuListener;
                if(codeMenuClickListener0 != null) {
                    codeMenuClickListener0.onItemEditClicked();
                    return;
                }
                break;
            }
            case 2: {
                Alignment alignment0 = this.mAlignment;
                SimpleAlignMenuClickListener simpleAlignMenuClickListener0 = this.mAlignMenuClickListener;
                if(simpleAlignMenuClickListener0 != null) {
                    simpleAlignMenuClickListener0.onAlignmentClicked(alignment0);
                    return;
                }
                break;
            }
            case 3: {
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
        int v1 = Long.compare(20L & v, 0L);
        if(Long.compare(17L & v, 0L) != 0) {
            BindingAdapters.alignment(this.keBtnAlign, alignment0);
        }
        if((v & 16L) != 0L) {
            this.keBtnAlign.setOnClickListener(this.mCallback47);
            this.keBtnDelete.setOnClickListener(this.mCallback48);
            this.keBtnEditPoll.setOnClickListener(this.mCallback46);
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
        this.mDirtyFlags = 16L;
        __monitor_exit(this);
        this.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean onFieldChange(int v, Object object0, int v1) {
        return false;
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarPollMenuBinding
    public void setAlignMenuClickListener(SimpleAlignMenuClickListener simpleAlignMenuClickListener0) {
        this.mAlignMenuClickListener = simpleAlignMenuClickListener0;
        __monitor_enter(this);
        this.mDirtyFlags |= 8L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.alignMenuClickListener);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarPollMenuBinding
    public void setAlignment(Alignment alignment0) {
        this.mAlignment = alignment0;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.alignment);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarPollMenuBinding
    public void setCodeMenuListener(CodeMenuClickListener codeMenuClickListener0) {
        this.mCodeMenuListener = codeMenuClickListener0;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.codeMenuListener);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarPollMenuBinding
    public void setDisplayMenu(boolean z) {
        this.mDisplayMenu = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 4L;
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
        if(BR.codeMenuListener == v) {
            this.setCodeMenuListener(((CodeMenuClickListener)object0));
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

