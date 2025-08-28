package androidx.compose.foundation.lazy;

import androidx.compose.animation.core.H;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D1;
import androidx.compose.ui.w;
import kotlin.f;

public final class c implements b {
    public static final int $stable;
    public final A0 a;
    public final A0 b;

    public c() {
        super();
        this.a = D1.mutableIntStateOf(0x7FFFFFFF);
        this.b = D1.mutableIntStateOf(0x7FFFFFFF);
    }

    @Override  // androidx.compose.foundation.lazy.b
    public w animateItem(w w0, H h0, H h1, H h2) {
        return h0 == null && h1 == null && h2 == null ? w0 : w0.then(new LazyLayoutAnimateItemElement(h0, h1, h2));
    }

    @Override  // androidx.compose.foundation.lazy.b
    @f
    public w animateItemPlacement(w w0, H h0) {
        return b.super.animateItemPlacement(w0, h0);
    }

    @Override  // androidx.compose.foundation.lazy.b
    public w fillParentMaxHeight(w w0, float f) {
        return w0.then(new ParentSizeElement(f, null, this.b, "fillParentMaxHeight", 2, null));
    }

    @Override  // androidx.compose.foundation.lazy.b
    public w fillParentMaxSize(w w0, float f) {
        return w0.then(new ParentSizeElement(f, this.a, this.b, "fillParentMaxSize"));
    }

    @Override  // androidx.compose.foundation.lazy.b
    public w fillParentMaxWidth(w w0, float f) {
        return w0.then(new ParentSizeElement(f, this.a, null, "fillParentMaxWidth", 4, null));
    }

    public final void setMaxSize(int v, int v1) {
        this.a.setIntValue(v);
        this.b.setIntValue(v1);
    }
}

