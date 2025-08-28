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

public abstract class KeItemContentSearchBookBinding extends W {
    public final TextView keItemContentSearchAuthor;
    public final TextView keItemContentSearchAuthorDesc;
    public final ImageView keItemContentSearchImage;
    public final ImageView keItemContentSearchImagePlaceholder;
    public final ConstraintLayout keItemContentSearchLayout;
    public final TextView keItemContentSearchPublicationDate;
    public final TextView keItemContentSearchPublicationDateDesc;
    public final TextView keItemContentSearchPublisher;
    public final TextView keItemContentSearchPublisherDesc;
    public final Barrier keItemContentSearchTextBarrier;
    public final TextView keItemContentSearchTitle;
    protected ContentItem mItem;

    public KeItemContentSearchBookBinding(Object object0, View view0, int v, TextView textView0, TextView textView1, ImageView imageView0, ImageView imageView1, ConstraintLayout constraintLayout0, TextView textView2, TextView textView3, TextView textView4, TextView textView5, Barrier barrier0, TextView textView6) {
        super(object0, view0, v);
        this.keItemContentSearchAuthor = textView0;
        this.keItemContentSearchAuthorDesc = textView1;
        this.keItemContentSearchImage = imageView0;
        this.keItemContentSearchImagePlaceholder = imageView1;
        this.keItemContentSearchLayout = constraintLayout0;
        this.keItemContentSearchPublicationDate = textView2;
        this.keItemContentSearchPublicationDateDesc = textView3;
        this.keItemContentSearchPublisher = textView4;
        this.keItemContentSearchPublisherDesc = textView5;
        this.keItemContentSearchTextBarrier = barrier0;
        this.keItemContentSearchTitle = textView6;
    }

    public static KeItemContentSearchBookBinding bind(View view0) {
        return KeItemContentSearchBookBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemContentSearchBookBinding bind(View view0, Object object0) {
        return (KeItemContentSearchBookBinding)W.bind(object0, view0, layout.ke_item_content_search_book);
    }

    public ContentItem getItem() {
        return this.mItem;
    }

    public static KeItemContentSearchBookBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemContentSearchBookBinding.inflate(layoutInflater0, null);
    }

    public static KeItemContentSearchBookBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemContentSearchBookBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemContentSearchBookBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemContentSearchBookBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search_book, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemContentSearchBookBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemContentSearchBookBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search_book, null, false, object0);
    }

    public abstract void setItem(ContentItem arg1);
}

