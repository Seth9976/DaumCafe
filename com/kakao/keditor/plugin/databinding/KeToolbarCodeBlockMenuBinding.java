package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.codeblock.CodeBlockItem;
import com.kakao.keditor.plugin.itemspec.menulistener.CodeMenuClickListener;

public abstract class KeToolbarCodeBlockMenuBinding extends W {
    public final ImageView keBtnDelete;
    public final ImageView keBtnEditCodeBlock;
    protected CodeBlockItem mCodeBlock;
    protected CodeMenuClickListener mCodeMenuListener;
    protected boolean mDisplayMenu;

    public KeToolbarCodeBlockMenuBinding(Object object0, View view0, int v, ImageView imageView0, ImageView imageView1) {
        super(object0, view0, v);
        this.keBtnDelete = imageView0;
        this.keBtnEditCodeBlock = imageView1;
    }

    public static KeToolbarCodeBlockMenuBinding bind(View view0) {
        return KeToolbarCodeBlockMenuBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarCodeBlockMenuBinding bind(View view0, Object object0) {
        return (KeToolbarCodeBlockMenuBinding)W.bind(object0, view0, layout.ke_toolbar_code_block_menu);
    }

    public CodeBlockItem getCodeBlock() {
        return this.mCodeBlock;
    }

    public CodeMenuClickListener getCodeMenuListener() {
        return this.mCodeMenuListener;
    }

    public boolean getDisplayMenu() {
        return this.mDisplayMenu;
    }

    public static KeToolbarCodeBlockMenuBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarCodeBlockMenuBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarCodeBlockMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarCodeBlockMenuBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarCodeBlockMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarCodeBlockMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_code_block_menu, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarCodeBlockMenuBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarCodeBlockMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_code_block_menu, null, false, object0);
    }

    public abstract void setCodeBlock(CodeBlockItem arg1);

    public abstract void setCodeMenuListener(CodeMenuClickListener arg1);

    public abstract void setDisplayMenu(boolean arg1);
}

