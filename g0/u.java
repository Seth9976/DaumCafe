package G0;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;
import android.view.accessibility.AccessibilityNodeInfo.CollectionInfo;
import android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo;
import android.view.accessibility.AccessibilityNodeInfo.ExtraRenderingInfo;
import android.view.accessibility.AccessibilityNodeInfo.RangeInfo;
import android.view.accessibility.AccessibilityNodeInfo.TouchDelegateInfo;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class u {
    public static final int ACTION_ACCESSIBILITY_FOCUS = 0x40;
    public static final String ACTION_ARGUMENT_COLUMN_INT = "android.view.accessibility.action.ARGUMENT_COLUMN_INT";
    public static final String ACTION_ARGUMENT_DIRECTION_INT = "androidx.core.view.accessibility.action.ARGUMENT_DIRECTION_INT";
    public static final String ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN";
    public static final String ACTION_ARGUMENT_HTML_ELEMENT_STRING = "ACTION_ARGUMENT_HTML_ELEMENT_STRING";
    public static final String ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT";
    public static final String ACTION_ARGUMENT_MOVE_WINDOW_X = "ACTION_ARGUMENT_MOVE_WINDOW_X";
    public static final String ACTION_ARGUMENT_MOVE_WINDOW_Y = "ACTION_ARGUMENT_MOVE_WINDOW_Y";
    @SuppressLint({"ActionValue"})
    public static final String ACTION_ARGUMENT_PRESS_AND_HOLD_DURATION_MILLIS_INT = "android.view.accessibility.action.ARGUMENT_PRESS_AND_HOLD_DURATION_MILLIS_INT";
    public static final String ACTION_ARGUMENT_PROGRESS_VALUE = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE";
    public static final String ACTION_ARGUMENT_ROW_INT = "android.view.accessibility.action.ARGUMENT_ROW_INT";
    public static final String ACTION_ARGUMENT_SCROLL_AMOUNT_FLOAT = "androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT";
    public static final String ACTION_ARGUMENT_SELECTION_END_INT = "ACTION_ARGUMENT_SELECTION_END_INT";
    public static final String ACTION_ARGUMENT_SELECTION_START_INT = "ACTION_ARGUMENT_SELECTION_START_INT";
    public static final String ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE";
    public static final int ACTION_CLEAR_ACCESSIBILITY_FOCUS = 0x80;
    public static final int ACTION_CLEAR_FOCUS = 2;
    public static final int ACTION_CLEAR_SELECTION = 8;
    public static final int ACTION_CLICK = 16;
    public static final int ACTION_COLLAPSE = 0x80000;
    public static final int ACTION_COPY = 0x4000;
    public static final int ACTION_CUT = 0x10000;
    public static final int ACTION_DISMISS = 0x100000;
    public static final int ACTION_EXPAND = 0x40000;
    public static final int ACTION_FOCUS = 1;
    public static final int ACTION_LONG_CLICK = 0x20;
    public static final int ACTION_NEXT_AT_MOVEMENT_GRANULARITY = 0x100;
    public static final int ACTION_NEXT_HTML_ELEMENT = 0x400;
    public static final int ACTION_PASTE = 0x8000;
    public static final int ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY = 0x200;
    public static final int ACTION_PREVIOUS_HTML_ELEMENT = 0x800;
    public static final int ACTION_SCROLL_BACKWARD = 0x2000;
    public static final int ACTION_SCROLL_FORWARD = 0x1000;
    public static final int ACTION_SELECT = 4;
    public static final int ACTION_SET_SELECTION = 0x20000;
    public static final int ACTION_SET_TEXT = 0x200000;
    public static final String EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH = "android.core.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH";
    public static final int EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH = 20000;
    public static final String EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX = "android.core.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX";
    public static final String EXTRA_DATA_TEXT_CHARACTER_LOCATION_KEY = "android.core.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY";
    public static final int FLAG_PREFETCH_ANCESTORS = 1;
    public static final int FLAG_PREFETCH_DESCENDANTS_BREADTH_FIRST = 16;
    public static final int FLAG_PREFETCH_DESCENDANTS_DEPTH_FIRST = 8;
    public static final int FLAG_PREFETCH_DESCENDANTS_HYBRID = 4;
    public static final int FLAG_PREFETCH_SIBLINGS = 2;
    public static final int FLAG_PREFETCH_UNINTERRUPTIBLE = 0x20;
    public static final int FOCUS_ACCESSIBILITY = 2;
    public static final int FOCUS_INPUT = 1;
    @SuppressLint({"MinMaxConstant"})
    public static final int MAX_NUMBER_OF_PREFETCHED_NODES = 50;
    public static final int MOVEMENT_GRANULARITY_CHARACTER = 1;
    public static final int MOVEMENT_GRANULARITY_LINE = 4;
    public static final int MOVEMENT_GRANULARITY_PAGE = 16;
    public static final int MOVEMENT_GRANULARITY_PARAGRAPH = 8;
    public static final int MOVEMENT_GRANULARITY_WORD = 2;
    public final AccessibilityNodeInfo a;
    public int b;
    public int mParentVirtualDescendantId;

    public u(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super();
        this.mParentVirtualDescendantId = -1;
        this.b = -1;
        this.a = accessibilityNodeInfo0;
    }

    @Deprecated
    public u(Object object0) {
        super();
        this.mParentVirtualDescendantId = -1;
        this.b = -1;
        this.a = (AccessibilityNodeInfo)object0;
    }

    public final ArrayList a(String s) {
        AccessibilityNodeInfo accessibilityNodeInfo0 = this.a;
        ArrayList arrayList0 = accessibilityNodeInfo0.getExtras().getIntegerArrayList(s);
        if(arrayList0 == null) {
            arrayList0 = new ArrayList();
            accessibilityNodeInfo0.getExtras().putIntegerArrayList(s, arrayList0);
        }
        return arrayList0;
    }

    public void addAction(int v) {
        this.a.addAction(v);
    }

    public void addAction(m m0) {
        this.a.addAction(((AccessibilityNodeInfo.AccessibilityAction)m0.a));
    }

    public void addChild(View view0) {
        this.a.addChild(view0);
    }

    public void addChild(View view0, int v) {
        this.a.addChild(view0, v);
    }

    public void addSpansToExtras(CharSequence charSequence0, View view0) {
    }

    public static String b(int v) {
        switch(v) {
            case 1: {
                return "ACTION_FOCUS";
            }
            case 2: {
                return "ACTION_CLEAR_FOCUS";
            }
            case 4: {
                return "ACTION_SELECT";
            }
            case 8: {
                return "ACTION_CLEAR_SELECTION";
            }
            case 16: {
                return "ACTION_CLICK";
            }
            case 0x20: {
                return "ACTION_LONG_CLICK";
            }
            case 0x40: {
                return "ACTION_ACCESSIBILITY_FOCUS";
            }
            case 0x80: {
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            }
            case 0x100: {
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            }
            case 0x200: {
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            }
            case 0x400: {
                return "ACTION_NEXT_HTML_ELEMENT";
            }
            case 0x800: {
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            }
            case 0x1000: {
                return "ACTION_SCROLL_FORWARD";
            }
            case 0x2000: {
                return "ACTION_SCROLL_BACKWARD";
            }
            case 0x4000: {
                return "ACTION_COPY";
            }
            case 0x8000: {
                return "ACTION_PASTE";
            }
            case 0x10000: {
                return "ACTION_CUT";
            }
            case 0x20000: {
                return "ACTION_SET_SELECTION";
            }
            case 0x40000: {
                return "ACTION_EXPAND";
            }
            case 0x80000: {
                return "ACTION_COLLAPSE";
            }
            case 0x200000: {
                return "ACTION_SET_TEXT";
            }
            case 0x1020036: {
                return "ACTION_SHOW_ON_SCREEN";
            }
            case 0x1020037: {
                return "ACTION_SCROLL_TO_POSITION";
            }
            case 0x1020038: {
                return "ACTION_SCROLL_UP";
            }
            case 0x1020039: {
                return "ACTION_SCROLL_LEFT";
            }
            case 0x102003A: {
                return "ACTION_SCROLL_DOWN";
            }
            case 0x102003B: {
                return "ACTION_SCROLL_RIGHT";
            }
            case 0x102003C: {
                return "ACTION_CONTEXT_CLICK";
            }
            case 0x102003D: {
                return "ACTION_SET_PROGRESS";
            }
            case 0x1020042: {
                return "ACTION_MOVE_WINDOW";
            }
            case 0x1020044: {
                return "ACTION_SHOW_TOOLTIP";
            }
            case 0x1020045: {
                return "ACTION_HIDE_TOOLTIP";
            }
            case 0x1020046: {
                return "ACTION_PAGE_UP";
            }
            case 0x1020047: {
                return "ACTION_PAGE_DOWN";
            }
            case 0x1020048: {
                return "ACTION_PAGE_LEFT";
            }
            case 0x1020049: {
                return "ACTION_PAGE_RIGHT";
            }
            case 0x102004A: {
                return "ACTION_PRESS_AND_HOLD";
            }
            case 0x1020054: {
                return "ACTION_IME_ENTER";
            }
            case 0x1020055: {
                return "ACTION_DRAG_START";
            }
            case 0x1020056: {
                return "ACTION_DRAG_DROP";
            }
            case 0x1020057: {
                return "ACTION_DRAG_CANCEL";
            }
            case 0x102005E: {
                return "ACTION_SCROLL_IN_DIRECTION";
            }
            default: {
                return "ACTION_UNKNOWN";
            }
        }
    }

    public final boolean c(int v) {
        Bundle bundle0 = this.getExtras();
        return bundle0 == null ? false : (bundle0.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & v) == v;
    }

    public boolean canOpenPopup() {
        return this.a.canOpenPopup();
    }

    public final void d(int v, boolean z) {
        Bundle bundle0 = this.getExtras();
        if(bundle0 != null) {
            int v1 = bundle0.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & ~v;
            if(!z) {
                v = 0;
            }
            bundle0.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", v | v1);
        }
    }

    public static u e(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0 == null ? null : new u(accessibilityNodeInfo0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof u)) {
            return false;
        }
        AccessibilityNodeInfo accessibilityNodeInfo0 = ((u)object0).a;
        AccessibilityNodeInfo accessibilityNodeInfo1 = this.a;
        if(accessibilityNodeInfo1 == null) {
            if(accessibilityNodeInfo0 != null) {
                return false;
            }
        }
        else if(!accessibilityNodeInfo1.equals(accessibilityNodeInfo0)) {
            return false;
        }
        return this.b == ((u)object0).b ? this.mParentVirtualDescendantId == ((u)object0).mParentVirtualDescendantId : false;
    }

    public List findAccessibilityNodeInfosByText(String s) {
        List list0 = new ArrayList();
        List list1 = this.a.findAccessibilityNodeInfosByText(s);
        int v = list1.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((ArrayList)list0).add(u.wrap(((AccessibilityNodeInfo)list1.get(v1))));
        }
        return list0;
    }

    public List findAccessibilityNodeInfosByViewId(String s) {
        List list0 = this.a.findAccessibilityNodeInfosByViewId(s);
        List list1 = new ArrayList();
        for(Object object0: list0) {
            ((ArrayList)list1).add(u.wrap(((AccessibilityNodeInfo)object0)));
        }
        return list1;
    }

    public u findFocus(int v) {
        return u.e(this.a.findFocus(v));
    }

    public u focusSearch(int v) {
        return u.e(this.a.focusSearch(v));
    }

    public List getActionList() {
        List list0 = this.a.getActionList();
        if(list0 != null) {
            List list1 = new ArrayList();
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                ((ArrayList)list1).add(new m(list0.get(v1), 0, null, null, null));
            }
            return list1;
        }
        return Collections.emptyList();
    }

    @Deprecated
    public int getActions() {
        return this.a.getActions();
    }

    public List getAvailableExtraData() {
        return this.a.getAvailableExtraData();
    }

    @Deprecated
    public void getBoundsInParent(Rect rect0) {
        this.a.getBoundsInParent(rect0);
    }

    public void getBoundsInScreen(Rect rect0) {
        this.a.getBoundsInScreen(rect0);
    }

    public void getBoundsInWindow(Rect rect0) {
        AccessibilityNodeInfo accessibilityNodeInfo0 = this.a;
        if(Build.VERSION.SDK_INT >= 34) {
            p.getBoundsInWindow(accessibilityNodeInfo0, rect0);
            return;
        }
        Rect rect1 = (Rect)accessibilityNodeInfo0.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if(rect1 != null) {
            rect0.set(rect1.left, rect1.top, rect1.right, rect1.bottom);
        }
    }

    public u getChild(int v) {
        return u.e(this.a.getChild(v));
    }

    public u getChild(int v, int v1) {
        return Build.VERSION.SDK_INT < 33 ? this.getChild(v) : o.getChild(this.a, v, v1);
    }

    public int getChildCount() {
        return this.a.getChildCount();
    }

    public CharSequence getClassName() {
        return this.a.getClassName();
    }

    // 去混淆评级： 低(20)
    public static ClickableSpan[] getClickableSpans(CharSequence charSequence0) {
        return charSequence0 instanceof Spanned ? ((ClickableSpan[])((Spanned)charSequence0).getSpans(0, charSequence0.length(), ClickableSpan.class)) : null;
    }

    public q getCollectionInfo() {
        AccessibilityNodeInfo.CollectionInfo accessibilityNodeInfo$CollectionInfo0 = this.a.getCollectionInfo();
        return accessibilityNodeInfo$CollectionInfo0 == null ? null : new q(accessibilityNodeInfo$CollectionInfo0);
    }

    public r getCollectionItemInfo() {
        AccessibilityNodeInfo.CollectionItemInfo accessibilityNodeInfo$CollectionItemInfo0 = this.a.getCollectionItemInfo();
        return accessibilityNodeInfo$CollectionItemInfo0 == null ? null : new r(accessibilityNodeInfo$CollectionItemInfo0);
    }

    public CharSequence getContainerTitle() {
        return Build.VERSION.SDK_INT < 34 ? this.a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY") : p.getContainerTitle(this.a);
    }

    public CharSequence getContentDescription() {
        return this.a.getContentDescription();
    }

    public int getDrawingOrder() {
        return this.a.getDrawingOrder();
    }

    public CharSequence getError() {
        return this.a.getError();
    }

    public AccessibilityNodeInfo.ExtraRenderingInfo getExtraRenderingInfo() {
        return Build.VERSION.SDK_INT < 33 ? null : o.getExtraRenderingInfo(this.a);
    }

    public Bundle getExtras() {
        return this.a.getExtras();
    }

    public CharSequence getHintText() {
        return this.a.getHintText();
    }

    @Deprecated
    public Object getInfo() {
        return this.a;
    }

    public int getInputType() {
        return this.a.getInputType();
    }

    public u getLabelFor() {
        return u.e(this.a.getLabelFor());
    }

    public u getLabeledBy() {
        return u.e(this.a.getLabeledBy());
    }

    public int getLiveRegion() {
        return this.a.getLiveRegion();
    }

    public int getMaxTextLength() {
        return this.a.getMaxTextLength();
    }

    public long getMinDurationBetweenContentChangesMillis() {
        return Build.VERSION.SDK_INT < 34 ? this.a.getExtras().getLong("androidx.view.accessibility.AccessibilityNodeInfoCompat.MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY") : p.getMinDurationBetweenContentChangeMillis(this.a);
    }

    public int getMovementGranularities() {
        return this.a.getMovementGranularities();
    }

    public CharSequence getPackageName() {
        return this.a.getPackageName();
    }

    public CharSequence getPaneTitle() {
        return this.a.getPaneTitle();
    }

    public u getParent() {
        return u.e(this.a.getParent());
    }

    public u getParent(int v) {
        return Build.VERSION.SDK_INT < 33 ? this.getParent() : o.getParent(this.a, v);
    }

    public s getRangeInfo() {
        AccessibilityNodeInfo.RangeInfo accessibilityNodeInfo$RangeInfo0 = this.a.getRangeInfo();
        return accessibilityNodeInfo$RangeInfo0 == null ? null : new s(accessibilityNodeInfo$RangeInfo0);
    }

    public CharSequence getRoleDescription() {
        return this.a.getExtras().getCharSequence("AccessibilityNodeInfo.roleDescription");
    }

    public CharSequence getStateDescription() {
        return Build.VERSION.SDK_INT < 30 ? this.a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY") : n.getStateDescription(this.a);
    }

    public CharSequence getText() {
        boolean z = this.a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
        AccessibilityNodeInfo accessibilityNodeInfo0 = this.a;
        if(!z) {
            ArrayList arrayList0 = this.a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            ArrayList arrayList1 = this.a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            ArrayList arrayList2 = this.a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            ArrayList arrayList3 = this.a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            CharSequence charSequence0 = new SpannableString(TextUtils.substring(accessibilityNodeInfo0.getText(), 0, accessibilityNodeInfo0.getText().length()));
            for(int v = 0; v < arrayList0.size(); ++v) {
                ((SpannableString)charSequence0).setSpan(new a(((int)(((Integer)arrayList3.get(v)))), this, this.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((int)(((Integer)arrayList0.get(v)))), ((int)(((Integer)arrayList1.get(v)))), ((int)(((Integer)arrayList2.get(v)))));
            }
            return charSequence0;
        }
        return accessibilityNodeInfo0.getText();
    }

    public int getTextSelectionEnd() {
        return this.a.getTextSelectionEnd();
    }

    public int getTextSelectionStart() {
        return this.a.getTextSelectionStart();
    }

    public CharSequence getTooltipText() {
        return this.a.getTooltipText();
    }

    public t getTouchDelegateInfo() {
        if(Build.VERSION.SDK_INT >= 29) {
            AccessibilityNodeInfo.TouchDelegateInfo accessibilityNodeInfo$TouchDelegateInfo0 = this.a.getTouchDelegateInfo();
            return accessibilityNodeInfo$TouchDelegateInfo0 == null ? null : new t(accessibilityNodeInfo$TouchDelegateInfo0);
        }
        return null;
    }

    public u getTraversalAfter() {
        return u.e(this.a.getTraversalAfter());
    }

    public u getTraversalBefore() {
        return u.e(this.a.getTraversalBefore());
    }

    public String getUniqueId() {
        return Build.VERSION.SDK_INT < 33 ? this.a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY") : o.getUniqueId(this.a);
    }

    public String getViewIdResourceName() {
        return this.a.getViewIdResourceName();
    }

    public O getWindow() {
        AccessibilityWindowInfo accessibilityWindowInfo0 = this.a.getWindow();
        return accessibilityWindowInfo0 == null ? null : new O(accessibilityWindowInfo0);
    }

    public int getWindowId() {
        return this.a.getWindowId();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public boolean hasRequestInitialAccessibilityFocus() {
        return Build.VERSION.SDK_INT < 34 ? this.c(0x20) : p.hasRequestInitialAccessibilityFocus(this.a);
    }

    @Override
    public int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    public boolean isAccessibilityDataSensitive() {
        return Build.VERSION.SDK_INT < 34 ? this.c(0x40) : p.isAccessibilityDataSensitive(this.a);
    }

    public boolean isAccessibilityFocused() {
        return this.a.isAccessibilityFocused();
    }

    public boolean isCheckable() {
        return this.a.isCheckable();
    }

    public boolean isChecked() {
        return this.a.isChecked();
    }

    public boolean isClickable() {
        return this.a.isClickable();
    }

    public boolean isContentInvalid() {
        return this.a.isContentInvalid();
    }

    public boolean isContextClickable() {
        return this.a.isContextClickable();
    }

    public boolean isDismissable() {
        return this.a.isDismissable();
    }

    public boolean isEditable() {
        return this.a.isEditable();
    }

    public boolean isEnabled() {
        return this.a.isEnabled();
    }

    public boolean isFocusable() {
        return this.a.isFocusable();
    }

    public boolean isFocused() {
        return this.a.isFocused();
    }

    public boolean isGranularScrollingSupported() {
        return this.c(0x4000000);
    }

    public boolean isHeading() {
        return this.a.isHeading();
    }

    public boolean isImportantForAccessibility() {
        return this.a.isImportantForAccessibility();
    }

    public boolean isLongClickable() {
        return this.a.isLongClickable();
    }

    public boolean isMultiLine() {
        return this.a.isMultiLine();
    }

    public boolean isPassword() {
        return this.a.isPassword();
    }

    public boolean isScreenReaderFocusable() {
        return this.a.isScreenReaderFocusable();
    }

    public boolean isScrollable() {
        return this.a.isScrollable();
    }

    public boolean isSelected() {
        return this.a.isSelected();
    }

    public boolean isShowingHintText() {
        return this.a.isShowingHintText();
    }

    public boolean isTextEntryKey() {
        return Build.VERSION.SDK_INT < 29 ? this.c(8) : this.a.isTextEntryKey();
    }

    public boolean isTextSelectable() {
        return Build.VERSION.SDK_INT < 33 ? this.c(0x800000) : o.isTextSelectable(this.a);
    }

    public boolean isVisibleToUser() {
        return this.a.isVisibleToUser();
    }

    public static u obtain() {
        return u.wrap(AccessibilityNodeInfo.obtain());
    }

    public static u obtain(u u0) {
        return u.wrap(AccessibilityNodeInfo.obtain(u0.a));
    }

    public static u obtain(View view0) {
        return u.wrap(AccessibilityNodeInfo.obtain(view0));
    }

    public static u obtain(View view0, int v) {
        return u.e(AccessibilityNodeInfo.obtain(view0, v));
    }

    public boolean performAction(int v) {
        return this.a.performAction(v);
    }

    public boolean performAction(int v, Bundle bundle0) {
        return this.a.performAction(v, bundle0);
    }

    @Deprecated
    public void recycle() {
    }

    public boolean refresh() {
        return this.a.refresh();
    }

    public boolean removeAction(m m0) {
        return this.a.removeAction(((AccessibilityNodeInfo.AccessibilityAction)m0.a));
    }

    public boolean removeChild(View view0) {
        return this.a.removeChild(view0);
    }

    public boolean removeChild(View view0, int v) {
        return this.a.removeChild(view0, v);
    }

    public void setAccessibilityDataSensitive(boolean z) {
        if(Build.VERSION.SDK_INT >= 34) {
            p.setAccessibilityDataSensitive(this.a, z);
            return;
        }
        this.d(0x40, z);
    }

    public void setAccessibilityFocused(boolean z) {
        this.a.setAccessibilityFocused(z);
    }

    public void setAvailableExtraData(List list0) {
        this.a.setAvailableExtraData(list0);
    }

    @Deprecated
    public void setBoundsInParent(Rect rect0) {
        this.a.setBoundsInParent(rect0);
    }

    public void setBoundsInScreen(Rect rect0) {
        this.a.setBoundsInScreen(rect0);
    }

    public void setBoundsInWindow(Rect rect0) {
        AccessibilityNodeInfo accessibilityNodeInfo0 = this.a;
        if(Build.VERSION.SDK_INT >= 34) {
            p.setBoundsInWindow(accessibilityNodeInfo0, rect0);
            return;
        }
        accessibilityNodeInfo0.getExtras().putParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY", rect0);
    }

    public void setCanOpenPopup(boolean z) {
        this.a.setCanOpenPopup(z);
    }

    public void setCheckable(boolean z) {
        this.a.setCheckable(z);
    }

    public void setChecked(boolean z) {
        this.a.setChecked(z);
    }

    public void setClassName(CharSequence charSequence0) {
        this.a.setClassName(charSequence0);
    }

    public void setClickable(boolean z) {
        this.a.setClickable(z);
    }

    public void setCollectionInfo(Object object0) {
        this.a.setCollectionInfo((object0 == null ? null : ((q)object0).a));
    }

    public void setCollectionItemInfo(Object object0) {
        this.a.setCollectionItemInfo((object0 == null ? null : ((r)object0).a));
    }

    public void setContainerTitle(CharSequence charSequence0) {
        AccessibilityNodeInfo accessibilityNodeInfo0 = this.a;
        if(Build.VERSION.SDK_INT >= 34) {
            p.setContainerTitle(accessibilityNodeInfo0, charSequence0);
            return;
        }
        accessibilityNodeInfo0.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY", charSequence0);
    }

    public void setContentDescription(CharSequence charSequence0) {
        this.a.setContentDescription(charSequence0);
    }

    public void setContentInvalid(boolean z) {
        this.a.setContentInvalid(z);
    }

    public void setContextClickable(boolean z) {
        this.a.setContextClickable(z);
    }

    public void setDismissable(boolean z) {
        this.a.setDismissable(z);
    }

    public void setDrawingOrder(int v) {
        this.a.setDrawingOrder(v);
    }

    public void setEditable(boolean z) {
        this.a.setEditable(z);
    }

    public void setEnabled(boolean z) {
        this.a.setEnabled(z);
    }

    public void setError(CharSequence charSequence0) {
        this.a.setError(charSequence0);
    }

    public void setFocusable(boolean z) {
        this.a.setFocusable(z);
    }

    public void setFocused(boolean z) {
        this.a.setFocused(z);
    }

    public void setGranularScrollingSupported(boolean z) {
        this.d(0x4000000, z);
    }

    public void setHeading(boolean z) {
        this.a.setHeading(z);
    }

    public void setHintText(CharSequence charSequence0) {
        this.a.setHintText(charSequence0);
    }

    public void setImportantForAccessibility(boolean z) {
        this.a.setImportantForAccessibility(z);
    }

    public void setInputType(int v) {
        this.a.setInputType(v);
    }

    public void setLabelFor(View view0) {
        this.a.setLabelFor(view0);
    }

    public void setLabelFor(View view0, int v) {
        this.a.setLabelFor(view0, v);
    }

    public void setLabeledBy(View view0) {
        this.a.setLabeledBy(view0);
    }

    public void setLabeledBy(View view0, int v) {
        this.a.setLabeledBy(view0, v);
    }

    public void setLiveRegion(int v) {
        this.a.setLiveRegion(v);
    }

    public void setLongClickable(boolean z) {
        this.a.setLongClickable(z);
    }

    public void setMaxTextLength(int v) {
        this.a.setMaxTextLength(v);
    }

    public void setMinDurationBetweenContentChangesMillis(long v) {
        AccessibilityNodeInfo accessibilityNodeInfo0 = this.a;
        if(Build.VERSION.SDK_INT >= 34) {
            p.setMinDurationBetweenContentChangeMillis(accessibilityNodeInfo0, v);
            return;
        }
        accessibilityNodeInfo0.getExtras().putLong("androidx.view.accessibility.AccessibilityNodeInfoCompat.MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY", v);
    }

    public void setMovementGranularities(int v) {
        this.a.setMovementGranularities(v);
    }

    public void setMultiLine(boolean z) {
        this.a.setMultiLine(z);
    }

    public void setPackageName(CharSequence charSequence0) {
        this.a.setPackageName(charSequence0);
    }

    public void setPaneTitle(CharSequence charSequence0) {
        this.a.setPaneTitle(charSequence0);
    }

    public void setParent(View view0) {
        this.mParentVirtualDescendantId = -1;
        this.a.setParent(view0);
    }

    public void setParent(View view0, int v) {
        this.mParentVirtualDescendantId = v;
        this.a.setParent(view0, v);
    }

    public void setPassword(boolean z) {
        this.a.setPassword(z);
    }

    public void setQueryFromAppProcessEnabled(View view0, boolean z) {
        if(Build.VERSION.SDK_INT >= 34) {
            p.setQueryFromAppProcessEnabled(this.a, view0, z);
        }
    }

    public void setRangeInfo(s s0) {
        this.a.setRangeInfo(((AccessibilityNodeInfo.RangeInfo)s0.a));
    }

    @SuppressLint({"GetterSetterNames"})
    public void setRequestInitialAccessibilityFocus(boolean z) {
        if(Build.VERSION.SDK_INT >= 34) {
            p.setRequestInitialAccessibilityFocus(this.a, z);
            return;
        }
        this.d(0x20, z);
    }

    public void setRoleDescription(CharSequence charSequence0) {
        this.a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence0);
    }

    public void setScreenReaderFocusable(boolean z) {
        this.a.setScreenReaderFocusable(z);
    }

    public void setScrollable(boolean z) {
        this.a.setScrollable(z);
    }

    public void setSelected(boolean z) {
        this.a.setSelected(z);
    }

    public void setShowingHintText(boolean z) {
        this.a.setShowingHintText(z);
    }

    public void setSource(View view0) {
        this.b = -1;
        this.a.setSource(view0);
    }

    public void setSource(View view0, int v) {
        this.b = v;
        this.a.setSource(view0, v);
    }

    public void setStateDescription(CharSequence charSequence0) {
        AccessibilityNodeInfo accessibilityNodeInfo0 = this.a;
        if(Build.VERSION.SDK_INT >= 30) {
            n.setStateDescription(accessibilityNodeInfo0, charSequence0);
            return;
        }
        accessibilityNodeInfo0.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence0);
    }

    public void setText(CharSequence charSequence0) {
        this.a.setText(charSequence0);
    }

    public void setTextEntryKey(boolean z) {
        if(Build.VERSION.SDK_INT >= 29) {
            this.a.setTextEntryKey(z);
            return;
        }
        this.d(8, z);
    }

    public void setTextSelectable(boolean z) {
        if(Build.VERSION.SDK_INT >= 33) {
            o.setTextSelectable(this.a, z);
            return;
        }
        this.d(0x800000, z);
    }

    public void setTextSelection(int v, int v1) {
        this.a.setTextSelection(v, v1);
    }

    public void setTooltipText(CharSequence charSequence0) {
        this.a.setTooltipText(charSequence0);
    }

    public void setTouchDelegateInfo(t t0) {
        if(Build.VERSION.SDK_INT >= 29) {
            this.a.setTouchDelegateInfo(t0.a);
        }
    }

    public void setTraversalAfter(View view0) {
        this.a.setTraversalAfter(view0);
    }

    public void setTraversalAfter(View view0, int v) {
        this.a.setTraversalAfter(view0, v);
    }

    public void setTraversalBefore(View view0) {
        this.a.setTraversalBefore(view0);
    }

    public void setTraversalBefore(View view0, int v) {
        this.a.setTraversalBefore(view0, v);
    }

    public void setUniqueId(String s) {
        AccessibilityNodeInfo accessibilityNodeInfo0 = this.a;
        if(Build.VERSION.SDK_INT >= 33) {
            o.setUniqueId(accessibilityNodeInfo0, s);
            return;
        }
        accessibilityNodeInfo0.getExtras().putString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY", s);
    }

    public void setViewIdResourceName(String s) {
        this.a.setViewIdResourceName(s);
    }

    public void setVisibleToUser(boolean z) {
        this.a.setVisibleToUser(z);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        Rect rect0 = new Rect();
        this.getBoundsInParent(rect0);
        stringBuilder0.append("; boundsInParent: " + rect0);
        this.getBoundsInScreen(rect0);
        stringBuilder0.append("; boundsInScreen: " + rect0);
        this.getBoundsInWindow(rect0);
        stringBuilder0.append("; boundsInWindow: " + rect0);
        stringBuilder0.append("; packageName: ");
        stringBuilder0.append(this.getPackageName());
        stringBuilder0.append("; className: ");
        stringBuilder0.append(this.getClassName());
        stringBuilder0.append("; text: ");
        stringBuilder0.append(this.getText());
        stringBuilder0.append("; error: ");
        stringBuilder0.append(this.getError());
        stringBuilder0.append("; maxTextLength: ");
        stringBuilder0.append(this.getMaxTextLength());
        stringBuilder0.append("; stateDescription: ");
        stringBuilder0.append(this.getStateDescription());
        stringBuilder0.append("; contentDescription: ");
        stringBuilder0.append(this.getContentDescription());
        stringBuilder0.append("; tooltipText: ");
        stringBuilder0.append(this.getTooltipText());
        stringBuilder0.append("; viewIdResName: ");
        stringBuilder0.append(this.getViewIdResourceName());
        stringBuilder0.append("; uniqueId: ");
        stringBuilder0.append(this.getUniqueId());
        stringBuilder0.append("; checkable: ");
        stringBuilder0.append(this.isCheckable());
        stringBuilder0.append("; checked: ");
        stringBuilder0.append(this.isChecked());
        stringBuilder0.append("; focusable: ");
        stringBuilder0.append(this.isFocusable());
        stringBuilder0.append("; focused: ");
        stringBuilder0.append(this.isFocused());
        stringBuilder0.append("; selected: ");
        stringBuilder0.append(this.isSelected());
        stringBuilder0.append("; clickable: ");
        stringBuilder0.append(this.isClickable());
        stringBuilder0.append("; longClickable: ");
        stringBuilder0.append(this.isLongClickable());
        stringBuilder0.append("; contextClickable: ");
        stringBuilder0.append(this.isContextClickable());
        stringBuilder0.append("; enabled: ");
        stringBuilder0.append(this.isEnabled());
        stringBuilder0.append("; password: ");
        stringBuilder0.append(this.isPassword());
        stringBuilder0.append("; scrollable: " + this.isScrollable());
        stringBuilder0.append("; containerTitle: ");
        stringBuilder0.append(this.getContainerTitle());
        stringBuilder0.append("; granularScrollingSupported: ");
        stringBuilder0.append(this.isGranularScrollingSupported());
        stringBuilder0.append("; importantForAccessibility: ");
        stringBuilder0.append(this.isImportantForAccessibility());
        stringBuilder0.append("; visible: ");
        stringBuilder0.append(this.isVisibleToUser());
        stringBuilder0.append("; isTextSelectable: ");
        stringBuilder0.append(this.isTextSelectable());
        stringBuilder0.append("; accessibilityDataSensitive: ");
        stringBuilder0.append(this.isAccessibilityDataSensitive());
        stringBuilder0.append("; [");
        List list0 = this.getActionList();
        for(int v = 0; v < list0.size(); ++v) {
            m m0 = (m)list0.get(v);
            String s = u.b(m0.getId());
            if(s.equals("ACTION_UNKNOWN") && m0.getLabel() != null) {
                s = m0.getLabel().toString();
            }
            stringBuilder0.append(s);
            if(v != list0.size() - 1) {
                stringBuilder0.append(", ");
            }
        }
        stringBuilder0.append("]");
        return stringBuilder0.toString();
    }

    public AccessibilityNodeInfo unwrap() {
        return this.a;
    }

    public static u wrap(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return new u(accessibilityNodeInfo0);
    }
}

