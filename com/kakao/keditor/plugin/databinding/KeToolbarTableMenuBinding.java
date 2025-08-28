package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.text.ColorType;
import com.kakao.keditor.plugin.attrs.text.FontStyle;
import com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener;
import com.kakao.keditor.plugin.itemspec.table.TableCellItem;
import com.kakao.keditor.plugin.itemspec.table.TableItem;
import com.kakao.keditor.toolbar.category.OverlayCategory;
import com.kakao.keditor.toolbar.toolbaroverlay.text.TextBackgroundColorMenuBtnView;
import com.kakao.keditor.toolbar.toolbaroverlay.text.TextColorMenuBtnView;

public abstract class KeToolbarTableMenuBinding extends W {
    public final TextBackgroundColorMenuBtnView keBtnColorBackground;
    public final TextColorMenuBtnView keBtnColorText;
    public final ImageView keBtnDelete;
    public final LinearLayout keBtnFont;
    public final ImageView keBtnItalic;
    public final ImageView keBtnLink;
    public final ImageView keBtnSort;
    public final ImageView keBtnStrike;
    public final ImageView keBtnTableStyle;
    public final ImageView keBtnUnderline;
    protected OverlayCategory mActiveOverlayCategory;
    protected Alignment mAlignment;
    protected TableCellItem mCell;
    protected boolean mDisplayMenu;
    protected FontStyle mFontStyle;
    protected boolean mIsActiveBold;
    protected boolean mIsActiveItalic;
    protected boolean mIsActiveLink;
    protected boolean mIsActiveStrike;
    protected boolean mIsActiveUnderLine;
    protected TableItem mTableItem;
    protected ColorType mTextBackgroundColor;
    protected ColorType mTextColor;
    protected TextMenuClickListener mTextMenuListener;

    public KeToolbarTableMenuBinding(Object object0, View view0, int v, TextBackgroundColorMenuBtnView textBackgroundColorMenuBtnView0, TextColorMenuBtnView textColorMenuBtnView0, ImageView imageView0, LinearLayout linearLayout0, ImageView imageView1, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6) {
        super(object0, view0, v);
        this.keBtnColorBackground = textBackgroundColorMenuBtnView0;
        this.keBtnColorText = textColorMenuBtnView0;
        this.keBtnDelete = imageView0;
        this.keBtnFont = linearLayout0;
        this.keBtnItalic = imageView1;
        this.keBtnLink = imageView2;
        this.keBtnSort = imageView3;
        this.keBtnStrike = imageView4;
        this.keBtnTableStyle = imageView5;
        this.keBtnUnderline = imageView6;
    }

    public static KeToolbarTableMenuBinding bind(View view0) {
        return KeToolbarTableMenuBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarTableMenuBinding bind(View view0, Object object0) {
        return (KeToolbarTableMenuBinding)W.bind(object0, view0, layout.ke_toolbar_table_menu);
    }

    public OverlayCategory getActiveOverlayCategory() {
        return this.mActiveOverlayCategory;
    }

    public Alignment getAlignment() {
        return this.mAlignment;
    }

    public TableCellItem getCell() {
        return this.mCell;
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

    public TableItem getTableItem() {
        return this.mTableItem;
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

    public static KeToolbarTableMenuBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarTableMenuBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarTableMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarTableMenuBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarTableMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarTableMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_table_menu, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarTableMenuBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarTableMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_table_menu, null, false, object0);
    }

    public abstract void setActiveOverlayCategory(OverlayCategory arg1);

    public abstract void setAlignment(Alignment arg1);

    public abstract void setCell(TableCellItem arg1);

    public abstract void setDisplayMenu(boolean arg1);

    public abstract void setFontStyle(FontStyle arg1);

    public abstract void setIsActiveBold(boolean arg1);

    public abstract void setIsActiveItalic(boolean arg1);

    public abstract void setIsActiveLink(boolean arg1);

    public abstract void setIsActiveStrike(boolean arg1);

    public abstract void setIsActiveUnderLine(boolean arg1);

    public abstract void setTableItem(TableItem arg1);

    public abstract void setTextBackgroundColor(ColorType arg1);

    public abstract void setTextColor(ColorType arg1);

    public abstract void setTextMenuListener(TextMenuClickListener arg1);
}

