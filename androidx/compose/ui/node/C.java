package androidx.compose.ui.node;

import U7.l;
import androidx.compose.ui.v;
import kotlin.jvm.internal.A;

public abstract class c {
    public static final b a;
    public static final l b;
    public static final l c;

    static {
        c.a = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
        c.b = BackwardsCompatNodeKt.onDrawCacheReadsChanged.1.INSTANCE;
        c.c = BackwardsCompatNodeKt.updateModifierLocalConsumer.1.INSTANCE;
    }

    public static final b access$getDetachedModifierLocalReadScope$p() {
        return c.a;
    }

    public static final l access$getOnDrawCacheReadsChanged$p() {
        return c.b;
    }

    public static final l access$getUpdateModifierLocalConsumer$p() {
        return c.c;
    }

    public static final boolean access$isChainUpdate(BackwardsCompatNode backwardsCompatNode0) {
        v v0 = k.requireLayoutNode(backwardsCompatNode0).getNodes$ui_release().getTail$ui_release();
        A.checkNotNull(v0, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return ((i1)v0).getAttachHasBeenRun();
    }
}

