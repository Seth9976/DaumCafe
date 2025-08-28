package dev.chrisbanes.haze;

import O.j;
import android.view.View;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.i;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.A;

public abstract class k {
    public static final ThreadLocal a;

    static {
        k.a = new ThreadLocal();
    }

    public static final long calculateWindowOffset(h h0) {
        A.checkNotNullParameter(h0, "<this>");
        ThreadLocal threadLocal0 = k.a;
        Object object0 = threadLocal0.get();
        if(object0 == null) {
            object0 = new int[2];
            threadLocal0.set(object0);
        }
        ((View)i.currentValueOf(h0, AndroidCompositionLocals_androidKt.getLocalView())).getRootView().getLocationOnScreen(((int[])object0));
        return j.Offset(((int[])object0)[0], ((int[])object0)[1]);
    }

    public static final g createHazeNode(dev.chrisbanes.haze.h h0, dev.chrisbanes.haze.j j0) {
        A.checkNotNullParameter(h0, "state");
        A.checkNotNullParameter(j0, "style");
        return new AndroidHazeNode(h0, j0);
    }
}

