package com.kakao.keditor.plugin.databinding;

import P0.g;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.O;
import androidx.databinding.W;
import androidx.databinding.h;
import com.kakao.keditor.plugin.BR;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.R.string;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Succeed;
import com.kakao.keditor.plugin.attrs.LoadingStatus;
import com.kakao.keditor.plugin.itemspec.contentsearch.entity.ContentItem;
import com.kakao.keditor.standard.BindingAdapters;

public class KeItemContentSearchPlayBindingImpl extends KeItemContentSearchPlayBinding {
    private long mDirtyFlags;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        KeItemContentSearchPlayBindingImpl.sViewsWithIds = sparseIntArray0;
        sparseIntArray0.put(id.ke_item_content_search_image, 6);
        sparseIntArray0.put(id.ke_item_content_search_date, 7);
        sparseIntArray0.put(id.ke_item_content_search_location, 8);
        sparseIntArray0.put(id.ke_item_content_search_actors, 9);
        sparseIntArray0.put(id.ke_item_content_search_text_barrier, 10);
    }

    public KeItemContentSearchPlayBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 11, KeItemContentSearchPlayBindingImpl.sIncludes, KeItemContentSearchPlayBindingImpl.sViewsWithIds));
    }

    private KeItemContentSearchPlayBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((TextView)arr_object[9]), ((TextView)arr_object[5]), ((TextView)arr_object[7]), ((TextView)arr_object[3]), ((ImageView)arr_object[6]), ((ImageView)arr_object[1]), ((ConstraintLayout)arr_object[0]), ((TextView)arr_object[8]), ((TextView)arr_object[4]), ((Barrier)arr_object[10]), ((TextView)arr_object[2]));
        this.mDirtyFlags = -1L;
        this.keItemContentSearchActorsDesc.setTag(null);
        this.keItemContentSearchDateDesc.setTag(null);
        this.keItemContentSearchImagePlaceholder.setTag(null);
        this.keItemContentSearchLayout.setTag(null);
        this.keItemContentSearchLocationDesc.setTag(null);
        this.keItemContentSearchTitle.setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        String s7;
        String s6;
        String s5;
        String s4;
        String s3;
        boolean z2;
        boolean z1;
        String s2;
        String s1;
        String s;
        LoadingStatus loadingStatus0;
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        ContentItem contentItem0 = this.mItem;
        boolean z = false;
        if(Long.compare(v & 3L, 0L) == 0) {
            z2 = false;
            s3 = null;
            s = null;
            s1 = null;
        }
        else {
            if(contentItem0 == null) {
                z1 = false;
                loadingStatus0 = null;
                s = null;
                s1 = null;
                s2 = null;
            }
            else {
                loadingStatus0 = contentItem0.getLoadingStatus();
                s = contentItem0.getTitle();
                s1 = contentItem0.getActors();
                s2 = contentItem0.getLocation();
                z1 = contentItem0.isDateNotEmpty();
            }
            v = z1 ? v | 8L : v | 4L;
            if(loadingStatus0 != Succeed.INSTANCE) {
                z = true;
            }
            z2 = z;
            s3 = s2;
            z = z1;
        }
        if((8L & v) == 0L) {
            s6 = null;
        }
        else {
            if(contentItem0 == null) {
                s5 = null;
                s4 = null;
            }
            else {
                s4 = contentItem0.getEndDate();
                s5 = contentItem0.getStartDate();
            }
            s6 = this.keItemContentSearchDateDesc.getResources().getString(string.ke_content_search_date_desc, new Object[]{s5, s4});
        }
        int v1 = Long.compare(v & 3L, 0L);
        if(v1 == 0) {
            s7 = null;
        }
        else {
            if(!z) {
                s6 = "-";
            }
            s7 = s6;
        }
        if(v1 != 0) {
            g.setText(this.keItemContentSearchActorsDesc, s1);
            g.setText(this.keItemContentSearchDateDesc, s7);
            BindingAdapters.goneUnless(this.keItemContentSearchImagePlaceholder, Boolean.valueOf(z2));
            g.setText(this.keItemContentSearchLocationDesc, s3);
            g.setText(this.keItemContentSearchTitle, s);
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
        this.mDirtyFlags = 2L;
        __monitor_exit(this);
        this.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean onFieldChange(int v, Object object0, int v1) {
        return false;
    }

    @Override  // com.kakao.keditor.plugin.databinding.KeItemContentSearchPlayBinding
    public void setItem(ContentItem contentItem0) {
        this.mItem = contentItem0;
        __monitor_enter(this);
        this.mDirtyFlags |= 1L;
        __monitor_exit(this);
        this.notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override  // androidx.databinding.W
    public boolean setVariable(int v, Object object0) {
        if(BR.item == v) {
            this.setItem(((ContentItem)object0));
            return true;
        }
        return false;
    }
}

