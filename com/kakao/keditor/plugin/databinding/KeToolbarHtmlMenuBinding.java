package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.html.HtmlItem;
import com.kakao.keditor.plugin.itemspec.menulistener.CodeMenuClickListener;

public abstract class KeToolbarHtmlMenuBinding extends W {
    public final ImageView keBtnDelete;
    public final ImageView keBtnEditCodeBlock;
    protected CodeMenuClickListener mCodeMenuListener;
    protected boolean mDisplayMenu;
    protected HtmlItem mHtml;

    public KeToolbarHtmlMenuBinding(Object object0, View view0, int v, ImageView imageView0, ImageView imageView1) {
        super(object0, view0, v);
        this.keBtnDelete = imageView0;
        this.keBtnEditCodeBlock = imageView1;
    }

    public static KeToolbarHtmlMenuBinding bind(View view0) {
        return KeToolbarHtmlMenuBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarHtmlMenuBinding bind(View view0, Object object0) {
        return (KeToolbarHtmlMenuBinding)W.bind(object0, view0, layout.ke_toolbar_html_menu);
    }

    public CodeMenuClickListener getCodeMenuListener() {
        return this.mCodeMenuListener;
    }

    public boolean getDisplayMenu() {
        return this.mDisplayMenu;
    }

    public HtmlItem getHtml() {
        return this.mHtml;
    }

    public static KeToolbarHtmlMenuBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarHtmlMenuBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarHtmlMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarHtmlMenuBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarHtmlMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarHtmlMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_html_menu, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarHtmlMenuBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarHtmlMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_html_menu, null, false, object0);
    }

    public abstract void setCodeMenuListener(CodeMenuClickListener arg1);

    public abstract void setDisplayMenu(boolean arg1);

    public abstract void setHtml(HtmlItem arg1);
}

