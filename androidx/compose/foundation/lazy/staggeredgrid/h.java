package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.animation.core.H;
import androidx.compose.animation.core.a1;
import androidx.compose.animation.core.f;
import androidx.compose.ui.w;
import g0.u;

public interface h {
    w animateItem(w arg1, H arg2, H arg3, H arg4);

    static w animateItem$default(h h0, w w0, H h1, H h2, H h3, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateItem");
        }
        if((v & 1) != 0) {
            h1 = f.spring$default(0.0f, 400.0f, null, 5, null);
        }
        if((v & 2) != 0) {
            h2 = f.spring$default(0.0f, 400.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 1, null);
        }
        if((v & 4) != 0) {
            h3 = f.spring$default(0.0f, 400.0f, null, 5, null);
        }
        return ((i)h0).animateItem(w0, h1, h2, h3);
    }

    @kotlin.f
    default w animateItemPlacement(w w0, H h0) {
        return ((i)this).animateItem(w0, null, h0, null);
    }

    static w animateItemPlacement$default(h h0, w w0, H h1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateItemPlacement");
        }
        if((v & 1) != 0) {
            h1 = f.spring$default(0.0f, 400.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 1, null);
        }
        return ((i)h0).animateItemPlacement(w0, h1);
    }
}

