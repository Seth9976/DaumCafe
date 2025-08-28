package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.contentsearch.entity.ContentItem;

public abstract class KeItemContentSearchBinding extends W {
    public final View keItemBorderView;
    public final KeItemContentSearchBookBinding keItemContentSearchBook;
    public final View keItemContentSearchBorderView;
    public final Barrier keItemContentSearchBottomBarrier;
    public final KeItemContentSearchExhibitionBinding keItemContentSearchExhibition;
    public final KeItemContentSearchMovieBinding keItemContentSearchMovie;
    public final KeItemContentSearchMusicBinding keItemContentSearchMusic;
    public final ConstraintLayout keItemContentSearchParentLayout;
    public final KeItemContentSearchPersonBinding keItemContentSearchPerson;
    public final KeItemContentSearchPlayBinding keItemContentSearchPlay;
    public final Barrier keItemContentSearchTopBarrier;
    public final KeItemContentSearchTvBinding keItemContentSearchTv;
    protected ContentItem mContentItem;
    protected boolean mHasFocus;

    public KeItemContentSearchBinding(Object object0, View view0, int v, View view1, KeItemContentSearchBookBinding keItemContentSearchBookBinding0, View view2, Barrier barrier0, KeItemContentSearchExhibitionBinding keItemContentSearchExhibitionBinding0, KeItemContentSearchMovieBinding keItemContentSearchMovieBinding0, KeItemContentSearchMusicBinding keItemContentSearchMusicBinding0, ConstraintLayout constraintLayout0, KeItemContentSearchPersonBinding keItemContentSearchPersonBinding0, KeItemContentSearchPlayBinding keItemContentSearchPlayBinding0, Barrier barrier1, KeItemContentSearchTvBinding keItemContentSearchTvBinding0) {
        super(object0, view0, v);
        this.keItemBorderView = view1;
        this.keItemContentSearchBook = keItemContentSearchBookBinding0;
        this.keItemContentSearchBorderView = view2;
        this.keItemContentSearchBottomBarrier = barrier0;
        this.keItemContentSearchExhibition = keItemContentSearchExhibitionBinding0;
        this.keItemContentSearchMovie = keItemContentSearchMovieBinding0;
        this.keItemContentSearchMusic = keItemContentSearchMusicBinding0;
        this.keItemContentSearchParentLayout = constraintLayout0;
        this.keItemContentSearchPerson = keItemContentSearchPersonBinding0;
        this.keItemContentSearchPlay = keItemContentSearchPlayBinding0;
        this.keItemContentSearchTopBarrier = barrier1;
        this.keItemContentSearchTv = keItemContentSearchTvBinding0;
    }

    public static KeItemContentSearchBinding bind(View view0) {
        return KeItemContentSearchBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemContentSearchBinding bind(View view0, Object object0) {
        return (KeItemContentSearchBinding)W.bind(object0, view0, layout.ke_item_content_search);
    }

    public ContentItem getContentItem() {
        return this.mContentItem;
    }

    public boolean getHasFocus() {
        return this.mHasFocus;
    }

    public static KeItemContentSearchBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemContentSearchBinding.inflate(layoutInflater0, null);
    }

    public static KeItemContentSearchBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemContentSearchBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemContentSearchBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemContentSearchBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemContentSearchBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemContentSearchBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search, null, false, object0);
    }

    public abstract void setContentItem(ContentItem arg1);

    public abstract void setHasFocus(boolean arg1);
}

