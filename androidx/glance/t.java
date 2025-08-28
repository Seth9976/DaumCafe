package androidx.glance;

import androidx.glance.text.m;

public abstract class t implements n {
    public static final int $stable = 8;
    public String a;
    public m b;
    public int c;

    public t() {
        super();
        this.a = "";
        this.c = 0x7FFFFFFF;
    }

    @Override  // androidx.glance.n
    public abstract n copy();

    public final int getMaxLines() {
        return this.c;
    }

    @Override  // androidx.glance.n
    public abstract y getModifier();

    public final m getStyle() {
        return this.b;
    }

    public final String getText() {
        return this.a;
    }

    public final void setMaxLines(int v) {
        this.c = v;
    }

    @Override  // androidx.glance.n
    public abstract void setModifier(y arg1);

    public final void setStyle(m m0) {
        this.b = m0;
    }

    public final void setText(String s) {
        this.a = s;
    }
}

