package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.itemspec.menulistener.CodeMenuClickListener;
import com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener;

public abstract class KeToolbarPollMenuBinding extends W {
    public final ImageView keBtnAlign;
    public final ImageView keBtnDelete;
    public final ImageView keBtnEditPoll;
    protected SimpleAlignMenuClickListener mAlignMenuClickListener;
    protected Alignment mAlignment;
    protected CodeMenuClickListener mCodeMenuListener;
    protected boolean mDisplayMenu;

    public KeToolbarPollMenuBinding(Object object0, View view0, int v, ImageView imageView0, ImageView imageView1, ImageView imageView2) {
        super(object0, view0, v);
        this.keBtnAlign = imageView0;
        this.keBtnDelete = imageView1;
        this.keBtnEditPoll = imageView2;
    }

    public static KeToolbarPollMenuBinding bind(View view0) {
        return KeToolbarPollMenuBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarPollMenuBinding bind(View view0, Object object0) {
        return (KeToolbarPollMenuBinding)W.bind(object0, view0, layout.ke_toolbar_poll_menu);
    }

    public SimpleAlignMenuClickListener getAlignMenuClickListener() {
        return this.mAlignMenuClickListener;
    }

    public Alignment getAlignment() {
        return this.mAlignment;
    }

    public CodeMenuClickListener getCodeMenuListener() {
        return this.mCodeMenuListener;
    }

    public boolean getDisplayMenu() {
        return this.mDisplayMenu;
    }

    public static KeToolbarPollMenuBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarPollMenuBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarPollMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarPollMenuBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarPollMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarPollMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_poll_menu, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarPollMenuBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarPollMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_poll_menu, null, false, object0);
    }

    public abstract void setAlignMenuClickListener(SimpleAlignMenuClickListener arg1);

    public abstract void setAlignment(Alignment arg1);

    public abstract void setCodeMenuListener(CodeMenuClickListener arg1);

    public abstract void setDisplayMenu(boolean arg1);
}

