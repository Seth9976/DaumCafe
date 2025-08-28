package F0;

import java.util.Locale;

public final class a {
    public final boolean a;
    public int b;
    public m c;

    public a() {
        super();
        this.a = u.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        this.c = c.d;
        this.b = 2;
    }

    public a(Locale locale0) {
        super();
        this.a = u.getLayoutDirectionFromLocale(locale0) == 1;
        this.c = c.d;
        this.b = 2;
    }

    public a(boolean z) {
        super();
        this.a = z;
        this.c = c.d;
        this.b = 2;
    }

    public c build() {
        if(this.b == 2 && this.c == c.d) {
            return this.a ? c.h : c.g;
        }
        return new c(this.a, this.b, this.c);
    }

    public a setTextDirectionHeuristic(m m0) {
        this.c = m0;
        return this;
    }

    public a stereoReset(boolean z) {
        if(z) {
            this.b |= 2;
            return this;
        }
        this.b &= -3;
        return this;
    }
}

