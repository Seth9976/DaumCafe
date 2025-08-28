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
import com.kakao.keditor.plugin.generated.callback.OnClickListener.Listener;
import com.kakao.keditor.plugin.generated.callback.OnClickListener;
import com.kakao.keditor.plugin.itemspec.html.HtmlItem;
import com.kakao.keditor.plugin.itemspec.menulistener.CodeMenuClickListener;
import com.kakao.keditor.standard.BindingAdapters;

public class KeToolbarHtmlMenuBindingImpl extends KeToolbarHtmlMenuBinding implements Listener {
    private final View.OnClickListener mCallback61;
    private final View.OnClickListener mCallback62;
    private long mDirtyFlags;
    private final RelativeLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    public KeToolbarHtmlMenuBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 3, KeToolbarHtmlMenuBindingImpl.sIncludes, KeToolbarHtmlMenuBindingImpl.sViewsWithIds));
    }

    private KeToolbarHtmlMenuBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((ImageView)arr_object[2]), ((ImageView)arr_object[1]));
        this.mDirtyFlags = -1L;
        this.keBtnDelete.setTag(null);
        this.keBtnEditCodeBlock.setTag(null);
        this.mboundView0 = (RelativeLayout)arr_object[0];
        ((RelativeLayout)arr_object[0]).setTag(null);
        this.setRootTag(view0);
        this.mCallback61 = new OnClickListener(this, 1);
        this.mCallback62 = new OnClickListener(this, 2);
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
                CodeMenuClickListener codeMenuClickListener1 = this.mCodeMenuListener;
                if(codeMenuClickListener1 != null) {
                    codeMenuClickListener1.onRemoveMenuClicked();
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
        boolean z = this.mDisplayMenu;
        int v1 = Long.compare(10L & v, 0L);
        if((v & 8L) != 0L) {
            this.keBtnDelete.setOnClickListener(this.mCallback62);
            this.keBtnEditCodeBlock.setOnClickListener(this.mCallback61);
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

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarHtmlMenuBinding
    public void setCodeMenuListener(CodeMenuClickListener codeMenuClickListener0) {
        this.mCodeMenuListener = codeMenuClickListener0;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.codeMenuListener);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarHtmlMenuBinding
    public void setDisplayMenu(boolean z) {
        this.mDisplayMenu = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.displayMenu);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeToolbarHtmlMenuBinding
    public void setHtml(HtmlItem htmlItem0) {
        this.mHtml = htmlItem0;
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.codeMenuListener == v) {
            this.setCodeMenuListener(((CodeMenuClickListener)object0));
            return true;
        }
        if(BR.displayMenu == v) {
            this.setDisplayMenu(((Boolean)object0).booleanValue());
            return true;
        }
        if(BR.html == v) {
            this.setHtml(((HtmlItem)object0));
            return true;
        }
        return false;
    }
}

