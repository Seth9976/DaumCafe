package androidx.compose.ui.platform;

import androidx.compose.ui.node.Y0;
import androidx.compose.ui.semantics.m;
import java.util.List;

public final class m1 implements Y0 {
    public static final int $stable = 8;
    public final int b;
    public final List c;
    public Float d;
    public Float e;
    public m f;
    public m g;

    public m1(int v, List list0, Float float0, Float float1, m m0, m m1) {
        super();
        this.b = v;
        this.c = list0;
        this.d = float0;
        this.e = float1;
        this.f = m0;
        this.g = m1;
    }

    public final List getAllScopes() {
        return this.c;
    }

    public final m getHorizontalScrollAxisRange() {
        return this.f;
    }

    public final Float getOldXValue() {
        return this.d;
    }

    public final Float getOldYValue() {
        return this.e;
    }

    public final int getSemanticsNodeId() {
        return this.b;
    }

    public final m getVerticalScrollAxisRange() {
        return this.g;
    }

    @Override  // androidx.compose.ui.node.Y0
    public boolean isValidOwnerScope() {
        return this.c.contains(this);
    }

    public final void setHorizontalScrollAxisRange(m m0) {
        this.f = m0;
    }

    public final void setOldXValue(Float float0) {
        this.d = float0;
    }

    public final void setOldYValue(Float float0) {
        this.e = float0;
    }

    public final void setVerticalScrollAxisRange(m m0) {
        this.g = m0;
    }
}

