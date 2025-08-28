package androidx.compose.ui.semantics;

import N.l;
import U7.p;
import U7.q;
import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.input.t;
import java.util.List;
import kotlin.L;
import kotlin.collections.f0;
import kotlin.f;
import kotlin.reflect.z;

public abstract class SemanticsPropertiesKt {
    public static final z[] a;

    static {
        SemanticsPropertiesKt.a = new z[]{a.z(SemanticsPropertiesKt.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), a.z(SemanticsPropertiesKt.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1), a.z(SemanticsPropertiesKt.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), a.z(SemanticsPropertiesKt.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), a.z(SemanticsPropertiesKt.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), a.z(SemanticsPropertiesKt.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), a.z(SemanticsPropertiesKt.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), a.z(SemanticsPropertiesKt.class, "contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;", 1), a.z(SemanticsPropertiesKt.class, "contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), a.z(SemanticsPropertiesKt.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1), a.z(SemanticsPropertiesKt.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1), a.z(SemanticsPropertiesKt.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1), a.z(SemanticsPropertiesKt.class, "role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), a.z(SemanticsPropertiesKt.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), a.z(SemanticsPropertiesKt.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1), a.z(SemanticsPropertiesKt.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), a.z(SemanticsPropertiesKt.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1), a.z(SemanticsPropertiesKt.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1), a.z(SemanticsPropertiesKt.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), a.z(SemanticsPropertiesKt.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), a.z(SemanticsPropertiesKt.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1), a.z(SemanticsPropertiesKt.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1), a.z(SemanticsPropertiesKt.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1), a.z(SemanticsPropertiesKt.class, "isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), a.z(SemanticsPropertiesKt.class, "maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), a.z(SemanticsPropertiesKt.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1)};
        u.INSTANCE.getStateDescription();
        n.INSTANCE.getCustomActions();
    }

    public static final SemanticsPropertyKey AccessibilityKey(String s) {
        return new SemanticsPropertyKey(s, true);
    }

    public static final SemanticsPropertyKey AccessibilityKey(String s, p p0) {
        return new SemanticsPropertyKey(s, true, p0);
    }

    public static final Object access$throwSemanticsGetNotSupported() {
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    public static final void clearTextSubstitution(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getClearTextSubstitution(), a1);
    }

