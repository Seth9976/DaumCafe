package androidx.compose.ui.node;

import androidx.compose.ui.contentcapture.a;
import g0.e;
import g0.g;

public abstract class a0 {
    public static final e a;

    static {
        a0.a = g.Density$default(1.0f, 0.0f, 2, null);
    }

    public static final e access$getDefaultDensity$p() {
        return a0.a;
    }

    public static final void add(LayoutNode layoutNode0, LayoutNode layoutNode1) {
        layoutNode0.insertAt$ui_release(layoutNode0.getChildren$ui_release().size(), layoutNode1);
    }

    public static final X0 requireOwner(LayoutNode layoutNode0) {
        X0 x00 = layoutNode0.getOwner$ui_release();
        if(x00 == null) {
            throw a.y("LayoutNode should be attached to an owner");
        }
        return x00;
    }
}

