package androidx.compose.ui.semantics;

import kotlin.f;

public final class n {
    public static final int $stable;
    public static final SemanticsPropertyKey A;
    public static final SemanticsPropertyKey B;
    public static final SemanticsPropertyKey C;
    public static final n INSTANCE;
    public static final SemanticsPropertyKey a;
    public static final SemanticsPropertyKey b;
    public static final SemanticsPropertyKey c;
    public static final SemanticsPropertyKey d;
    public static final SemanticsPropertyKey e;
    public static final SemanticsPropertyKey f;
    public static final SemanticsPropertyKey g;
    public static final SemanticsPropertyKey h;
    public static final SemanticsPropertyKey i;
    public static final SemanticsPropertyKey j;
    public static final SemanticsPropertyKey k;
    public static final SemanticsPropertyKey l;
    public static final SemanticsPropertyKey m;
    public static final SemanticsPropertyKey n;
    public static final SemanticsPropertyKey o;
    public static final SemanticsPropertyKey p;
    public static final SemanticsPropertyKey q;
    public static final SemanticsPropertyKey r;
    public static final SemanticsPropertyKey s;
    public static final SemanticsPropertyKey t;
    public static final SemanticsPropertyKey u;
    public static final SemanticsPropertyKey v;
    public static final SemanticsPropertyKey w;
    public static final SemanticsPropertyKey x;
    public static final SemanticsPropertyKey y;
    public static final SemanticsPropertyKey z;

    static {
        n.INSTANCE = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
        SemanticsPropertiesKt.ActionPropertyKey.1 semanticsPropertiesKt$ActionPropertyKey$10 = SemanticsPropertiesKt.ActionPropertyKey.1.INSTANCE;
        n.a = SemanticsPropertiesKt.AccessibilityKey("GetTextLayoutResult", semanticsPropertiesKt$ActionPropertyKey$10);
        n.b = SemanticsPropertiesKt.AccessibilityKey("OnClick", semanticsPropertiesKt$ActionPropertyKey$10);
        n.c = SemanticsPropertiesKt.AccessibilityKey("OnLongClick", semanticsPropertiesKt$ActionPropertyKey$10);
        n.d = SemanticsPropertiesKt.AccessibilityKey("ScrollBy", semanticsPropertiesKt$ActionPropertyKey$10);
        n.e = new SemanticsPropertyKey("ScrollByOffset", null, 2, null);
        n.f = SemanticsPropertiesKt.AccessibilityKey("ScrollToIndex", semanticsPropertiesKt$ActionPropertyKey$10);
        n.g = SemanticsPropertiesKt.AccessibilityKey("OnAutofillText", semanticsPropertiesKt$ActionPropertyKey$10);
        n.h = SemanticsPropertiesKt.AccessibilityKey("SetProgress", semanticsPropertiesKt$ActionPropertyKey$10);
        n.i = SemanticsPropertiesKt.AccessibilityKey("SetSelection", semanticsPropertiesKt$ActionPropertyKey$10);
        n.j = SemanticsPropertiesKt.AccessibilityKey("SetText", semanticsPropertiesKt$ActionPropertyKey$10);
        n.k = SemanticsPropertiesKt.AccessibilityKey("SetTextSubstitution", semanticsPropertiesKt$ActionPropertyKey$10);
        n.l = SemanticsPropertiesKt.AccessibilityKey("ShowTextSubstitution", semanticsPropertiesKt$ActionPropertyKey$10);
        n.m = SemanticsPropertiesKt.AccessibilityKey("ClearTextSubstitution", semanticsPropertiesKt$ActionPropertyKey$10);
        n.n = SemanticsPropertiesKt.AccessibilityKey("InsertTextAtCursor", semanticsPropertiesKt$ActionPropertyKey$10);
        n.o = SemanticsPropertiesKt.AccessibilityKey("PerformImeAction", semanticsPropertiesKt$ActionPropertyKey$10);
        n.p = SemanticsPropertiesKt.AccessibilityKey("PerformImeAction", semanticsPropertiesKt$ActionPropertyKey$10);
        n.q = SemanticsPropertiesKt.AccessibilityKey("CopyText", semanticsPropertiesKt$ActionPropertyKey$10);
        n.r = SemanticsPropertiesKt.AccessibilityKey("CutText", semanticsPropertiesKt$ActionPropertyKey$10);
        n.s = SemanticsPropertiesKt.AccessibilityKey("PasteText", semanticsPropertiesKt$ActionPropertyKey$10);
        n.t = SemanticsPropertiesKt.AccessibilityKey("Expand", semanticsPropertiesKt$ActionPropertyKey$10);
        n.u = SemanticsPropertiesKt.AccessibilityKey("Collapse", semanticsPropertiesKt$ActionPropertyKey$10);
        n.v = SemanticsPropertiesKt.AccessibilityKey("Dismiss", semanticsPropertiesKt$ActionPropertyKey$10);
        n.w = SemanticsPropertiesKt.AccessibilityKey("RequestFocus", semanticsPropertiesKt$ActionPropertyKey$10);
        n.x = SemanticsPropertiesKt.AccessibilityKey("CustomActions");
        n.y = SemanticsPropertiesKt.AccessibilityKey("PageUp", semanticsPropertiesKt$ActionPropertyKey$10);
        n.z = SemanticsPropertiesKt.AccessibilityKey("PageLeft", semanticsPropertiesKt$ActionPropertyKey$10);
        n.A = SemanticsPropertiesKt.AccessibilityKey("PageDown", semanticsPropertiesKt$ActionPropertyKey$10);
        n.B = SemanticsPropertiesKt.AccessibilityKey("PageRight", semanticsPropertiesKt$ActionPropertyKey$10);
        n.C = SemanticsPropertiesKt.AccessibilityKey("GetScrollViewportLength", semanticsPropertiesKt$ActionPropertyKey$10);
        n.$stable = 8;
    }

