package com.kakao.keditor.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.R.layout;
import com.kakao.keditor.plugin.itemspec.menulistener.SimpleDeleteMenuClickListener;

public abstract class KeToolbarSimpleDeletionMenuBinding extends W {
    public final ImageView keBtnDelete;
    protected SimpleDeleteMenuClickListener mDeleteListener;
    protected boolean mDisplayMenu;

    public KeToolbarSimpleDeletionMenuBinding(Object object0, View view0, int v, ImageView imageView0) {
        super(object0, view0, v);
        this.keBtnDelete = imageView0;
    }

    public static KeToolbarSimpleDeletionMenuBinding bind(View view0) {
        return KeToolbarSimpleDeletionMenuBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarSimpleDeletionMenuBinding bind(View view0, Object object0) {
        return (KeToolbarSimpleDeletionMenuBinding)W.bind(object0, view0, layout.ke_toolbar_simple_deletion_menu);
    }

    public SimpleDeleteMenuClickListener getDeleteListener() {
        return this.mDeleteListener;
    }

    public boolean getDisplayMenu() {
        return this.mDisplayMenu;
    }

    public static KeToolbarSimpleDeletionMenuBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarSimpleDeletionMenuBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarSimpleDeletionMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarSimpleDeletionMenuBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarSimpleDeletionMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarSimpleDeletionMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_simple_deletion_menu, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarSimpleDeletionMenuBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarSimpleDeletionMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_simple_deletion_menu, null, false, object0);
    }

    public abstract void setDeleteListener(SimpleDeleteMenuClickListener arg1);

    public abstract void setDisplayMenu(boolean arg1);
}

