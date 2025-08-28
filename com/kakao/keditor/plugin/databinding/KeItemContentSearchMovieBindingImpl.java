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

public class KeItemContentSearchMovieBindingImpl extends KeItemContentSearchMovieBinding {
    private long mDirtyFlags;
    private static final O sIncludes;
    private static final SparseIntArray sViewsWithIds;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        KeItemContentSearchMovieBindingImpl.sViewsWithIds = sparseIntArray0;
        sparseIntArray0.put(id.ke_item_content_search_image, 8);
        sparseIntArray0.put(id.ke_item_content_search_rating, 9);
        sparseIntArray0.put(id.ke_item_content_search_directors, 10);
        sparseIntArray0.put(id.ke_item_content_search_actors, 11);
        sparseIntArray0.put(id.ke_item_content_search_text_barrier, 12);
    }

    public KeItemContentSearchMovieBindingImpl(h h0, View view0) {
        this(h0, view0, W.mapBindings(h0, view0, 13, KeItemContentSearchMovieBindingImpl.sIncludes, KeItemContentSearchMovieBindingImpl.sViewsWithIds));
    }

    private KeItemContentSearchMovieBindingImpl(h h0, View view0, Object[] arr_object) {
        super(h0, view0, 0, ((TextView)arr_object[11]), ((TextView)arr_object[7]), ((TextView)arr_object[10]), ((TextView)arr_object[6]), ((ImageView)arr_object[8]), ((ImageView)arr_object[1]), ((ConstraintLayout)arr_object[0]), ((TextView)arr_object[9]), ((TextView)arr_object[4]), ((TextView)arr_object[5]), ((ImageView)arr_object[3]), ((Barrier)arr_object[12]), ((TextView)arr_object[2]));
        this.mDirtyFlags = -1L;
        this.keItemContentSearchActorsDesc.setTag(null);
        this.keItemContentSearchDirectorsDesc.setTag(null);
        this.keItemContentSearchImagePlaceholder.setTag(null);
        this.keItemContentSearchLayout.setTag(null);
        this.keItemContentSearchRatingDesc.setTag(null);
        this.keItemContentSearchRatingEmpty.setTag(null);
        this.keItemContentSearchRatingIcon.setTag(null);
        this.keItemContentSearchTitle.setTag(null);
        this.setRootTag(view0);
        this.invalidateAll();
    }

    @Override  // androidx.databinding.W
    public void executeBindings() {
        String s7;
        int v2;
        boolean z3;
        String s6;
        String s5;
        boolean z2;
        int v1;
        LoadingStatus loadingStatus0;
        String s4;
        String s3;
        String s2;
        String s1;
        String s;
        __monitor_enter(this);
        long v = this.mDirtyFlags;
        this.mDirtyFlags = 0L;
        __monitor_exit(this);
        ContentItem contentItem0 = this.mItem;
        if(Long.compare(v & 3L, 0L) == 0) {
            s4 = null;
            z2 = false;
            v2 = 0;
            s7 = null;
            s = null;
            z3 = false;
            v1 = 0;
            s5 = null;
            s6 = null;
        }
        else {
            if(contentItem0 == null) {
                s4 = null;
                loadingStatus0 = null;
                s = null;
                s1 = null;
                s2 = null;
                s3 = null;
            }
            else {
                s = contentItem0.getReleaseDate();
                s1 = contentItem0.getTitle();
                s2 = contentItem0.getActors();
                s3 = contentItem0.getDirectors();
                s4 = contentItem0.getRating();
                loadingStatus0 = contentItem0.getLoadingStatus();
            }
            boolean z = s == null ? false : s.isEmpty();
            boolean z1 = s4 == null ? false : s4.isEmpty();
            v1 = !z1;
            v = z ? v | 4L : v | 8L;
            z2 = z1;
            s5 = s2;
            s6 = s3;
            z3 = loadingStatus0 != Succeed.INSTANCE;
            v2 = !z;
            s7 = s1;
        }
        String s8 = (4L & v) == 0L ? null : this.keItemContentSearchRatingDesc.getResources().getString(string.ke_content_search_rating_only_desc, new Object[]{s4});
        String s9 = (v & 8L) == 0L ? null : this.keItemContentSearchRatingDesc.getResources().getString(string.ke_content_search_rating_desc, new Object[]{s4, s});
        int v3 = Long.compare(v & 3L, 0L);
        if(v3 == 0) {
            s9 = null;
        }
        else if(v2 == 0) {
            s9 = s8;
        }
        if(v3 != 0) {
            g.setText(this.keItemContentSearchActorsDesc, s5);
            g.setText(this.keItemContentSearchDirectorsDesc, s6);
            BindingAdapters.goneUnless(this.keItemContentSearchImagePlaceholder, Boolean.valueOf(z3));
            BindingAdapters.goneUnless(this.keItemContentSearchRatingDesc, Boolean.valueOf(((boolean)v1)));
            g.setText(this.keItemContentSearchRatingDesc, s9);
            BindingAdapters.goneUnless(this.keItemContentSearchRatingEmpty, Boolean.valueOf(z2));
            BindingAdapters.goneUnless(this.keItemContentSearchRatingIcon, Boolean.valueOf(((boolean)v1)));
            g.setText(this.keItemContentSearchTitle, s7);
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

    @Override  // com.kakao.keditor.plugin.databinding.KeItemContentSearchMovieBinding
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

