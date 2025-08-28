package com.kakao.keditor.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.W;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.keditor.R.layout;

public abstract class KeToolbarOverlayBinding extends W {
    public final FrameLayout flRoot;
    public final RecyclerView list;

    public KeToolbarOverlayBinding(Object object0, View view0, int v, FrameLayout frameLayout0, RecyclerView recyclerView0) {
        super(object0, view0, v);
        this.flRoot = frameLayout0;
        this.list = recyclerView0;
    }

    public static KeToolbarOverlayBinding bind(View view0) {
        return KeToolbarOverlayBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarOverlayBinding bind(View view0, Object object0) {
        return (KeToolbarOverlayBinding)W.bind(object0, view0, layout.ke_toolbar_overlay);
    }

    public static KeToolbarOverlayBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarOverlayBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarOverlayBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarOverlayBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarOverlayBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarOverlayBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_overlay, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarOverlayBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarOverlayBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_overlay, null, false, object0);
    }
}

