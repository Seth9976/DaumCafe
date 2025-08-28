package com.kakao.keditor.plugin.databinding;

import P0.g;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.R.drawable;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.itemspec.opengraph.OpenGraphItem;
import com.kakao.keditor.standard.BindingAdapters;
import m.a;

public class KeItemOpengraphBindingImpl extends KeItemOpengraphBinding {
    private long mDirtyFlags;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        KeItemOpengraphBindingImpl.sViewsWithIds = sparseIntArray0;
        sparseIntArray0.put(id.ke_item_opengraph_thumbnail, 5);
        sparseIntArray0.put(id.ke_item_opengraph_line, 6);
    }

    public KeItemOpengraphBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 7, KeItemOpengraphBindingImpl.sIncludes, KeItemOpengraphBindingImpl.sViewsWithIds));
    }

    private KeItemOpengraphBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((View)arr_object[4]), ((TextView)arr_object[2]), ((View)arr_object[6]), ((TextView)arr_object[3]), ((ImageView)arr_object[5]), ((TextView)arr_object[1]), ((RelativeLayout)arr_object[0]));
        this.mDirtyFlags = -1L;
        this.keItemOpengraphBorder.setTag(null);
        this.keItemOpengraphHostText.setTag(null);
        this.keItemOpengraphLoading.setTag(null);
        this.keItemOpengraphTitleText.setTag(null);
        this.keItemOpengraphWrapper.setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        String s1;
        Drawable drawable0;
        int v1;
        Context context0;
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        boolean z = this.mHasFocus;
        OpenGraphItem openGraphItem0 = this.mItem;
        boolean z1 = this.mIsNowLoading;
        String s = null;
        if(Long.compare(v & 9L, 0L) == 0) {
            drawable0 = null;
        }
        else {
            v |= (z ? 0x20L : 16L);
            if(z) {
                context0 = this.keItemOpengraphBorder.getContext();
                v1 = drawable.ke_border_ke_item_focused;
            }
            else {
                context0 = this.keItemOpengraphBorder.getContext();
                v1 = drawable.ke_border_ke_item;
            }
            drawable0 = a.getDrawable(context0, v1);
        }
        int v2 = Long.compare(10L & v, 0L);
        if(v2 == 0 || openGraphItem0 == null) {
            s1 = null;
        }
        else {
            s = openGraphItem0.getUrl();
            s1 = openGraphItem0.getTitle();
        }
        int v3 = Long.compare(12L & v, 0L);
        if((v & 9L) != 0L) {
            BindingAdapters.setBackgroundSrcDrawable(this.keItemOpengraphBorder, drawable0);
        }
        if(v2 != 0) {
            g.setText(this.keItemOpengraphHostText, s);
            g.setText(this.keItemOpengraphTitleText, s1);
        }
        if(v3 != 0) {
            BindingAdapters.goneUnless(this.keItemOpengraphLoading, Boolean.valueOf(z1));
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

    @Override  // com.kakao.keditor.plugin.databinding.KeItemOpengraphBinding
    public void setHasFocus(boolean z) {
        this.mHasFocus = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.hasFocus);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeItemOpengraphBinding
    public void setIsNowLoading(boolean z) {
        this.mIsNowLoading = z;
        __monitor_enter(this);
        this.mDirtyFlags |= 4L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.isNowLoading);
        super.requestRebind();
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeItemOpengraphBinding
    public void setItem(OpenGraphItem openGraphItem0) {
        this.mItem = openGraphItem0;
        __monitor_enter(this);
        this.mDirtyFlags |= 2L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.hasFocus == v) {
            this.setHasFocus(((Boolean)object0).booleanValue());
            return true;
        }
        if(BR.item == v) {
            this.setItem(((OpenGraphItem)object0));
            return true;
        }
        if(BR.isNowLoading == v) {
            this.setIsNowLoading(((Boolean)object0).booleanValue());
            return true;
        }
        return false;
    }
}

