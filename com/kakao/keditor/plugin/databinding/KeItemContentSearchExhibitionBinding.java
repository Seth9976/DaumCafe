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

public abstract class KeItemContentSearchExhibitionBinding extends W {
    public final TextView keItemContentSearchDate;
    public final TextView keItemContentSearchDateDesc;
    public final ImageView keItemContentSearchImage;
    public final ImageView keItemContentSearchImagePlaceholder;
    public final ConstraintLayout keItemContentSearchLayout;
    public final TextView keItemContentSearchLocation;
    public final TextView keItemContentSearchLocationDesc;
    public final Barrier keItemContentSearchTextBarrier;
    public final TextView keItemContentSearchTitle;
    protected ContentItem mItem;

    public KeItemContentSearchExhibitionBinding(Object object0, View view0, int v, TextView textView0, TextView textView1, ImageView imageView0, ImageView imageView1, ConstraintLayout constraintLayout0, TextView textView2, TextView textView3, Barrier barrier0, TextView textView4) {
        super(object0, view0, v);
        this.keItemContentSearchDate = textView0;
        this.keItemContentSearchDateDesc = textView1;
        this.keItemContentSearchImage = imageView0;
        this.keItemContentSearchImagePlaceholder = imageView1;
        this.keItemContentSearchLayout = constraintLayout0;
        this.keItemContentSearchLocation = textView2;
        this.keItemContentSearchLocationDesc = textView3;
        this.keItemContentSearchTextBarrier = barrier0;
        this.keItemContentSearchTitle = textView4;
    }

    public static KeItemContentSearchExhibitionBinding bind(View view0) {
        return KeItemContentSearchExhibitionBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemContentSearchExhibitionBinding bind(View view0, Object object0) {
        return (KeItemContentSearchExhibitionBinding)W.bind(object0, view0, layout.ke_item_content_search_exhibition);
    }

    public ContentItem getItem() {
        return this.mItem;
    }

    public static KeItemContentSearchExhibitionBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemContentSearchExhibitionBinding.inflate(layoutInflater0, null);
    }

    public static KeItemContentSearchExhibitionBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemContentSearchExhibitionBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemContentSearchExhibitionBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemContentSearchExhibitionBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search_exhibition, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemContentSearchExhibitionBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemContentSearchExhibitionBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search_exhibition, null, false, object0);
    }

    public abstract void setItem(ContentItem arg1);
}

