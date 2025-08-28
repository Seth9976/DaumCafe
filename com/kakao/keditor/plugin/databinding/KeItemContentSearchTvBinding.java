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

public abstract class KeItemContentSearchTvBinding extends W {
    public final TextView keItemContentSearchActors;
    public final TextView keItemContentSearchActorsDesc;
    public final TextView keItemContentSearchChannel;
    public final TextView keItemContentSearchChannelDesc;
    public final ImageView keItemContentSearchImage;
    public final ImageView keItemContentSearchImagePlaceholder;
    public final ConstraintLayout keItemContentSearchLayout;
    public final TextView keItemContentSearchStartTimeDesc;
    public final Barrier keItemContentSearchTextBarrier;
    public final TextView keItemContentSearchTime;
    public final TextView keItemContentSearchTimeDesc;
    public final View keItemContentSearchTimeDivider;
    public final TextView keItemContentSearchTitle;
    protected ContentItem mItem;

    public KeItemContentSearchTvBinding(Object object0, View view0, int v, TextView textView0, TextView textView1, TextView textView2, TextView textView3, ImageView imageView0, ImageView imageView1, ConstraintLayout constraintLayout0, TextView textView4, Barrier barrier0, TextView textView5, TextView textView6, View view1, TextView textView7) {
        super(object0, view0, v);
        this.keItemContentSearchActors = textView0;
        this.keItemContentSearchActorsDesc = textView1;
        this.keItemContentSearchChannel = textView2;
        this.keItemContentSearchChannelDesc = textView3;
        this.keItemContentSearchImage = imageView0;
        this.keItemContentSearchImagePlaceholder = imageView1;
        this.keItemContentSearchLayout = constraintLayout0;
        this.keItemContentSearchStartTimeDesc = textView4;
        this.keItemContentSearchTextBarrier = barrier0;
        this.keItemContentSearchTime = textView5;
        this.keItemContentSearchTimeDesc = textView6;
        this.keItemContentSearchTimeDivider = view1;
        this.keItemContentSearchTitle = textView7;
    }

    public static KeItemContentSearchTvBinding bind(View view0) {
        return KeItemContentSearchTvBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemContentSearchTvBinding bind(View view0, Object object0) {
        return (KeItemContentSearchTvBinding)W.bind(object0, view0, layout.ke_item_content_search_tv);
    }

    public ContentItem getItem() {
        return this.mItem;
    }

    public static KeItemContentSearchTvBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemContentSearchTvBinding.inflate(layoutInflater0, null);
    }

    public static KeItemContentSearchTvBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemContentSearchTvBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemContentSearchTvBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemContentSearchTvBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search_tv, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemContentSearchTvBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemContentSearchTvBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search_tv, null, false, object0);
    }

    public abstract void setItem(ContentItem arg1);
}

