package androidx.compose.ui.platform;

import java.text.BreakIterator;
import java.util.Locale;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class m extends b {
    public static final int $stable;
    public static final l Companion;
    public final BreakIterator c;
    public static m d;

    static {
        m.Companion = new l(null);
        m.$stable = 8;
    }

    public m(Locale locale0, s s0) {
        super();
        this.c = BreakIterator.getWordInstance(locale0);
    }

    public static final m access$getInstance$cp() {
        return m.d;
    }

    public static final void access$setInstance$cp(m m0) {
        m.d = m0;
    }

    // 去混淆评级： 低(30)
    public final boolean c(int v) {
        return v > 0 && this.d(v - 1) && (v == this.b().length() || !this.d(v));
    }

    public final boolean d(int v) {
        return v < 0 || v >= this.b().length() ? false : Character.isLetterOrDigit(this.b().codePointAt(v));
    }

    @Override  // androidx.compose.ui.platform.b
    public int[] following(int v) {
        if(this.b().length() <= 0) {
            return null;
        }
        if(v >= this.b().length()) {
            return null;
        }
        if(v < 0) {
            v = 0;
        }
        while(!this.d(v) && (!this.d(v) || v != 0 && this.d(v - 1))) {
            BreakIterator breakIterator0 = this.c;
            if(breakIterator0 == null) {
                A.throwUninitializedPropertyAccessException("impl");
                breakIterator0 = null;
            }
            v = breakIterator0.following(v);
            if(v == -1) {
                return null;
            }
            if(false) {
                break;
            }
        }
        BreakIterator breakIterator1 = this.c;
        if(breakIterator1 == null) {
            A.throwUninitializedPropertyAccessException("impl");
            breakIterator1 = null;
        }
        int v1 = breakIterator1.following(v);
        return v1 == -1 || !this.c(v1) ? null : this.a(v, v1);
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
        while(v > 0 && !this.d(v - 1) && !this.c(v)) {
            BreakIterator breakIterator0 = this.c;
            if(breakIterator0 == null) {
                A.throwUninitializedPropertyAccessException("impl");
                breakIterator0 = null;
            }
            v = breakIterator0.preceding(v);
            if(v == -1) {
                return null;
            }
            if(false) {
                break;
            }
        }
        BreakIterator breakIterator1 = this.c;
        if(breakIterator1 == null) {
            A.throwUninitializedPropertyAccessException("impl");
            breakIterator1 = null;
        }
        int v2 = breakIterator1.preceding(v);
        return v2 == -1 || !this.d(v2) || v2 != 0 && this.d(v2 - 1) ? null : this.a(v2, v);
    }
}