    public final SemanticsPropertyKey getClearTextSubstitution() {
        return n.m;
    }

    public final SemanticsPropertyKey getCollapse() {
        return n.u;
    }

    public final SemanticsPropertyKey getCopyText() {
        return n.q;
    }

    public final SemanticsPropertyKey getCustomActions() {
        return n.x;
    }

    public final SemanticsPropertyKey getCutText() {
        return n.r;
    }

    public final SemanticsPropertyKey getDismiss() {
        return n.v;
    }

    public final SemanticsPropertyKey getExpand() {
        return n.t;
    }

    public final SemanticsPropertyKey getGetScrollViewportLength() {
        return n.C;
    }

    public final SemanticsPropertyKey getGetTextLayoutResult() {
        return n.a;
    }

    public final SemanticsPropertyKey getInsertTextAtCursor() {
        return n.n;
    }

    public final SemanticsPropertyKey getOnAutofillText$ui_release() {
        return n.g;
    }

    public final SemanticsPropertyKey getOnClick() {
        return n.b;
    }

    public final SemanticsPropertyKey getOnImeAction() {
        return n.o;
    }

    public final SemanticsPropertyKey getOnLongClick() {
        return n.c;
    }

    public final SemanticsPropertyKey getPageDown() {
        return n.A;
    }

    public final SemanticsPropertyKey getPageLeft() {
        return n.z;
    }

    public final SemanticsPropertyKey getPageRight() {
        return n.B;
    }

    public final SemanticsPropertyKey getPageUp() {
        return n.y;
    }

    public final SemanticsPropertyKey getPasteText() {
        return n.s;
    }

    public final SemanticsPropertyKey getPerformImeAction() {
        return n.p;
    }

    @f
    public static void getPerformImeAction$annotations() {
    }

    public final SemanticsPropertyKey getRequestFocus() {
        return n.w;
    }

    public final SemanticsPropertyKey getScrollBy() {
        return n.d;
    }

    public final SemanticsPropertyKey getScrollByOffset() {
        return n.e;
    }

    public final SemanticsPropertyKey getScrollToIndex() {
        return n.f;
    }

    public final SemanticsPropertyKey getSetProgress() {
        return n.h;
    }

    public final SemanticsPropertyKey getSetSelection() {
        return n.i;
    }

    public final SemanticsPropertyKey getSetText() {
        return n.j;
    }

    public final SemanticsPropertyKey getSetTextSubstitution() {
        return n.k;
    }

    public final SemanticsPropertyKey getShowTextSubstitution() {
        return n.l;
    }
}

