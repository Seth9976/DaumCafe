package androidx.compose.ui.node;

import java.util.Comparator;
import kotlin.jvm.internal.A;

public final class R0 implements Comparator {
    public static final R0 INSTANCE;

    static {
        R0.INSTANCE = new R0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public int compare(LayoutNode layoutNode0, LayoutNode layoutNode1) {
        int v = A.compare(layoutNode1.getDepth$ui_release(), layoutNode0.getDepth$ui_release());
        return v == 0 ? A.compare(layoutNode0.hashCode(), layoutNode1.hashCode()) : v;
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((LayoutNode)object0), ((LayoutNode)object1));
    }
}

