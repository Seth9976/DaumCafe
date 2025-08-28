package com.kakao.keditor;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.W;
import androidx.databinding.g;
import androidx.databinding.h;
import com.kakao.keditor.databinding.KeDialogAlertBindingImpl;
import com.kakao.keditor.databinding.KeItemParagraphBindingImpl;
import com.kakao.keditor.databinding.KeItemUnsupportedBindingImpl;
import com.kakao.keditor.databinding.KeToolbarColorItemBindingImpl;
import com.kakao.keditor.databinding.KeToolbarLayoutBindingImpl;
import com.kakao.keditor.databinding.KeToolbarOverlayBindingImpl;
import com.kakao.keditor.databinding.KeToolbarOverlayItemBindingImpl;
import com.kakao.keditor.databinding.KeToolbarSelectableItemBindingImpl;
import com.kakao.keditor.databinding.KeToolbarSimpleDeletionMenuBindingImpl;
import com.kakao.keditor.databinding.KeToolbarTextEditMenuBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends g {
    static class InnerBrLookup {
        static final SparseArray sKeys;

        static {
            SparseArray sparseArray0 = new SparseArray(30);
            InnerBrLookup.sKeys = sparseArray0;
            sparseArray0.put(0, "_all");
            sparseArray0.put(1, "activeCategory");
            sparseArray0.put(2, "activeOverlayCategory");
            sparseArray0.put(3, "alignment");
            sparseArray0.put(4, "deleteListener");
            sparseArray0.put(5, "displayMenu");
            sparseArray0.put(6, "extraButtonContentDescriptionSrc");
            sparseArray0.put(7, "extraButtonSrc");
            sparseArray0.put(8, "fontStyle");
            sparseArray0.put(9, "hasBlockQuoteItemSpec");
            sparseArray0.put(10, "hasFocus");
            sparseArray0.put(11, "hasTextListItemSpec");
            sparseArray0.put(12, "isActiveBold");
            sparseArray0.put(13, "isActiveItalic");
            sparseArray0.put(14, "isActiveLink");
            sparseArray0.put(15, "isActiveStrike");
            sparseArray0.put(16, "isActiveUnderLine");
            sparseArray0.put(17, "isCancelable");
            sparseArray0.put(18, "isEnableExtra");
            sparseArray0.put(19, "isSelected");
            sparseArray0.put(20, "isTextSizeParagraphMode");
            sparseArray0.put(21, "isTitleOnly");
            sparseArray0.put(22, "item");
            sparseArray0.put(23, "listener");
            sparseArray0.put(24, "paragraphStyle");
            sparseArray0.put(25, "textBackgroundColor");
            sparseArray0.put(26, "textColor");
            sparseArray0.put(27, "textMenuListener");
            sparseArray0.put(28, "textSize");
            sparseArray0.put(29, "unSupportedItem");
        }

        private InnerBrLookup() {
            super();
        }
    }

    static class InnerLayoutIdLookup {
        static final HashMap sKeys;

        static {
            HashMap hashMap0 = new HashMap(10);
            InnerLayoutIdLookup.sKeys = hashMap0;
            hashMap0.put("layout/ke_dialog_alert_0", layout.ke_dialog_alert);
            hashMap0.put("layout/ke_item_paragraph_0", layout.ke_item_paragraph);
            hashMap0.put("layout/ke_item_unsupported_0", layout.ke_item_unsupported);
            hashMap0.put("layout/ke_toolbar_color_item_0", layout.ke_toolbar_color_item);
            hashMap0.put("layout/ke_toolbar_layout_0", layout.ke_toolbar_layout);
            hashMap0.put("layout/ke_toolbar_overlay_0", layout.ke_toolbar_overlay);
            hashMap0.put("layout/ke_toolbar_overlay_item_0", layout.ke_toolbar_overlay_item);
            hashMap0.put("layout/ke_toolbar_selectable_item_0", layout.ke_toolbar_selectable_item);
            hashMap0.put("layout/ke_toolbar_simple_deletion_menu_0", layout.ke_toolbar_simple_deletion_menu);
            hashMap0.put("layout/ke_toolbar_text_edit_menu_0", layout.ke_toolbar_text_edit_menu);
        }

        private InnerLayoutIdLookup() {
            super();
        }
    }

    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = null;
    private static final int LAYOUT_KEDIALOGALERT = 1;
    private static final int LAYOUT_KEITEMPARAGRAPH = 2;
    private static final int LAYOUT_KEITEMUNSUPPORTED = 3;
    private static final int LAYOUT_KETOOLBARCOLORITEM = 4;
    private static final int LAYOUT_KETOOLBARLAYOUT = 5;
    private static final int LAYOUT_KETOOLBAROVERLAY = 6;
    private static final int LAYOUT_KETOOLBAROVERLAYITEM = 7;
    private static final int LAYOUT_KETOOLBARSELECTABLEITEM = 8;
    private static final int LAYOUT_KETOOLBARSIMPLEDELETIONMENU = 9;
    private static final int LAYOUT_KETOOLBARTEXTEDITMENU = 10;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray(10);
        DataBinderMapperImpl.INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray0;
        sparseIntArray0.put(layout.ke_dialog_alert, 1);
        sparseIntArray0.put(layout.ke_item_paragraph, 2);
        sparseIntArray0.put(layout.ke_item_unsupported, 3);
        sparseIntArray0.put(layout.ke_toolbar_color_item, 4);
        sparseIntArray0.put(layout.ke_toolbar_layout, 5);
        sparseIntArray0.put(layout.ke_toolbar_overlay, 6);
        sparseIntArray0.put(layout.ke_toolbar_overlay_item, 7);
        sparseIntArray0.put(layout.ke_toolbar_selectable_item, 8);
        sparseIntArray0.put(layout.ke_toolbar_simple_deletion_menu, 9);
        sparseIntArray0.put(layout.ke_toolbar_text_edit_menu, 10);
    }

    public DataBinderMapperImpl() {
        super();
    }

    @Override  // androidx.databinding.g
    public List collectDependencies() {
        List list0 = new ArrayList(1);
        ((ArrayList)list0).add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return list0;
    }

    @Override  // androidx.databinding.g
    public String convertBrIdToString(int v) {
        return (String)InnerBrLookup.sKeys.get(v);
    }

    @Override  // androidx.databinding.g
    public W getDataBinder(h h0, View view0, int v) {
        int v1 = DataBinderMapperImpl.INTERNAL_LAYOUT_ID_LOOKUP.get(v);
        if(v1 > 0) {
            Object object0 = view0.getTag();
            if(object0 != null) {
                switch(v1) {
                    case 1: {
                        if(!"layout/ke_dialog_alert_0".equals(object0)) {
                            throw new IllegalArgumentException("The tag for ke_dialog_alert is invalid. Received: " + object0);
                        }
                        return new KeDialogAlertBindingImpl(h0, view0);
                    }
                    case 2: {
                        if(!"layout/ke_item_paragraph_0".equals(object0)) {
                            throw new IllegalArgumentException("The tag for ke_item_paragraph is invalid. Received: " + object0);
                        }
                        return new KeItemParagraphBindingImpl(h0, view0);
                    }
                    case 3: {
                        if(!"layout/ke_item_unsupported_0".equals(object0)) {
                            throw new IllegalArgumentException("The tag for ke_item_unsupported is invalid. Received: " + object0);
                        }
                        return new KeItemUnsupportedBindingImpl(h0, view0);
                    }
                    case 4: {
                        if(!"layout/ke_toolbar_color_item_0".equals(object0)) {
                            throw new IllegalArgumentException("The tag for ke_toolbar_color_item is invalid. Received: " + object0);
                        }
                        return new KeToolbarColorItemBindingImpl(h0, view0);
                    }
                    case 5: {
                        if(!"layout/ke_toolbar_layout_0".equals(object0)) {
                            throw new IllegalArgumentException("The tag for ke_toolbar_layout is invalid. Received: " + object0);
                        }
                        return new KeToolbarLayoutBindingImpl(h0, view0);
                    }
                    case 6: {
                        if(!"layout/ke_toolbar_overlay_0".equals(object0)) {
                            throw new IllegalArgumentException("The tag for ke_toolbar_overlay is invalid. Received: " + object0);
                        }
                        return new KeToolbarOverlayBindingImpl(h0, view0);
                    }
                    case 7: {
                        if(!"layout/ke_toolbar_overlay_item_0".equals(object0)) {
                            throw new IllegalArgumentException("The tag for ke_toolbar_overlay_item is invalid. Received: " + object0);
                        }
                        return new KeToolbarOverlayItemBindingImpl(h0, view0);
                    }
                    case 8: {
                        if(!"layout/ke_toolbar_selectable_item_0".equals(object0)) {
                            throw new IllegalArgumentException("The tag for ke_toolbar_selectable_item is invalid. Received: " + object0);
                        }
                        return new KeToolbarSelectableItemBindingImpl(h0, view0);
                    }
                    case 9: {
                        if(!"layout/ke_toolbar_simple_deletion_menu_0".equals(object0)) {
                            throw new IllegalArgumentException("The tag for ke_toolbar_simple_deletion_menu is invalid. Received: " + object0);
                        }
                        return new KeToolbarSimpleDeletionMenuBindingImpl(h0, view0);
                    }
                    case 10: {
                        if(!"layout/ke_toolbar_text_edit_menu_0".equals(object0)) {
                            throw new IllegalArgumentException("The tag for ke_toolbar_text_edit_menu is invalid. Received: " + object0);
                        }
                        return new KeToolbarTextEditMenuBindingImpl(h0, view0);
                    }
                    default: {
                        return null;
                    }
                }
            }
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override  // androidx.databinding.g
    public W getDataBinder(h h0, View[] arr_view, int v) {
        if(arr_view != null && arr_view.length != 0 && DataBinderMapperImpl.INTERNAL_LAYOUT_ID_LOOKUP.get(v) > 0 && arr_view[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override  // androidx.databinding.g
    public int getLayoutId(String s) {
        if(s == null) {
            return 0;
        }
        Integer integer0 = (Integer)InnerLayoutIdLookup.sKeys.get(s);
        return integer0 == null ? 0 : ((int)integer0);
    }
}

