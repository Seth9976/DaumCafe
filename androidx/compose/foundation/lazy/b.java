package androidx.compose.foundation.lazy;

import androidx.compose.animation.core.H;
import androidx.compose.animation.core.a1;
import androidx.compose.animation.core.f;
import androidx.compose.ui.w;
import g0.u;

public interface b {
    static w access$animateItem$jd(b b0, w w0, H h0, H h1, H h2) {
        return b0.super.animateItem(w0, h0, h1, h2);
    }

    static w access$animateItemPlacement$jd(b b0, w w0, H h0) {
        return b0.super.animateItemPlacement(w0, h0);
    }

    default w animateItem(w w0, H h0, H h1, H h2) {
        return w0;
    }

    static w animateItem$default(b b0, w w0, H h0, H h1, H h2, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateItem");
        }
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, null, 5, null);
        }
        if((v & 2) != 0) {
            h1 = f.spring$default(0.0f, 400.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 1, null);
        }
        if((v & 4) != 0) {
            h2 = f.spring$default(0.0f, 400.0f, null, 5, null);
        }
        return ((c)b0).animateItem(w0, h0, h1, h2);
    }

    @kotlin.f
    default w animateItemPlacement(w w0, H h0) {
        return ((c)this).animateItem(w0, null, h0, null);
    }

    static w animateItemPlacement$default(b b0, w w0, H h0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateItemPlacement");
        }
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 1, null);
        }
        return ((c)b0).animateItemPlacement(w0, h0);
    }

    w fillParentMaxHeight(w arg1, float arg2);

    static w fillParentMaxHeight$default(b b0, w w0, float f, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxHeight");
        }
        if((v & 1) != 0) {
            f = 1.0f;
        }
        return ((c)b0).fillParentMaxHeight(w0, f);
    }

    w fillParentMaxSize(w arg1, float arg2);

    static w fillParentMaxSize$default(b b0, w w0, float f, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxSize");
        }
        if((v & 1) != 0) {
            f = 1.0f;
        }
        return ((c)b0).fillParentMaxSize(w0, f);
    }

    w fillParentMaxWidth(w arg1, float arg2);

    static w fillParentMaxWidth$default(b b0, w w0, float f, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxWidth");
        }
        if((v & 1) != 0) {
            f = 1.0f;
        }
        return ((c)b0).fillParentMaxWidth(w0, f);
    }
}

