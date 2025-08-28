package dev.chrisbanes.haze;

import androidx.compose.ui.v;
import kotlin.jvm.internal.A;

public abstract class g extends v {
    public static final int $stable = 8;
    public h o;
    public j p;

    public g(h h0, j j0) {
        A.checkNotNullParameter(h0, "state");
        A.checkNotNullParameter(j0, "style");
        super();
        this.o = h0;
        this.p = j0;
    }

    public final h getState() {
        return this.o;
    }

    public final j getStyle() {
        return this.p;
    }

    public void onUpdate() {
    }

    public final void setState(h h0) {
        A.checkNotNullParameter(h0, "<set-?>");
        this.o = h0;
    }

    public final void setStyle(j j0) {
        A.checkNotNullParameter(j0, "<set-?>");
        this.p = j0;
    }
}

