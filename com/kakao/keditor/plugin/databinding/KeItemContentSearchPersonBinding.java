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

public abstract class KeItemContentSearchPersonBinding extends W {
    public final ImageView keItemContentSearchImage;
    public final ImageView keItemContentSearchImagePlaceholder;
    public final TextView keItemContentSearchJob;
    public final TextView keItemContentSearchJobDesc;
    public final ConstraintLayout keItemContentSearchLayout;
    public final TextView keItemContentSearchMemberOf;
    public final TextView keItemContentSearchMemberOfDesc;
    public final Barrier keItemContentSearchTextBarrier;
    public final TextView keItemContentSearchTitle;
    protected ContentItem mItem;

    public KeItemContentSearchPersonBinding(Object object0, View view0, int v, ImageView imageView0, ImageView imageView1, TextView textView0, TextView textView1, ConstraintLayout constraintLayout0, TextView textView2, TextView textView3, Barrier barrier0, TextView textView4) {
        super(object0, view0, v);
        this.keItemContentSearchImage = imageView0;
        this.keItemContentSearchImagePlaceholder = imageView1;
        this.keItemContentSearchJob = textView0;
        this.keItemContentSearchJobDesc = textView1;
        this.keItemContentSearchLayout = constraintLayout0;
        this.keItemContentSearchMemberOf = textView2;
        this.keItemContentSearchMemberOfDesc = textView3;
        this.keItemContentSearchTextBarrier = barrier0;
        this.keItemContentSearchTitle = textView4;
    }

    public static KeItemContentSearchPersonBinding bind(View view0) {
        return KeItemContentSearchPersonBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemContentSearchPersonBinding bind(View view0, Object object0) {
        return (KeItemContentSearchPersonBinding)W.bind(object0, view0, layout.ke_item_content_search_person);
    }

    public ContentItem getItem() {
        return this.mItem;
    }

    public static KeItemContentSearchPersonBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemContentSearchPersonBinding.inflate(layoutInflater0, null);
    }

    public static KeItemContentSearchPersonBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemContentSearchPersonBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemContentSearchPersonBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemContentSearchPersonBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search_person, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemContentSearchPersonBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemContentSearchPersonBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search_person, null, false, object0);
    }

    public abstract void setItem(ContentItem arg1);
}

