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
import com.kakao.keditor.plugin.attrs.LoadingStatus.Succeed;
import com.kakao.keditor.plugin.attrs.LoadingStatus;
import com.kakao.keditor.plugin.itemspec.contentsearch.entity.ContentItem;
import com.kakao.keditor.standard.BindingAdapters;

public class KeItemContentSearchPersonBindingImpl extends KeItemContentSearchPersonBinding {
    private long mDirtyFlags;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        KeItemContentSearchPersonBindingImpl.sViewsWithIds = sparseIntArray0;
        sparseIntArray0.put(id.ke_item_content_search_image, 5);
        sparseIntArray0.put(id.ke_item_content_search_job, 6);
        sparseIntArray0.put(id.ke_item_content_search_member_of, 7);
        sparseIntArray0.put(id.ke_item_content_search_text_barrier, 8);
    }

    public KeItemContentSearchPersonBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 9, KeItemContentSearchPersonBindingImpl.sIncludes, KeItemContentSearchPersonBindingImpl.sViewsWithIds));
    }

    private KeItemContentSearchPersonBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((ImageView)arr_object[5]), ((ImageView)arr_object[1]), ((TextView)arr_object[6]), ((TextView)arr_object[3]), ((ConstraintLayout)arr_object[0]), ((TextView)arr_object[7]), ((TextView)arr_object[4]), ((Barrier)arr_object[8]), ((TextView)arr_object[2]));
        this.mDirtyFlags = -1L;
        this.keItemContentSearchImagePlaceholder.setTag(null);
        this.keItemContentSearchJobDesc.setTag(null);
        this.keItemContentSearchLayout.setTag(null);
        this.keItemContentSearchMemberOfDesc.setTag(null);
        this.keItemContentSearchTitle.setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        String s2;
        String s1;
        String s;
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        ContentItem contentItem0 = this.mItem;
        int v1 = Long.compare(v & 3L, 0L);
        boolean z = false;
        LoadingStatus loadingStatus0 = null;
        if(v1 == 0) {
            s = null;
            s2 = null;
        }
        else {
            if(contentItem0 == null) {
                s = null;
                s2 = null;
                s1 = null;
            }
            else {
                loadingStatus0 = contentItem0.getLoadingStatus();
                s = contentItem0.getTitle();
                s1 = contentItem0.getJobTitles();
                s2 = contentItem0.getMemberOf();
            }
            if(loadingStatus0 != Succeed.INSTANCE) {
                z = true;
            }
            loadingStatus0 = s1;
        }
        if(v1 != 0) {
            BindingAdapters.goneUnless(this.keItemContentSearchImagePlaceholder, Boolean.valueOf(z));
            g.setText(this.keItemContentSearchJobDesc, ((CharSequence)loadingStatus0));
            g.setText(this.keItemContentSearchMemberOfDesc, s2);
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

    @Override  // com.kakao.keditor.plugin.databinding.KeItemContentSearchPersonBinding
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

