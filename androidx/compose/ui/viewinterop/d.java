package androidx.compose.ui.viewinterop;

import O.i;
import android.view.View;
import androidx.compose.ui.input.nestedscroll.e;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.node.LayoutNode;

public abstract class d {
    public static final c a;

    static {
        d.a = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final c access$getNoOpScrollConnection$p() {
        return d.a;
    }

    public static final void access$layoutAccordingTo(View view0, LayoutNode layoutNode0) {
        long v = O.positionInRoot(layoutNode0.getCoordinates());
        int v1 = Math.round(i.getX-impl(v));
        int v2 = Math.round(i.getY-impl(v));
        view0.layout(v1, v2, view0.getMeasuredWidth() + v1, view0.getMeasuredHeight() + v2);
    }

    public static final float access$toComposeOffset(int v) [...] // Inlined contents

    public static final float access$toComposeVelocity(float f) [...] // Inlined contents

    public static final int access$toNestedScrollSource(int v) {
        return v == 0 ? e.Companion.getUserInput-WNlRxjI() : e.Companion.getSideEffect-WNlRxjI();
    }
}

