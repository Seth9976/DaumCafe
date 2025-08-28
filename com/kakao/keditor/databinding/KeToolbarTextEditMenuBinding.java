package com.kakao.keditor.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import androidx.databinding.W;
import com.kakao.keditor.R.layout;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.text.CharacterSize;
import com.kakao.keditor.plugin.attrs.text.ColorType;
import com.kakao.keditor.plugin.attrs.text.FontStyle;
import com.kakao.keditor.plugin.attrs.text.ParagraphStyle;
import com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener;
import com.kakao.keditor.toolbar.category.OverlayCategory;
import com.kakao.keditor.toolbar.category.ToolbarCategory;
import com.kakao.keditor.toolbar.toolbaroverlay.text.TextBackgroundColorMenuBtnView;
import com.kakao.keditor.toolbar.toolbaroverlay.text.TextColorMenuBtnView;

public abstract class KeToolbarTextEditMenuBinding extends W {
    public final ImageView keBtnBack;
    public final ImageView keBtnBold;
    public final ImageView keBtnCharacterSize;
    public final TextBackgroundColorMenuBtnView keBtnColorBackground;
    public final TextColorMenuBtnView keBtnColorText;
    public final ImageView keBtnFont;
    public final ImageView keBtnItalic;
    public final ImageView keBtnLink;
    public final ImageView keBtnList;
    public final ImageView keBtnQuote;
    public final HorizontalScrollView keBtnScrollArea;
    public final ImageView keBtnSort;
    public final ImageView keBtnStrike;
    public final ImageView keBtnType;
    public final ImageView keBtnUnderline;
    protected ToolbarCategory mActiveCategory;
    protected OverlayCategory mActiveOverlayCategory;
    protected Alignment mAlignment;
    protected boolean mDisplayMenu;
    protected FontStyle mFontStyle;
    protected boolean mHasBlockQuoteItemSpec;
    protected boolean mHasTextListItemSpec;
    protected boolean mIsActiveBold;
    protected boolean mIsActiveItalic;
    protected boolean mIsActiveLink;
    protected boolean mIsActiveStrike;
    protected boolean mIsActiveUnderLine;
    protected boolean mIsTextSizeParagraphMode;
    protected ParagraphStyle mParagraphStyle;
    protected ColorType mTextBackgroundColor;
    protected ColorType mTextColor;
    protected TextMenuClickListener mTextMenuListener;
    protected CharacterSize mTextSize;

    public KeToolbarTextEditMenuBinding(Object object0, View view0, int v, ImageView imageView0, ImageView imageView1, ImageView imageView2, TextBackgroundColorMenuBtnView textBackgroundColorMenuBtnView0, TextColorMenuBtnView textColorMenuBtnView0, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, HorizontalScrollView horizontalScrollView0, ImageView imageView8, ImageView imageView9, ImageView imageView10, ImageView imageView11) {
        super(object0, view0, v);
        this.keBtnBack = imageView0;
        this.keBtnBold = imageView1;
        this.keBtnCharacterSize = imageView2;
        this.keBtnColorBackground = textBackgroundColorMenuBtnView0;
        this.keBtnColorText = textColorMenuBtnView0;
        this.keBtnFont = imageView3;
        this.keBtnItalic = imageView4;
        this.keBtnLink = imageView5;
        this.keBtnList = imageView6;
        this.keBtnQuote = imageView7;
        this.keBtnScrollArea = horizontalScrollView0;
        this.keBtnSort = imageView8;
        this.keBtnStrike = imageView9;
        this.keBtnType = imageView10;
        this.keBtnUnderline = imageView11;
    }

    public static KeToolbarTextEditMenuBinding bind(View view0) {
        return KeToolbarTextEditMenuBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarTextEditMenuBinding bind(View view0, Object object0) {
        return (KeToolbarTextEditMenuBinding)W.bind(object0, view0, layout.ke_toolbar_text_edit_menu);
    }

    public ToolbarCategory getActiveCategory() {
        return this.mActiveCategory;
    }

    public OverlayCategory getActiveOverlayCategory() {
        return this.mActiveOverlayCategory;
    }

    public Alignment getAlignment() {
        return this.mAlignment;
    }

    public boolean getDisplayMenu() {
        return this.mDisplayMenu;
    }

    public FontStyle getFontStyle() {
        return this.mFontStyle;
    }

    public boolean getHasBlockQuoteItemSpec() {
        return this.mHasBlockQuoteItemSpec;
    }

    public boolean getHasTextListItemSpec() {
        return this.mHasTextListItemSpec;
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

    public boolean getIsTextSizeParagraphMode() {
        return this.mIsTextSizeParagraphMode;
    }

    public ParagraphStyle getParagraphStyle() {
        return this.mParagraphStyle;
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

    public CharacterSize getTextSize() {
        return this.mTextSize;
    }

    public static KeToolbarTextEditMenuBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarTextEditMenuBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarTextEditMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarTextEditMenuBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarTextEditMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarTextEditMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_text_edit_menu, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarTextEditMenuBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarTextEditMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_text_edit_menu, null, false, object0);
    }

    public abstract void setActiveCategory(ToolbarCategory arg1);

    public abstract void setActiveOverlayCategory(OverlayCategory arg1);

    public abstract void setAlignment(Alignment arg1);

    public abstract void setDisplayMenu(boolean arg1);

    public abstract void setFontStyle(FontStyle arg1);

    public abstract void setHasBlockQuoteItemSpec(boolean arg1);

    public abstract void setHasTextListItemSpec(boolean arg1);

    public abstract void setIsActiveBold(boolean arg1);

    public abstract void setIsActiveItalic(boolean arg1);

    public abstract void setIsActiveLink(boolean arg1);

    public abstract void setIsActiveStrike(boolean arg1);

    public abstract void setIsActiveUnderLine(boolean arg1);

    public abstract void setIsTextSizeParagraphMode(boolean arg1);

    public abstract void setParagraphStyle(ParagraphStyle arg1);

    public abstract void setTextBackgroundColor(ColorType arg1);

    public abstract void setTextColor(ColorType arg1);

    public abstract void setTextMenuListener(TextMenuClickListener arg1);

    public abstract void setTextSize(CharacterSize arg1);
}

