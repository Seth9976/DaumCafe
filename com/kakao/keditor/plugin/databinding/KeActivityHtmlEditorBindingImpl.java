package com.kakao.keditor.plugin.databinding;

import android.util.SparseIntArray;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.pluginspec.html.editor.HtmlViewModel;
import com.kakao.keditor.plugin.pluginspec.html.editor.view.HtmlEditScrollView;

public class KeActivityHtmlEditorBindingImpl extends KeActivityHtmlEditorBinding {
    public static class OnClickListenerImpl1 implements View.OnClickListener {
        private HtmlViewModel value;

        public OnClickListenerImpl1() {
            super();
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
            this.value.onConfirmClicked(view0);
        }

        public OnClickListenerImpl1 setValue(HtmlViewModel htmlViewModel0) {
            this.value = htmlViewModel0;
            return htmlViewModel0 == null ? null : this;
        }
    }

    public static class OnClickListenerImpl implements View.OnClickListener {
        private HtmlViewModel value;

        public OnClickListenerImpl() {
            super();
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
            this.value.onCloseClicked(view0);
        }

        public OnClickListenerImpl setValue(HtmlViewModel htmlViewModel0) {
            this.value = htmlViewModel0;
            return htmlViewModel0 == null ? null : this;
        }
    }

    private long mDirtyFlags;
    private OnClickListenerImpl mVmOnCloseClickedAndroidViewViewOnClickListener;
    private OnClickListenerImpl1 mVmOnConfirmClickedAndroidViewViewOnClickListener;
    private final ConstraintLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        KeActivityHtmlEditorBindingImpl.sViewsWithIds = sparseIntArray0;
        sparseIntArray0.put(id.ke_code_block_editor_top, 3);
        sparseIntArray0.put(id.ke_html_code, 4);
    }

    public KeActivityHtmlEditorBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 5, KeActivityHtmlEditorBindingImpl.sIncludes, KeActivityHtmlEditorBindingImpl.sViewsWithIds));
    }

    private KeActivityHtmlEditorBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((ImageView)arr_object[1]), ((LinearLayout)arr_object[3]), ((HtmlEditScrollView)arr_object[4]), ((TextView)arr_object[2]));
        this.mDirtyFlags = -1L;
        this.keClose.setTag(null);
        this.keOkButton.setTag(null);
        this.mboundView0 = (ConstraintLayout)arr_object[0];
        ((ConstraintLayout)arr_object[0]).setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        View.OnClickListener view$OnClickListener0;
        OnClickListenerImpl keActivityHtmlEditorBindingImpl$OnClickListenerImpl1;
        float f;
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        boolean z = this.mIsAttachable;
        HtmlViewModel htmlViewModel0 = this.mVm;
        if(Long.compare(v & 17L, 0L) == 0) {
            f = 0.0f;
        }
        else {
            v |= (z ? 0x40L : 0x20L);
            f = z ? 1.0f : 0.3f;
        }
        int v1 = Long.compare(18L & v, 0L);
        if(v1 == 0 || htmlViewModel0 == null) {
            keActivityHtmlEditorBindingImpl$OnClickListenerImpl1 = null;
            view$OnClickListener0 = null;
        }
        else {
            OnClickListenerImpl keActivityHtmlEditorBindingImpl$OnClickListenerImpl0 = this.mVmOnCloseClickedAndroidViewViewOnClickListener;
            if(keActivityHtmlEditorBindingImpl$OnClickListenerImpl0 == null) {
                keActivityHtmlEditorBindingImpl$OnClickListenerImpl0 = new OnClickListenerImpl();
                this.mVmOnCloseClickedAndroidViewViewOnClickListener = keActivityHtmlEditorBindingImpl$OnClickListenerImpl0;
            }
            keActivityHtmlEditorBindingImpl$OnClickListenerImpl1 = keActivityHtmlEditorBindingImpl$OnClickListenerImpl0.setValue(htmlViewModel0);
            OnClickListenerImpl1 keActivityHtmlEditorBindingImpl$OnClickListenerImpl10 = this.mVmOnConfirmClickedAndroidViewViewOnClickListener;
            if(keActivityHtmlEditorBindingImpl$OnClickListenerImpl10 == null) {
                keActivityHtmlEditorBindingImpl$OnClickListenerImpl10 = new OnClickListenerImpl1();
                this.mVmOnConfirmClickedAndroidViewViewOnClickListener = keActivityHtmlEditorBindingImpl$OnClickListenerImpl10;
            }
            view$OnClickListener0 = keActivityHtmlEditorBindingImpl$OnClickListenerImpl10.setValue(htmlViewModel0);
        }
        if(v1 != 0) {
            this.keClose.setOnClickListener(keActivityHtmlEditorBindingImpl$OnClickListenerImpl1);
            this.keOkButton.setOnClickListener(view$OnClickListener0);
        }
        if((v & 17L) != 0L) {
            if(W.getBuildSdkInt() >= 11) {
                this.keOkButton.setAlpha(f);
            }
            this.keOkButton.setEnabled(z);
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

    @Override  // com.kakao.keditor.plugin.databinding.KeActivityHtmlEditorBinding
    public void setFlow(EventFlow eventFlow0) {
        this.mFlow = eventFlow0;
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeActivityHtmlEditorBinding
    public void setIsAttachable(boolean z) {
        this.mIsAttachable = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.isAttachable);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeActivityHtmlEditorBinding
    public void setIsOverlayOpen(boolean z) {
        this.mIsOverlayOpen = z;
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.isAttachable == v) {
            this.setIsAttachable(((Boolean)object0).booleanValue());
            return true;
        }
        if(BR.vm == v) {
            this.setVm(((HtmlViewModel)object0));
            return true;
        }
        if(BR.isOverlayOpen == v) {
            this.setIsOverlayOpen(((Boolean)object0).booleanValue());
            return true;
        }
        if(BR.flow == v) {
            this.setFlow(((EventFlow)object0));
            return true;
        }
        return false;
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeActivityHtmlEditorBinding
    public void setVm(HtmlViewModel htmlViewModel0) {
        this.mVm = htmlViewModel0;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.vm);
        super.requestRebind();
    }
}

