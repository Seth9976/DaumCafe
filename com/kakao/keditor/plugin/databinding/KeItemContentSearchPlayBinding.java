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

public abstract class KeItemContentSearchPlayBinding extends W {
    public final TextView keItemContentSearchActors;
    public final TextView keItemContentSearchActorsDesc;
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

    public KeItemContentSearchPlayBinding(Object object0, View view0, int v, TextView textView0, TextView textView1, TextView textView2, TextView textView3, ImageView imageView0, ImageView imageView1, ConstraintLayout constraintLayout0, TextView textView4, TextView textView5, Barrier barrier0, TextView textView6) {
        super(object0, view0, v);
        this.keItemContentSearchActors = textView0;
        this.keItemContentSearchActorsDesc = textView1;
        this.keItemContentSearchDate = textView2;
        this.keItemContentSearchDateDesc = textView3;
        this.keItemContentSearchImage = imageView0;
        this.keItemContentSearchImagePlaceholder = imageView1;
        this.keItemContentSearchLayout = constraintLayout0;
        this.keItemContentSearchLocation = textView4;
        this.keItemContentSearchLocationDesc = textView5;
        this.keItemContentSearchTextBarrier = barrier0;
        this.keItemContentSearchTitle = textView6;
    }

    public static KeItemContentSearchPlayBinding bind(View view0) {
        return KeItemContentSearchPlayBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemContentSearchPlayBinding bind(View view0, Object object0) {
        return (KeItemContentSearchPlayBinding)W.bind(object0, view0, layout.ke_item_content_search_play);
    }

    public ContentItem getItem() {
        return this.mItem;
    }

    public static KeItemContentSearchPlayBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemContentSearchPlayBinding.inflate(layoutInflater0, null);
    }

    public static KeItemContentSearchPlayBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemContentSearchPlayBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemContentSearchPlayBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemContentSearchPlayBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search_play, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemContentSearchPlayBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemContentSearchPlayBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search_play, null, false, object0);
    }

    public abstract void setItem(ContentItem arg1);
}

