package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.blockquote.BlockQuoteItem;
import com.kakao.keditor.widget.KeditorEditText;

public abstract class KeItemBlockQuoteBinding extends W {
    public final KeditorEditText keItemEdit;
    protected BlockQuoteItem mItem;
    public final ImageView quoteImage;

    public KeItemBlockQuoteBinding(Object object0, View view0, int v, KeditorEditText keditorEditText0, ImageView imageView0) {
        super(object0, view0, v);
        this.keItemEdit = keditorEditText0;
        this.quoteImage = imageView0;
    }

    public static KeItemBlockQuoteBinding bind(View view0) {
        return KeItemBlockQuoteBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemBlockQuoteBinding bind(View view0, Object object0) {
        return (KeItemBlockQuoteBinding)W.bind(object0, view0, layout.ke_item_block_quote);
    }

    public BlockQuoteItem getItem() {
        return this.mItem;
    }

    public static KeItemBlockQuoteBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemBlockQuoteBinding.inflate(layoutInflater0, null);
    }

    public static KeItemBlockQuoteBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemBlockQuoteBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemBlockQuoteBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemBlockQuoteBinding)W.inflateInternal(layoutInflater0, layout.ke_item_block_quote, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemBlockQuoteBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemBlockQuoteBinding)W.inflateInternal(layoutInflater0, layout.ke_item_block_quote, null, false, object0);
    }

    public abstract void setItem(BlockQuoteItem arg1);
}

