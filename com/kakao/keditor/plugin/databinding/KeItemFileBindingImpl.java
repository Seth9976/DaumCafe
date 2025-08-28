package com.kakao.keditor.plugin.databinding;

import P0.g;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.common.util.StringUtil;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.R.drawable;
import com.kakao.keditor.plugin.itemspec.file.FileItem;
import com.kakao.keditor.standard.BindingAdapters;
import m.a;

public class KeItemFileBindingImpl extends KeItemFileBinding {
    private long mDirtyFlags;
    private final RelativeLayout mboundView0;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    public KeItemFileBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 4, KeItemFileBindingImpl.sIncludes, KeItemFileBindingImpl.sViewsWithIds));
    }

    private KeItemFileBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((TextView)arr_object[2]), ((TextView)arr_object[3]), ((View)arr_object[1]));
        this.mDirtyFlags = -1L;
        this.keItemFileName.setTag(null);
        this.keItemFileSize.setTag(null);
        this.keItemItemBorder.setTag(null);
        this.mboundView0 = (RelativeLayout)arr_object[0];
        ((RelativeLayout)arr_object[0]).setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        String s1;
        long v3;
        Drawable drawable0;
        int v1;
        Context context0;
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        boolean z = this.mHasFocus;
        FileItem fileItem0 = this.mFileItem;
        String s = null;
        if(Long.compare(v & 5L, 0L) == 0) {
            drawable0 = null;
        }
        else {
            v |= (z ? 16L : 8L);
            if(z) {
                context0 = this.keItemItemBorder.getContext();
                v1 = drawable.ke_border_ke_item_focused;
            }
            else {
                context0 = this.keItemItemBorder.getContext();
                v1 = drawable.ke_border_ke_item;
            }
            drawable0 = a.getDrawable(context0, v1);
        }
        int v2 = Long.compare(6L & v, 0L);
        if(v2 == 0) {
            s1 = null;
        }
        else {
            if(fileItem0 == null) {
                v3 = 0L;
            }
            else {
                s = fileItem0.getName();
                v3 = fileItem0.getSize();
            }
            s1 = StringUtil.INSTANCE.getFormattedSize(v3);
        }
        if(v2 != 0) {
            g.setText(this.keItemFileName, s);
            g.setText(this.keItemFileSize, s1);
        }
        if((v & 5L) != 0L) {
            BindingAdapters.setBackgroundSrcDrawable(this.keItemItemBorder, drawable0);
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

    @Override  // com.kakao.keditor.plugin.databinding.KeItemFileBinding
    public void setFileItem(FileItem fileItem0) {
        this.mFileItem = fileItem0;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.fileItem);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeItemFileBinding
    public void setHasFocus(boolean z) {
        this.mHasFocus = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.hasFocus);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.hasFocus == v) {
            this.setHasFocus(((Boolean)object0).booleanValue());
            return true;
        }
        if(BR.fileItem == v) {
            this.setFileItem(((FileItem)object0));
            return true;
        }
        return false;
    }
}

