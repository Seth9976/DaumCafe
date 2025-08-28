package androidx.compose.ui.node;

import U7.a;
import U7.p;

public final class f {
    public static final f a;
    public static final a b;
    public static final a c;
    public static final p d;
    public static final p e;
    public static final p f;
    public static final p g;
    public static final p h;
    public static final p i;
    public static final p j;

    static {
        f.a = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        f.b = LayoutNode.Companion.getConstructor$ui_release();
        f.c = ComposeUiNode.Companion.VirtualConstructor.1.INSTANCE;
        f.d = ComposeUiNode.Companion.SetModifier.1.INSTANCE;
        f.e = ComposeUiNode.Companion.SetDensity.1.INSTANCE;
        f.f = ComposeUiNode.Companion.SetResolvedCompositionLocals.1.INSTANCE;
        f.g = ComposeUiNode.Companion.SetMeasurePolicy.1.INSTANCE;
        f.h = ComposeUiNode.Companion.SetLayoutDirection.1.INSTANCE;
        f.i = ComposeUiNode.Companion.SetViewConfiguration.1.INSTANCE;
        f.j = ComposeUiNode.Companion.SetCompositeKeyHash.1.INSTANCE;
    }

    public final a getConstructor() {
        return f.b;
    }

    public final p getSetCompositeKeyHash() {
        return f.j;
    }

    public static void getSetCompositeKeyHash$annotations() {
    }

    public final p getSetDensity() {
        return f.e;
    }

    public final p getSetLayoutDirection() {
        return f.h;
    }

    public final p getSetMeasurePolicy() {
        return f.g;
    }

    public final p getSetModifier() {
        return f.d;
    }

    public final p getSetResolvedCompositionLocals() {
        return f.f;
    }

    public final p getSetViewConfiguration() {
        return f.i;
    }

    public final a getVirtualConstructor() {
        return f.c;
    }
}

