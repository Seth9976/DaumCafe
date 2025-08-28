package androidx.glance.text;

import androidx.glance.n;
import androidx.glance.t;
import androidx.glance.y;

public final class a extends t {
    public static final int $stable = 8;
    public y d;

    public a() {
        super();
        this.d = y.Companion;
    }

    @Override  // androidx.glance.t
    public n copy() {
        n n0 = new a();
        ((a)n0).setModifier(this.getModifier());
        ((t)n0).setText(this.getText());
        ((t)n0).setStyle(this.getStyle());
        ((t)n0).setMaxLines(this.getMaxLines());
        return n0;
    }

    @Override  // androidx.glance.t
    public y getModifier() {
        return this.d;
    }

    @Override  // androidx.glance.t
    public void setModifier(y y0) {
        this.d = y0;
    }

    @Override
    public String toString() {
        return "EmittableText(" + this.getText() + ", style=" + this.getStyle() + ", modifier=" + this.getModifier() + ", maxLines=" + this.getMaxLines() + ')';
    }
}

