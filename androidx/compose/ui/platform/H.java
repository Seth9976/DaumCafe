package androidx.compose.ui.platform;

import Z7.B;
import android.graphics.Rect;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class h extends b {
    public static final int $stable;
    public static final g Companion;
    public a0 c;
    public SemanticsNode d;
    public static h e;
    public static final ResolvedTextDirection f;
    public static final ResolvedTextDirection g;

    static {
        h.Companion = new g(null);
        h.$stable = 8;
        h.f = ResolvedTextDirection.Rtl;
        h.g = ResolvedTextDirection.Ltr;
    }

    public h(s s0) {
        super();
        new Rect();
    }

    public static final h access$getPageInstance$cp() {
        return h.e;
    }

    public static final void access$setPageInstance$cp(h h0) {
        h.e = h0;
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
        a0 a00;
        int v2;
        int v1;
        if(this.b().length() <= 0) {
            return null;
        }
        if(v >= this.b().length()) {
            return null;
        }
        try {
            SemanticsNode semanticsNode0 = this.d;
            if(semanticsNode0 == null) {
                A.throwUninitializedPropertyAccessException("node");
                semanticsNode0 = null;
            }
            v1 = Math.round(semanticsNode0.getBoundsInRoot().getHeight());
            v2 = B.coerceAtLeast(0, v);
            a00 = this.c;
        }
        catch(IllegalStateException unused_ex) {
            return null;
        }
        if(a00 == null) {
            A.throwUninitializedPropertyAccessException("layoutResult");
            a00 = null;
        }
        int v3 = a00.getLineForOffset(v2);
        a0 a01 = this.c;
        if(a01 == null) {
            A.throwUninitializedPropertyAccessException("layoutResult");
            a01 = null;
        }
        float f = a01.getLineTop(v3) + ((float)v1);
        a0 a02 = this.c;
        if(a02 == null) {
            A.throwUninitializedPropertyAccessException("layoutResult");
            a02 = null;
        }
        a0 a03 = this.c;
        if(a03 == null) {
            A.throwUninitializedPropertyAccessException("layoutResult");
            a03 = null;
        }
        if(f < a02.getLineTop(a03.getLineCount() - 1)) {
            a0 a04 = this.c;
            if(a04 == null) {
                A.throwUninitializedPropertyAccessException("layoutResult");
                throw new NullPointerException();
            }
            return this.a(v2, this.c(a04.getLineForVerticalPosition(f) - 1, h.g) + 1);
        }
        a0 a05 = this.c;
        if(a05 == null) {
            A.throwUninitializedPropertyAccessException("layoutResult");
            throw new NullPointerException();
        }
        return this.a(v2, this.c(a05.getLineCount() - 1, h.g) + 1);
    }

    public final void initialize(String s, a0 a00, SemanticsNode semanticsNode0) {
        this.a = s;
        this.c = a00;
        this.d = semanticsNode0;
    }

    @Override  // androidx.compose.ui.platform.b
    public int[] preceding(int v) {
        int v4;
        int v1;
        a0 a00 = null;
        if(this.b().length() <= 0) {
            return null;
        }
        if(v <= 0) {
            return null;
        }
        try {
            SemanticsNode semanticsNode0 = this.d;
            if(semanticsNode0 == null) {
                A.throwUninitializedPropertyAccessException("node");
                semanticsNode0 = null;
            }
            v1 = Math.round(semanticsNode0.getBoundsInRoot().getHeight());
        }
        catch(IllegalStateException unused_ex) {
            return null;
        }
        int v2 = B.coerceAtMost(this.b().length(), v);
        a0 a01 = this.c;
        if(a01 == null) {
            A.throwUninitializedPropertyAccessException("layoutResult");
            a01 = null;
        }
        int v3 = a01.getLineForOffset(v2);
        a0 a02 = this.c;
        if(a02 == null) {
            A.throwUninitializedPropertyAccessException("layoutResult");
            a02 = null;
        }
        float f = a02.getLineTop(v3) - ((float)v1);
        if(f > 0.0f) {
            a0 a03 = this.c;
            if(a03 == null) {
                A.throwUninitializedPropertyAccessException("layoutResult");
            }
            else {
                a00 = a03;
            }
            v4 = a00.getLineForVerticalPosition(f);
        }
        else {
            v4 = 0;
        }
        if(v2 == this.b().length() && v4 < v3) {
            ++v4;
        }
        return this.a(this.c(v4, h.f), v2);
    }
}

