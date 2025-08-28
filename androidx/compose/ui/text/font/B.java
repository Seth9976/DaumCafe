package androidx.compose.ui.text.font;

import kotlin.f;
import kotlin.jvm.internal.s;

public abstract class b implements q {
    public static final int $stable;
    public final int a;
    public final a b;
    public final P c;

    public b(int v, a a0, P p0, s s0) {
        super();
        this.a = v;
        this.b = a0;
        this.c = p0;
    }

    @f
    public b(int v, a a0, s s0) {
        this(v, a0, new P(new L[0]), null);
    }

    @Override  // androidx.compose.ui.text.font.q
    public final int getLoadingStrategy-PKNRLFQ() {
        return this.a;
    }

    @Override  // androidx.compose.ui.text.font.q
    public abstract int getStyle-_-LCdwA();

    public final a getTypefaceLoader() {
        return this.b;
    }

    public final P getVariationSettings() {
        return this.c;
    }

    @Override  // androidx.compose.ui.text.font.q
    public abstract T getWeight();
}

