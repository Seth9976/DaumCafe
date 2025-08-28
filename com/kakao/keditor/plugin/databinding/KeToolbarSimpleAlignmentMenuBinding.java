package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener;

public abstract class KeToolbarSimpleAlignmentMenuBinding extends W {
    public final ImageView keBtnAlign;
    public final ImageView keBtnDelete;
    protected SimpleAlignMenuClickListener mAlignMenuClickListener;
    protected Alignment mAlignment;
    protected boolean mDisplayMenu;

    public KeToolbarSimpleAlignmentMenuBinding(Object object0, View view0, int v, ImageView imageView0, ImageView imageView1) {
        super(object0, view0, v);
        this.keBtnAlign = imageView0;
        this.keBtnDelete = imageView1;
    }

    public static KeToolbarSimpleAlignmentMenuBinding bind(View view0) {
        return KeToolbarSimpleAlignmentMenuBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarSimpleAlignmentMenuBinding bind(View view0, Object object0) {
        return (KeToolbarSimpleAlignmentMenuBinding)W.bind(object0, view0, layout.ke_toolbar_simple_alignment_menu);
    }

    public SimpleAlignMenuClickListener getAlignMenuClickListener() {
        return this.mAlignMenuClickListener;
    }

    public Alignment getAlignment() {
        return this.mAlignment;
    }

    public boolean getDisplayMenu() {
        return this.mDisplayMenu;
    }

    public static KeToolbarSimpleAlignmentMenuBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarSimpleAlignmentMenuBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarSimpleAlignmentMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarSimpleAlignmentMenuBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarSimpleAlignmentMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarSimpleAlignmentMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_simple_alignment_menu, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarSimpleAlignmentMenuBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarSimpleAlignmentMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_simple_alignment_menu, null, false, object0);
    }

    public abstract void setAlignMenuClickListener(SimpleAlignMenuClickListener arg1);

    public abstract void setAlignment(Alignment arg1);

    public abstract void setDisplayMenu(boolean arg1);
}

