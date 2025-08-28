package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.W;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.keditor.plugin.R.layout;

public abstract class KeViewCodeBlockLanguageOverlayBinding extends W {
    public final RecyclerView list;

    public KeViewCodeBlockLanguageOverlayBinding(Object object0, View view0, int v, RecyclerView recyclerView0) {
        super(object0, view0, v);
        this.list = recyclerView0;
    }

    public static KeViewCodeBlockLanguageOverlayBinding bind(View view0) {
        return KeViewCodeBlockLanguageOverlayBinding.bind(view0, null);
    }

    @Deprecated
    public static KeViewCodeBlockLanguageOverlayBinding bind(View view0, Object object0) {
        return (KeViewCodeBlockLanguageOverlayBinding)W.bind(object0, view0, layout.ke_view_code_block_language_overlay);
    }

    public static KeViewCodeBlockLanguageOverlayBinding inflate(LayoutInflater layoutInflater0) {
        return KeViewCodeBlockLanguageOverlayBinding.inflate(layoutInflater0, null);
    }

    public static KeViewCodeBlockLanguageOverlayBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeViewCodeBlockLanguageOverlayBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeViewCodeBlockLanguageOverlayBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeViewCodeBlockLanguageOverlayBinding)W.inflateInternal(layoutInflater0, layout.ke_view_code_block_language_overlay, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeViewCodeBlockLanguageOverlayBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeViewCodeBlockLanguageOverlayBinding)W.inflateInternal(layoutInflater0, layout.ke_view_code_block_language_overlay, null, false, object0);
    }
}

