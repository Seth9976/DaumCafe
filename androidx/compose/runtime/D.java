package androidx.compose.runtime;

import B.e;

public final class d {
    public static final int $stable = 8;
    public int a;

    public d(int v) {
        super();
        this.a = v;
    }

    public final int getLocation$runtime_release() {
        return this.a;
    }

    public final boolean getValid() {
        return this.a != 0x80000000;
    }

    public final void setLocation$runtime_release(int v) {
        this.a = v;
    }

    public final int toIndexFor(C1 c10) {
        return c10.anchorIndex(this);
    }

    public final int toIndexFor(x1 x10) {
        return x10.anchorIndex(this);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append("{ location = ");
        return e.l(this.a, " }", stringBuilder0);
    }
}

