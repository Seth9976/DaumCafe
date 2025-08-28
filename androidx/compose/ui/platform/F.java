package androidx.compose.ui.platform;

import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f extends b {
    public static final int $stable;
    public static final e Companion;
    public a0 c;
    public static f d;
    public static final ResolvedTextDirection e;
    public static final ResolvedTextDirection f;

    static {
        f.Companion = new e(null);
        f.$stable = 8;
        f.e = ResolvedTextDirection.Rtl;
        f.f = ResolvedTextDirection.Ltr;
    }

    public f(s s0) {
        super();
    }

    public static final f access$getLineInstance$cp() {
        return f.d;
    }

    public static final void access$setLineInstance$cp(f f0) {
        f.d = f0;
    }

    public final int c(int v, ResolvedTextDirection resolvedTextDirection0) {
        a0 a00 = this.c;
        if(a00 == null) {
            A.throwUninitializedPropertyAccessException("layoutResult");
            a00 = null;
        }
        int v1 = a00.getLineStart(v);
        a0 a01 = this.c;
        if(a01 == null) {
            A.throwUninitializedPropertyAccessException("layoutResult");
            a01 = null;
        }
        if(resolvedTextDirection0 != a01.getParagraphDirection(v1)) {
            a0 a02 = this.c;
            if(a02 == null) {
                A.throwUninitializedPropertyAccessException("layoutResult");
                throw new NullPointerException();
            }
            return a02.getLineStart(v);
        }
        a0 a03 = this.c;
        if(a03 == null) {
            A.throwUninitializedPropertyAccessException("layoutResult");
            a03 = null;
        }
        return a0.getLineEnd$default(a03, v, false, 2, null) - 1;
    }

    @Override  // androidx.compose.ui.platform.b
    public int[] following(int v) {
        int v1;
        if(this.b().length() <= 0) {
            return null;
        }
        if(v >= this.b().length()) {
            return null;
        }
        ResolvedTextDirection resolvedTextDirection0 = f.e;
        if(v < 0) {
            a0 a00 = this.c;
            if(a00 == null) {
                A.throwUninitializedPropertyAccessException("layoutResult");
                a00 = null;
            }
            v1 = a00.getLineForOffset(0);
        }
        else {
            a0 a01 = this.c;
            if(a01 == null) {
                A.throwUninitializedPropertyAccessException("layoutResult");
                a01 = null;
            }
            int v2 = a01.getLineForOffset(v);
            v1 = this.c(v2, resolvedTextDirection0) == v ? v2 : v2 + 1;
        }
        a0 a02 = this.c;
        if(a02 == null) {
            A.throwUninitializedPropertyAccessException("layoutResult");
            a02 = null;
        }
        return v1 < a02.getLineCount() ? this.a(this.c(v1, resolvedTextDirection0), this.c(v1, f.f) + 1) : null;
    }

    public final void initialize(String s, a0 a00) {
        this.a = s;
        this.c = a00;
    }

    @Override  // androidx.compose.ui.platform.b
    public int[] preceding(int v) {
        int v2;
        if(this.b().length() <= 0) {
            return null;
        }
        if(v <= 0) {
            return null;
        }
        int v1 = this.b().length();
        ResolvedTextDirection resolvedTextDirection0 = f.f;
        if(v > v1) {
            a0 a00 = this.c;
            if(a00 == null) {
                A.throwUninitializedPropertyAccessException("layoutResult");
                a00 = null;
            }
            v2 = a00.getLineForOffset(this.b().length());
            return v2 >= 0 ? this.a(this.c(v2, f.e), this.c(v2, resolvedTextDirection0) + 1) : null;
        }
        a0 a01 = this.c;
        if(a01 == null) {
            A.throwUninitializedPropertyAccessException("layoutResult");
            a01 = null;
        }
        int v3 = a01.getLineForOffset(v);
        v2 = this.c(v3, resolvedTextDirection0) + 1 == v ? v3 : v3 - 1;
        return v2 >= 0 ? this.a(this.c(v2, f.e), this.c(v2, resolvedTextDirection0) + 1) : null;
    }
}

