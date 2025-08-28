package com.kakao.keditor.plugin.databinding;

import P0.g;
import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.itemspec.table.BindingAdapter;
import com.kakao.keditor.plugin.itemspec.table.TableCellBackgroundView;
import com.kakao.keditor.widget.KeditorEditText;

public class KeItemTableCellBindingImpl extends KeItemTableCellBinding {
    private long mDirtyFlags;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    public KeItemTableCellBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 2, KeItemTableCellBindingImpl.sIncludes, KeItemTableCellBindingImpl.sViewsWithIds));
    }

    private KeItemTableCellBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((TableCellBackgroundView)arr_object[0]), ((KeditorEditText)arr_object[1]));
        this.mDirtyFlags = -1L;
        this.keTableCellBackground.setTag(null);
        this.keTableCellContent.setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        double f = this.mCellWidth;
        int v1 = this.mFontColor;
        SpannableStringBuilder spannableStringBuilder0 = this.mText;
        int v2 = Long.compare(10L & v, 0L);
        int v3 = Long.compare(v & 12L, 0L);
        if(Long.compare(9L & v, 0L) != 0) {
            BindingAdapter.setLayoutWidth(this.keTableCellBackground, f);
        }
        if(v3 != 0) {
            g.setText(this.keTableCellContent, spannableStringBuilder0);
        }
        if(v2 != 0) {
            this.keTableCellContent.setTextColor(v1);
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

    @Override  // com.kakao.keditor.plugin.databinding.KeItemTableCellBinding
    public void setCellWidth(double f) {
        this.mCellWidth = f;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.cellWidth);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeItemTableCellBinding
    public void setFontColor(int v) {
        this.mFontColor = v;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.fontColor);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeItemTableCellBinding
    public void setText(SpannableStringBuilder spannableStringBuilder0) {
        this.mText = spannableStringBuilder0;
        __monitor_enter(this);
        this.mDirtyFlags |= 4L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.text);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.cellWidth == v) {
            this.setCellWidth(((double)(((Double)object0))));
            return true;
        }
        if(BR.fontColor == v) {
            this.setFontColor(((int)(((Integer)object0))));
            return true;
        }
        if(BR.text == v) {
            this.setText(((SpannableStringBuilder)object0));
            return true;
        }
        return false;
    }
}

