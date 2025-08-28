package androidx.compose.ui.platform;

import java.text.BreakIterator;
import java.util.Locale;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d extends b {
    public static final int $stable;
    public static final c Companion;
    public final BreakIterator c;
    public static d d;

    static {
        d.Companion = new c(null);
        d.$stable = 8;
    }

    public d(Locale locale0, s s0) {
        super();
        this.c = BreakIterator.getCharacterInstance(locale0);
    }

    public static final d access$getInstance$cp() {
        return d.d;
    }

    public static final void access$setInstance$cp(d d0) {
        d.d = d0;
    }

    @Override  // androidx.compose.ui.platform.b
    public int[] following(int v) {
        int v1 = this.b().length();
        if(v1 <= 0) {
            return null;
        }
        if(v >= v1) {
            return null;
        }
        if(v < 0) {
            v = 0;
        }
        while(true) {
            BreakIterator breakIterator0 = this.c;
            if(breakIterator0 == null) {
                A.throwUninitializedPropertyAccessException("impl");
                breakIterator0 = null;
            }
            if(breakIterator0.isBoundary(v)) {
                break;
            }
            BreakIterator breakIterator1 = this.c;
            if(breakIterator1 == null) {
                A.throwUninitializedPropertyAccessException("impl");
                breakIterator1 = null;
            }
            v = breakIterator1.following(v);
            if(v == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.c;
        if(breakIterator2 == null) {
            A.throwUninitializedPropertyAccessException("impl");
            breakIterator2 = null;
        }
        int v2 = breakIterator2.following(v);
        return v2 == -1 ? null : this.a(v, v2);
    }

    @Override  // androidx.compose.ui.platform.b
    public void initialize(String s) {
        super.initialize(s);
        BreakIterator breakIterator0 = this.c;
        if(breakIterator0 == null) {
            A.throwUninitializedPropertyAccessException("impl");
            breakIterator0 = null;
        }
        breakIterator0.setText(s);
    }

    @Override  // androidx.compose.ui.platform.b
    public int[] preceding(int v) {
        int v1 = this.b().length();
        if(v1 <= 0) {
            return null;
        }
        if(v <= 0) {
            return null;
        }
        if(v > v1) {
            v = v1;
        }
        while(true) {
            BreakIterator breakIterator0 = this.c;
            if(breakIterator0 == null) {
                A.throwUninitializedPropertyAccessException("impl");
                breakIterator0 = null;
            }
            if(breakIterator0.isBoundary(v)) {
                break;
            }
            BreakIterator breakIterator1 = this.c;
            if(breakIterator1 == null) {
                A.throwUninitializedPropertyAccessException("impl");
                breakIterator1 = null;
            }
            v = breakIterator1.preceding(v);
            if(v == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.c;
        if(breakIterator2 == null) {
            A.throwUninitializedPropertyAccessException("impl");
            breakIterator2 = null;
        }
        int v2 = breakIterator2.preceding(v);
        return v2 == -1 ? null : this.a(v2, v);
    }
}

