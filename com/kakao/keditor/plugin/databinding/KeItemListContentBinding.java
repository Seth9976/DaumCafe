package com.kakao.keditor.plugin.databinding;

import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.textlist.ListType;
import com.kakao.keditor.widget.KeditorEditText;

public abstract class KeItemListContentBinding extends W {
    public final ImageView keListItemBullet;
    public final KeditorEditText keListItemContent;
    public final TextView keListItemIndex;
    protected int mIndex;
    protected SpannableStringBuilder mText;
    protected ListType mType;

    public KeItemListContentBinding(Object object0, View view0, int v, ImageView imageView0, KeditorEditText keditorEditText0, TextView textView0) {
        super(object0, view0, v);
        this.keListItemBullet = imageView0;
        this.keListItemContent = keditorEditText0;
        this.keListItemIndex = textView0;
    }

    public static KeItemListContentBinding bind(View view0) {
        return KeItemListContentBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemListContentBinding bind(View view0, Object object0) {
        return (KeItemListContentBinding)W.bind(object0, view0, layout.ke_item_list_content);
    }

    public int getIndex() {
        return this.mIndex;
    }

    public SpannableStringBuilder getText() {
        return this.mText;
    }

    public ListType getType() {
        return this.mType;
    }

    public static KeItemListContentBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemListContentBinding.inflate(layoutInflater0, null);
    }

    public static KeItemListContentBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemListContentBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemListContentBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemListContentBinding)W.inflateInternal(layoutInflater0, layout.ke_item_list_content, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemListContentBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemListContentBinding)W.inflateInternal(layoutInflater0, layout.ke_item_list_content, null, false, object0);
    }

    public abstract void setIndex(int arg1);

    public abstract void setText(SpannableStringBuilder arg1);

    public abstract void setType(ListType arg1);
}

