package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.contentsearch.entity.ContentItem;

public abstract class KeItemContentSearchMovieBinding extends W {
    public final TextView keItemContentSearchActors;
    public final TextView keItemContentSearchActorsDesc;
    public final TextView keItemContentSearchDirectors;
    public final TextView keItemContentSearchDirectorsDesc;
    public final ImageView keItemContentSearchImage;
    public final ImageView keItemContentSearchImagePlaceholder;
    public final ConstraintLayout keItemContentSearchLayout;
    public final TextView keItemContentSearchRating;
    public final TextView keItemContentSearchRatingDesc;
    public final TextView keItemContentSearchRatingEmpty;
    public final ImageView keItemContentSearchRatingIcon;
    public final Barrier keItemContentSearchTextBarrier;
    public final TextView keItemContentSearchTitle;
    protected ContentItem mItem;

    public KeItemContentSearchMovieBinding(Object object0, View view0, int v, TextView textView0, TextView textView1, TextView textView2, TextView textView3, ImageView imageView0, ImageView imageView1, ConstraintLayout constraintLayout0, TextView textView4, TextView textView5, TextView textView6, ImageView imageView2, Barrier barrier0, TextView textView7) {
        super(object0, view0, v);
        this.keItemContentSearchActors = textView0;
        this.keItemContentSearchActorsDesc = textView1;
        this.keItemContentSearchDirectors = textView2;
        this.keItemContentSearchDirectorsDesc = textView3;
        this.keItemContentSearchImage = imageView0;
        this.keItemContentSearchImagePlaceholder = imageView1;
        this.keItemContentSearchLayout = constraintLayout0;
        this.keItemContentSearchRating = textView4;
        this.keItemContentSearchRatingDesc = textView5;
        this.keItemContentSearchRatingEmpty = textView6;
        this.keItemContentSearchRatingIcon = imageView2;
        this.keItemContentSearchTextBarrier = barrier0;
        this.keItemContentSearchTitle = textView7;
    }

    public static KeItemContentSearchMovieBinding bind(View view0) {
        return KeItemContentSearchMovieBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemContentSearchMovieBinding bind(View view0, Object object0) {
        return (KeItemContentSearchMovieBinding)W.bind(object0, view0, layout.ke_item_content_search_movie);
    }

    public ContentItem getItem() {
        return this.mItem;
    }

    public static KeItemContentSearchMovieBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemContentSearchMovieBinding.inflate(layoutInflater0, null);
    }

    public static KeItemContentSearchMovieBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemContentSearchMovieBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemContentSearchMovieBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemContentSearchMovieBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search_movie, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemContentSearchMovieBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemContentSearchMovieBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search_movie, null, false, object0);
    }

    public abstract void setItem(ContentItem arg1);
}

