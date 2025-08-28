package androidx.compose.material.ripple;

import U7.a;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.foundation.interaction.m;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.node.j;
import kotlin.jvm.internal.A;

public abstract class q {
    public static final boolean a;

    static {
        q.a = A.areEqual(Build.DEVICE, "layoutlib");
    }

    public static final g access$createAndAttachRippleContainerIfNeeded(ViewGroup viewGroup0) {
        int v = viewGroup0.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = viewGroup0.getChildAt(v1);
            if(view0 instanceof g) {
                return (g)view0;
            }
        }
        g g0 = new g(viewGroup0.getContext());
        viewGroup0.addView(g0);
        return g0;
    }

    public static final ViewGroup access$findNearestViewGroup(View view0) {
        while(!(view0 instanceof ViewGroup)) {
            ViewParent viewParent0 = view0.getParent();
            if(!(viewParent0 instanceof View)) {
                throw new IllegalArgumentException(("Couldn\'t find a valid parent for " + view0 + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
            }
            view0 = viewParent0;
        }
        return (ViewGroup)view0;
    }

    public static final j createPlatformRippleNode-TDGSqEk(m m0, boolean z, float f, i0 i00, a a0) {
        return q.a ? new CommonRippleNode(m0, z, f, i00, a0, null) : new AndroidRippleNode(m0, z, f, i00, a0, null);
    }
}

