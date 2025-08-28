package androidx.compose.ui.semantics;

import kotlin.f;

public final class u {
    public static final int $stable;
    public static final SemanticsPropertyKey A;
    public static final SemanticsPropertyKey B;
    public static final SemanticsPropertyKey C;
    public static final SemanticsPropertyKey D;
    public static final SemanticsPropertyKey E;
    public static final SemanticsPropertyKey F;
    public static final SemanticsPropertyKey G;
    public static final SemanticsPropertyKey H;
    public static final SemanticsPropertyKey I;
    public static final u INSTANCE;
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
        u.INSTANCE = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
        u.a = SemanticsPropertiesKt.AccessibilityKey("ContentDescription", SemanticsProperties.ContentDescription.1.INSTANCE);
        u.b = SemanticsPropertiesKt.AccessibilityKey("StateDescription");
        u.c = SemanticsPropertiesKt.AccessibilityKey("ProgressBarRangeInfo");
        u.d = SemanticsPropertiesKt.AccessibilityKey("PaneTitle", SemanticsProperties.PaneTitle.1.INSTANCE);
        u.e = SemanticsPropertiesKt.AccessibilityKey("SelectableGroup");
        u.f = SemanticsPropertiesKt.AccessibilityKey("CollectionInfo");
        u.g = SemanticsPropertiesKt.AccessibilityKey("CollectionItemInfo");
        u.h = SemanticsPropertiesKt.AccessibilityKey("Heading");
        u.i = SemanticsPropertiesKt.AccessibilityKey("Disabled");
        u.j = SemanticsPropertiesKt.AccessibilityKey("LiveRegion");
        u.k = SemanticsPropertiesKt.AccessibilityKey("Focused");
        u.l = SemanticsPropertiesKt.AccessibilityKey("IsTraversalGroup");
        u.m = new SemanticsPropertyKey("InvisibleToUser", SemanticsProperties.InvisibleToUser.1.INSTANCE);
        u.n = new SemanticsPropertyKey("ContentType", SemanticsProperties.ContentType.1.INSTANCE);
        u.o = new SemanticsPropertyKey("ContentDataType", SemanticsProperties.ContentDataType.1.INSTANCE);
        u.p = SemanticsPropertiesKt.AccessibilityKey("TraversalIndex", SemanticsProperties.TraversalIndex.1.INSTANCE);
        u.q = SemanticsPropertiesKt.AccessibilityKey("HorizontalScrollAxisRange");
        u.r = SemanticsPropertiesKt.AccessibilityKey("VerticalScrollAxisRange");
        u.s = SemanticsPropertiesKt.AccessibilityKey("IsPopup", SemanticsProperties.IsPopup.1.INSTANCE);
        u.t = SemanticsPropertiesKt.AccessibilityKey("IsDialog", SemanticsProperties.IsDialog.1.INSTANCE);
        u.u = SemanticsPropertiesKt.AccessibilityKey("Role", SemanticsProperties.Role.1.INSTANCE);
        u.v = new SemanticsPropertyKey("TestTag", false, SemanticsProperties.TestTag.1.INSTANCE);
        u.w = SemanticsPropertiesKt.AccessibilityKey("Text", SemanticsProperties.Text.1.INSTANCE);
        u.x = new SemanticsPropertyKey("TextSubstitution", null, 2, null);
        u.y = new SemanticsPropertyKey("IsShowingTextSubstitution", null, 2, null);
        u.z = SemanticsPropertiesKt.AccessibilityKey("EditableText");
        u.A = SemanticsPropertiesKt.AccessibilityKey("TextSelectionRange");
        u.B = SemanticsPropertiesKt.AccessibilityKey("ImeAction");
        u.C = SemanticsPropertiesKt.AccessibilityKey("Selected");
        u.D = SemanticsPropertiesKt.AccessibilityKey("ToggleableState");
        u.E = SemanticsPropertiesKt.AccessibilityKey("Password");
        u.F = SemanticsPropertiesKt.AccessibilityKey("Error");
        u.G = new SemanticsPropertyKey("IndexForKey", null, 2, null);
        u.H = new SemanticsPropertyKey("IsEditable", null, 2, null);
        u.I = new SemanticsPropertyKey("MaxTextLength", null, 2, null);
        u.$stable = 8;
    }

    public final SemanticsPropertyKey getCollectionInfo() {
        return u.f;
    }

    public final SemanticsPropertyKey getCollectionItemInfo() {
        return u.g;
    }

    public final SemanticsPropertyKey getContentDataType$ui_release() {
        return u.o;
    }

    public final SemanticsPropertyKey getContentDescription() {
        return u.a;
    }

    public final SemanticsPropertyKey getContentType$ui_release() {
        return u.n;
    }

    public final SemanticsPropertyKey getDisabled() {
        return u.i;
    }

    public final SemanticsPropertyKey getEditableText() {
        return u.z;
    }

    public final SemanticsPropertyKey getError() {
        return u.F;
    }

    public final SemanticsPropertyKey getFocused() {
        return u.k;
    }

    public final SemanticsPropertyKey getHeading() {
        return u.h;
    }

    public final SemanticsPropertyKey getHorizontalScrollAxisRange() {
        return u.q;
    }

    public final SemanticsPropertyKey getImeAction() {
        return u.B;
    }

    public final SemanticsPropertyKey getIndexForKey() {
        return u.G;
    }

    public final SemanticsPropertyKey getInvisibleToUser() {
        return u.m;
    }

    public final SemanticsPropertyKey getIsContainer() {
        return u.l;
    }

    @f
    public static void getIsContainer$annotations() {
    }

    public final SemanticsPropertyKey getIsDialog() {
        return u.t;
    }

    public final SemanticsPropertyKey getIsEditable() {
        return u.H;
    }

    public final SemanticsPropertyKey getIsPopup() {
        return u.s;
    }

    public final SemanticsPropertyKey getIsShowingTextSubstitution() {
        return u.y;
    }

    public final SemanticsPropertyKey getIsTraversalGroup() {
        return u.l;
    }

    public final SemanticsPropertyKey getLiveRegion() {
        return u.j;
    }

    public final SemanticsPropertyKey getMaxTextLength() {
        return u.I;
    }

    public final SemanticsPropertyKey getPaneTitle() {
        return u.d;
    }

    public final SemanticsPropertyKey getPassword() {
        return u.E;
    }

    public final SemanticsPropertyKey getProgressBarRangeInfo() {
        return u.c;
    }

    public final SemanticsPropertyKey getRole() {
        return u.u;
    }

    public final SemanticsPropertyKey getSelectableGroup() {
        return u.e;
    }

    public final SemanticsPropertyKey getSelected() {
        return u.C;
    }

    public final SemanticsPropertyKey getStateDescription() {
        return u.b;
    }

    public final SemanticsPropertyKey getTestTag() {
        return u.v;
    }

    public final SemanticsPropertyKey getText() {
        return u.w;
    }

    public final SemanticsPropertyKey getTextSelectionRange() {
        return u.A;
    }

    public final SemanticsPropertyKey getTextSubstitution() {
        return u.x;
    }

    public final SemanticsPropertyKey getToggleableState() {
        return u.D;
    }

    public final SemanticsPropertyKey getTraversalIndex() {
        return u.p;
    }

    public final SemanticsPropertyKey getVerticalScrollAxisRange() {
        return u.r;
    }
}