    public static void clearTextSubstitution$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.clearTextSubstitution(w0, s, a0);
    }

    public static final void collapse(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getCollapse(), a1);
    }

    public static void collapse$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.collapse(w0, s, a0);
    }

    public static final void copyText(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getCopyText(), a1);
    }

    public static void copyText$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.copyText(w0, s, a0);
    }

    public static final void cutText(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getCutText(), a1);
    }

    public static void cutText$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.cutText(w0, s, a0);
    }

    public static final void dialog(w w0) {
        ((o)w0).set(u.INSTANCE.getIsDialog(), L.INSTANCE);
    }

    public static final void disabled(w w0) {
        ((o)w0).set(u.INSTANCE.getDisabled(), L.INSTANCE);
    }

    public static final void dismiss(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getDismiss(), a1);
    }

    public static void dismiss$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.dismiss(w0, s, a0);
    }

    public static final void error(w w0, String s) {
        ((o)w0).set(u.INSTANCE.getError(), s);
    }

    public static final void expand(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getExpand(), a1);
    }

    public static void expand$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.expand(w0, s, a0);
    }

    public static final b getCollectionInfo(w w0) {
        return (b)u.INSTANCE.getCollectionInfo().getValue(w0, SemanticsPropertiesKt.a[20]);
    }

    public static final c getCollectionItemInfo(w w0) {
        return (c)u.INSTANCE.getCollectionItemInfo().getValue(w0, SemanticsPropertiesKt.a[21]);
    }

    public static final int getContentDataType(w w0) {
        return ((l)u.INSTANCE.getContentDataType$ui_release().getValue(w0, SemanticsPropertiesKt.a[8])).unbox-impl();
    }

    public static final String getContentDescription(w w0) {
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    public static final N.n getContentType(w w0) {
        return (N.n)u.INSTANCE.getContentType$ui_release().getValue(w0, SemanticsPropertiesKt.a[7]);
    }

    public static final List getCustomActions(w w0) {
        return (List)n.INSTANCE.getCustomActions().getValue(w0, SemanticsPropertiesKt.a[25]);
    }

    public static final i getEditableText(w w0) {
        return (i)u.INSTANCE.getEditableText().getValue(w0, SemanticsPropertiesKt.a[16]);
    }

    public static final boolean getFocused(w w0) {
        return ((Boolean)u.INSTANCE.getFocused().getValue(w0, SemanticsPropertiesKt.a[4])).booleanValue();
    }

    public static final m getHorizontalScrollAxisRange(w w0) {
        return (m)u.INSTANCE.getHorizontalScrollAxisRange().getValue(w0, SemanticsPropertiesKt.a[10]);
    }

    @f
    public static final int getImeAction(w w0) {
        return ((t)u.INSTANCE.getImeAction().getValue(w0, SemanticsPropertiesKt.a[18])).unbox-impl();
    }

    @f
    public static void getImeAction$annotations(w w0) {
    }

    public static final int getLiveRegion(w w0) {
        return ((h)u.INSTANCE.getLiveRegion().getValue(w0, SemanticsPropertiesKt.a[3])).unbox-impl();
    }

    public static final int getMaxTextLength(w w0) {
        return ((Number)u.INSTANCE.getMaxTextLength().getValue(w0, SemanticsPropertiesKt.a[24])).intValue();
    }

    public static final String getPaneTitle(w w0) {
        return (String)u.INSTANCE.getPaneTitle().getValue(w0, SemanticsPropertiesKt.a[2]);
    }

    public static final j getProgressBarRangeInfo(w w0) {
        return (j)u.INSTANCE.getProgressBarRangeInfo().getValue(w0, SemanticsPropertiesKt.a[1]);
    }

    public static final int getRole(w w0) {
        return ((androidx.compose.ui.semantics.l)u.INSTANCE.getRole().getValue(w0, SemanticsPropertiesKt.a[12])).unbox-impl();
    }

    public static final void getScrollViewportLength(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, new U7.l(a0) {
            final U7.a $action;

            {
                this.$action = a0;
                super(1);
            }

            public final Boolean invoke(List list0) {
                Float float0 = (Float)this.$action.invoke();
                if(float0 == null) {
                    return false;
                }
                list0.add(float0);
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((List)object0));
            }
        });
        ((o)w0).set(n.INSTANCE.getGetScrollViewportLength(), a1);
    }

    public static void getScrollViewportLength$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.getScrollViewportLength(w0, s, a0);
    }

    public static final boolean getSelected(w w0) {
        return ((Boolean)u.INSTANCE.getSelected().getValue(w0, SemanticsPropertiesKt.a[19])).booleanValue();
    }

    public static final String getStateDescription(w w0) {
        return (String)u.INSTANCE.getStateDescription().getValue(w0, SemanticsPropertiesKt.a[0]);
    }

    public static final String getTestTag(w w0) {
        return (String)u.INSTANCE.getTestTag().getValue(w0, SemanticsPropertiesKt.a[13]);
    }

    public static final i getText(w w0) {
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    public static final void getTextLayoutResult(w w0, String s, U7.l l0) {
        androidx.compose.ui.semantics.a a0 = new androidx.compose.ui.semantics.a(s, l0);
        ((o)w0).set(n.INSTANCE.getGetTextLayoutResult(), a0);
    }

    public static void getTextLayoutResult$default(w w0, String s, U7.l l0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.getTextLayoutResult(w0, s, l0);
    }

    public static final long getTextSelectionRange(w w0) {
        return ((h0)u.INSTANCE.getTextSelectionRange().getValue(w0, SemanticsPropertiesKt.a[17])).unbox-impl();
    }

    public static final i getTextSubstitution(w w0) {
        return (i)u.INSTANCE.getTextSubstitution().getValue(w0, SemanticsPropertiesKt.a[14]);
    }

    public static final ToggleableState getToggleableState(w w0) {
        return (ToggleableState)u.INSTANCE.getToggleableState().getValue(w0, SemanticsPropertiesKt.a[22]);
    }

    public static final float getTraversalIndex(w w0) {
        return ((Number)u.INSTANCE.getTraversalIndex().getValue(w0, SemanticsPropertiesKt.a[9])).floatValue();
    }

    public static final m getVerticalScrollAxisRange(w w0) {
        return (m)u.INSTANCE.getVerticalScrollAxisRange().getValue(w0, SemanticsPropertiesKt.a[11]);
    }

    public static final void heading(w w0) {
        ((o)w0).set(u.INSTANCE.getHeading(), L.INSTANCE);
    }

    public static final void indexForKey(w w0, U7.l l0) {
        ((o)w0).set(u.INSTANCE.getIndexForKey(), l0);
    }

    public static final void insertTextAtCursor(w w0, String s, U7.l l0) {
        ((o)w0).set(n.INSTANCE.getInsertTextAtCursor(), new androidx.compose.ui.semantics.a(s, l0));
    }

    public static void insertTextAtCursor$default(w w0, String s, U7.l l0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.insertTextAtCursor(w0, s, l0);
    }

    public static final void invisibleToUser(w w0) {
        ((o)w0).set(u.INSTANCE.getInvisibleToUser(), L.INSTANCE);
    }

    public static final boolean isContainer(w w0) {
        return ((Boolean)u.INSTANCE.getIsTraversalGroup().getValue(w0, SemanticsPropertiesKt.a[5])).booleanValue();
    }

    @f
    public static void isContainer$annotations(w w0) {
    }

    public static final boolean isEditable(w w0) {
        return ((Boolean)u.INSTANCE.getIsEditable().getValue(w0, SemanticsPropertiesKt.a[23])).booleanValue();
    }

    public static final boolean isShowingTextSubstitution(w w0) {
        return ((Boolean)u.INSTANCE.getIsShowingTextSubstitution().getValue(w0, SemanticsPropertiesKt.a[15])).booleanValue();
    }

    public static final boolean isTraversalGroup(w w0) {
        return ((Boolean)u.INSTANCE.getIsTraversalGroup().getValue(w0, SemanticsPropertiesKt.a[6])).booleanValue();
    }

    public static final void onAutofillText(w w0, String s, U7.l l0) {
        ((o)w0).set(n.INSTANCE.getOnAutofillText$ui_release(), new androidx.compose.ui.semantics.a(s, l0));
    }

    public static void onAutofillText$default(w w0, String s, U7.l l0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.onAutofillText(w0, s, l0);
    }

    public static final void onClick(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getOnClick(), a1);
    }

    public static void onClick$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.onClick(w0, s, a0);
    }

    public static final void onImeAction-9UiTYpY(w w0, int v, String s, U7.a a0) {
        t t0 = t.box-impl(v);
        ((o)w0).set(u.INSTANCE.getImeAction(), t0);
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getOnImeAction(), a1);
    }

    public static void onImeAction-9UiTYpY$default(w w0, int v, String s, U7.a a0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.onImeAction-9UiTYpY(w0, v, s, a0);
    }

    public static final void onLongClick(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getOnLongClick(), a1);
    }

    public static void onLongClick$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.onLongClick(w0, s, a0);
    }

    public static final void pageDown(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getPageDown(), a1);
    }

    public static void pageDown$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.pageDown(w0, s, a0);
    }

    public static final void pageLeft(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getPageLeft(), a1);
    }

    public static void pageLeft$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.pageLeft(w0, s, a0);
    }

    public static final void pageRight(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getPageRight(), a1);
    }

    public static void pageRight$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.pageRight(w0, s, a0);
    }

    public static final void pageUp(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getPageUp(), a1);
    }

    public static void pageUp$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.pageUp(w0, s, a0);
    }

    public static final void password(w w0) {
        ((o)w0).set(u.INSTANCE.getPassword(), L.INSTANCE);
    }

    public static final void pasteText(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getPasteText(), a1);
    }

    public static void pasteText$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.pasteText(w0, s, a0);
    }

    @f
    public static final void performImeAction(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getOnImeAction(), a1);
    }

    public static void performImeAction$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.performImeAction(w0, s, a0);
    }

    public static final void popup(w w0) {
        ((o)w0).set(u.INSTANCE.getIsPopup(), L.INSTANCE);
    }

    public static final void requestFocus(w w0, String s, U7.a a0) {
        androidx.compose.ui.semantics.a a1 = new androidx.compose.ui.semantics.a(s, a0);
        ((o)w0).set(n.INSTANCE.getRequestFocus(), a1);
    }

    public static void requestFocus$default(w w0, String s, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.requestFocus(w0, s, a0);
    }

    public static final void scrollBy(w w0, String s, p p0) {
        androidx.compose.ui.semantics.a a0 = new androidx.compose.ui.semantics.a(s, p0);
        ((o)w0).set(n.INSTANCE.getScrollBy(), a0);
    }

    public static void scrollBy$default(w w0, String s, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.scrollBy(w0, s, p0);
    }

    public static final void scrollByOffset(w w0, p p0) {
        ((o)w0).set(n.INSTANCE.getScrollByOffset(), p0);
    }

    public static final void scrollToIndex(w w0, String s, U7.l l0) {
        ((o)w0).set(n.INSTANCE.getScrollToIndex(), new androidx.compose.ui.semantics.a(s, l0));
    }

    public static void scrollToIndex$default(w w0, String s, U7.l l0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.scrollToIndex(w0, s, l0);
    }

    public static final void selectableGroup(w w0) {
        ((o)w0).set(u.INSTANCE.getSelectableGroup(), L.INSTANCE);
    }

    public static final void setCollectionInfo(w w0, b b0) {
        u.INSTANCE.getCollectionInfo().setValue(w0, SemanticsPropertiesKt.a[20], b0);
    }

    public static final void setCollectionItemInfo(w w0, c c0) {
        u.INSTANCE.getCollectionItemInfo().setValue(w0, SemanticsPropertiesKt.a[21], c0);
    }

    public static final void setContainer(w w0, boolean z) {
        u.INSTANCE.getIsTraversalGroup().setValue(w0, SemanticsPropertiesKt.a[5], Boolean.valueOf(z));
    }

    public static final void setContentDataType-NTL_tik(w w0, int v) {
        z z0 = SemanticsPropertiesKt.a[8];
        l l0 = l.box-impl(v);
        u.INSTANCE.getContentDataType$ui_release().setValue(w0, z0, l0);
    }

    public static final void setContentDescription(w w0, String s) {
        List list0 = f0.listOf(s);
        ((o)w0).set(u.INSTANCE.getContentDescription(), list0);
    }

    public static final void setContentType(w w0, N.n n0) {
        u.INSTANCE.getContentType$ui_release().setValue(w0, SemanticsPropertiesKt.a[7], n0);
    }

    public static final void setCustomActions(w w0, List list0) {
        n.INSTANCE.getCustomActions().setValue(w0, SemanticsPropertiesKt.a[25], list0);
    }

    public static final void setEditable(w w0, boolean z) {
        u.INSTANCE.getIsEditable().setValue(w0, SemanticsPropertiesKt.a[23], Boolean.valueOf(z));
    }

    public static final void setEditableText(w w0, i i0) {
        u.INSTANCE.getEditableText().setValue(w0, SemanticsPropertiesKt.a[16], i0);
    }

    public static final void setFocused(w w0, boolean z) {
        u.INSTANCE.getFocused().setValue(w0, SemanticsPropertiesKt.a[4], Boolean.valueOf(z));
    }

    public static final void setHorizontalScrollAxisRange(w w0, m m0) {
        u.INSTANCE.getHorizontalScrollAxisRange().setValue(w0, SemanticsPropertiesKt.a[10], m0);
    }

    @f
    public static final void setImeAction-4L7nppU(w w0, int v) {
        z z0 = SemanticsPropertiesKt.a[18];
        t t0 = t.box-impl(v);
        u.INSTANCE.getImeAction().setValue(w0, z0, t0);
    }

    public static final void setLiveRegion-hR3wRGc(w w0, int v) {
        z z0 = SemanticsPropertiesKt.a[3];
        h h0 = h.box-impl(v);
        u.INSTANCE.getLiveRegion().setValue(w0, z0, h0);
    }

    public static final void setMaxTextLength(w w0, int v) {
        u.INSTANCE.getMaxTextLength().setValue(w0, SemanticsPropertiesKt.a[24], v);
    }

    public static final void setPaneTitle(w w0, String s) {
        u.INSTANCE.getPaneTitle().setValue(w0, SemanticsPropertiesKt.a[2], s);
    }

    public static final void setProgress(w w0, String s, U7.l l0) {
        androidx.compose.ui.semantics.a a0 = new androidx.compose.ui.semantics.a(s, l0);
        ((o)w0).set(n.INSTANCE.getSetProgress(), a0);
    }

    public static void setProgress$default(w w0, String s, U7.l l0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.setProgress(w0, s, l0);
    }

    public static final void setProgressBarRangeInfo(w w0, j j0) {
        u.INSTANCE.getProgressBarRangeInfo().setValue(w0, SemanticsPropertiesKt.a[1], j0);
    }

    public static final void setRole-kuIjeqM(w w0, int v) {
        z z0 = SemanticsPropertiesKt.a[12];
        androidx.compose.ui.semantics.l l0 = androidx.compose.ui.semantics.l.box-impl(v);
        u.INSTANCE.getRole().setValue(w0, z0, l0);
    }

    public static final void setSelected(w w0, boolean z) {
        u.INSTANCE.getSelected().setValue(w0, SemanticsPropertiesKt.a[19], Boolean.valueOf(z));
    }

    public static final void setSelection(w w0, String s, q q0) {
        androidx.compose.ui.semantics.a a0 = new androidx.compose.ui.semantics.a(s, q0);
        ((o)w0).set(n.INSTANCE.getSetSelection(), a0);
    }

    public static void setSelection$default(w w0, String s, q q0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.setSelection(w0, s, q0);
    }

    public static final void setShowingTextSubstitution(w w0, boolean z) {
        u.INSTANCE.getIsShowingTextSubstitution().setValue(w0, SemanticsPropertiesKt.a[15], Boolean.valueOf(z));
    }

    public static final void setStateDescription(w w0, String s) {
        u.INSTANCE.getStateDescription().setValue(w0, SemanticsPropertiesKt.a[0], s);
    }

    public static final void setTestTag(w w0, String s) {
        u.INSTANCE.getTestTag().setValue(w0, SemanticsPropertiesKt.a[13], s);
    }

    public static final void setText(w w0, i i0) {
        List list0 = f0.listOf(i0);
        ((o)w0).set(u.INSTANCE.getText(), list0);
    }

    public static final void setText(w w0, String s, U7.l l0) {
        androidx.compose.ui.semantics.a a0 = new androidx.compose.ui.semantics.a(s, l0);
        ((o)w0).set(n.INSTANCE.getSetText(), a0);
    }

    public static void setText$default(w w0, String s, U7.l l0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.setText(w0, s, l0);
    }

    public static final void setTextSelectionRange-FDrldGo(w w0, long v) {
        z z0 = SemanticsPropertiesKt.a[17];
        h0 h00 = h0.box-impl(v);
        u.INSTANCE.getTextSelectionRange().setValue(w0, z0, h00);
    }

    public static final void setTextSubstitution(w w0, i i0) {
        u.INSTANCE.getTextSubstitution().setValue(w0, SemanticsPropertiesKt.a[14], i0);
    }

    public static final void setTextSubstitution(w w0, String s, U7.l l0) {
        androidx.compose.ui.semantics.a a0 = new androidx.compose.ui.semantics.a(s, l0);
        ((o)w0).set(n.INSTANCE.getSetTextSubstitution(), a0);
    }

    public static void setTextSubstitution$default(w w0, String s, U7.l l0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.setTextSubstitution(w0, s, l0);
    }

    public static final void setToggleableState(w w0, ToggleableState toggleableState0) {
        u.INSTANCE.getToggleableState().setValue(w0, SemanticsPropertiesKt.a[22], toggleableState0);
    }

    public static final void setTraversalGroup(w w0, boolean z) {
        u.INSTANCE.getIsTraversalGroup().setValue(w0, SemanticsPropertiesKt.a[6], Boolean.valueOf(z));
    }

    public static final void setTraversalIndex(w w0, float f) {
        u.INSTANCE.getTraversalIndex().setValue(w0, SemanticsPropertiesKt.a[9], f);
    }

    public static final void setVerticalScrollAxisRange(w w0, m m0) {
        u.INSTANCE.getVerticalScrollAxisRange().setValue(w0, SemanticsPropertiesKt.a[11], m0);
    }

    public static final void showTextSubstitution(w w0, String s, U7.l l0) {
        androidx.compose.ui.semantics.a a0 = new androidx.compose.ui.semantics.a(s, l0);
        ((o)w0).set(n.INSTANCE.getShowTextSubstitution(), a0);
    }

    public static void showTextSubstitution$default(w w0, String s, U7.l l0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        SemanticsPropertiesKt.showTextSubstitution(w0, s, l0);
    }
}

