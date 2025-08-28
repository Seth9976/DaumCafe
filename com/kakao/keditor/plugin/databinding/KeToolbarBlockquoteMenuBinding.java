package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.attrs.text.ColorType;
import com.kakao.keditor.plugin.attrs.text.FontStyle;
import com.kakao.keditor.plugin.itemspec.blockquote.BlockQuoteItem;
import com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener;
import com.kakao.keditor.toolbar.category.OverlayCategory;
import com.kakao.keditor.toolbar.category.ToolbarCategory;
import com.kakao.keditor.toolbar.toolbaroverlay.text.TextBackgroundColorMenuBtnView;
import com.kakao.keditor.toolbar.toolbaroverlay.text.TextColorMenuBtnView;

public abstract class KeToolbarBlockquoteMenuBinding extends W {
    public final TextBackgroundColorMenuBtnView keBtnColorBackground;
    public final TextColorMenuBtnView keBtnColorText;
    public final ImageView keBtnFont;
    public final ImageView keBtnItalic;
    public final ImageView keBtnLink;
    public final ImageView keBtnListDecimal;
    public final ImageView keBtnListDisk;
    public final ImageView keBtnListSquare;
    public final ImageView keBtnStrike;
    public final ImageView keBtnUnderline;
    protected ToolbarCategory mActiveCategory;
    protected OverlayCategory mActiveOverlayCategory;
    protected BlockQuoteItem mBlockquote;
    protected boolean mDisplayMenu;
    protected FontStyle mFontStyle;
    protected boolean mIsActiveBold;
    protected boolean mIsActiveItalic;
    protected boolean mIsActiveLink;
    protected boolean mIsActiveStrike;
    protected boolean mIsActiveUnderLine;
    protected ColorType mTextBackgroundColor;
    protected ColorType mTextColor;
    protected TextMenuClickListener mTextMenuListener;

    public KeToolbarBlockquoteMenuBinding(Object object0, View view0, int v, TextBackgroundColorMenuBtnView textBackgroundColorMenuBtnView0, TextColorMenuBtnView textColorMenuBtnView0, ImageView imageView0, ImageView imageView1, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7) {
        super(object0, view0, v);
        this.keBtnColorBackground = textBackgroundColorMenuBtnView0;
        this.keBtnColorText = textColorMenuBtnView0;
        this.keBtnFont = imageView0;
        this.keBtnItalic = imageView1;
        this.keBtnLink = imageView2;
        this.keBtnListDecimal = imageView3;
        this.keBtnListDisk = imageView4;
        this.keBtnListSquare = imageView5;
        this.keBtnStrike = imageView6;
        this.keBtnUnderline = imageView7;
    }

    public static KeToolbarBlockquoteMenuBinding bind(View view0) {
        return KeToolbarBlockquoteMenuBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarBlockquoteMenuBinding bind(View view0, Object object0) {
        return (KeToolbarBlockquoteMenuBinding)W.bind(object0, view0, layout.ke_toolbar_blockquote_menu);
    }

    public ToolbarCategory getActiveCategory() {
        return this.mActiveCategory;
    }

    public OverlayCategory getActiveOverlayCategory() {
        return this.mActiveOverlayCategory;
    }

    public BlockQuoteItem getBlockquote() {
        return this.mBlockquote;
    }

    public boolean getDisplayMenu() {
        return this.mDisplayMenu;
    }

    public FontStyle getFontStyle() {
        return this.mFontStyle;
    }

    public boolean getIsActiveBold() {
        return this.mIsActiveBold;
    }

    public boolean getIsActiveItalic() {
        return this.mIsActiveItalic;
    }

    public boolean getIsActiveLink() {
        return this.mIsActiveLink;
    }

    public boolean getIsActiveStrike() {
        return this.mIsActiveStrike;
    }

    public boolean getIsActiveUnderLine() {
        return this.mIsActiveUnderLine;
    }

    public ColorType getTextBackgroundColor() {
        return this.mTextBackgroundColor;
    }

    public ColorType getTextColor() {
        return this.mTextColor;
    }

    public TextMenuClickListener getTextMenuListener() {
        return this.mTextMenuListener;
    }

    public static KeToolbarBlockquoteMenuBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarBlockquoteMenuBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarBlockquoteMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarBlockquoteMenuBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarBlockquoteMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarBlockquoteMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_blockquote_menu, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarBlockquoteMenuBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarBlockquoteMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_blockquote_menu, null, false, object0);
    }

    public abstract void setActiveCategory(ToolbarCategory arg1);

    public abstract void setActiveOverlayCategory(OverlayCategory arg1);

    public abstract void setBlockquote(BlockQuoteItem arg1);

    public abstract void setDisplayMenu(boolean arg1);

    public abstract void setFontStyle(FontStyle arg1);

    public abstract void setIsActiveBold(boolean arg1);

    public abstract void setIsActiveItalic(boolean arg1);

    public abstract void setIsActiveLink(boolean arg1);

    public abstract void setIsActiveStrike(boolean arg1);

    public abstract void setIsActiveUnderLine(boolean arg1);

    public abstract void setTextBackgroundColor(ColorType arg1);

    public abstract void setTextColor(ColorType arg1);

    public abstract void setTextMenuListener(TextMenuClickListener arg1);
}

