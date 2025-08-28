package androidx.compose.foundation.text.selection;

import O.j;
import U7.l;
import Z7.B;
import androidx.compose.foundation.text.I;
import androidx.compose.foundation.text.J;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.input.M;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class b {
    public static final int $stable = 0;
    public static final a Companion = null;
    public static final int NoCharacterFound = -1;
    public final i a;
    public final long b;
    public final a0 c;
    public final M d;
    public final V e;
    public long f;
    public i g;

    static {
        b.Companion = new a(null);
        b.$stable = 8;
    }

    public b(i i0, long v, a0 a00, M m0, V v1, s s0) {
        super();
        this.a = i0;
        this.b = v;
        this.c = a00;
        this.d = m0;
        this.e = v1;
        this.f = v;
        this.g = i0;
    }

    public final boolean a() {
        return (this.c == null ? null : this.c.getParagraphDirection(this.d.originalToTransformed(h0.getEnd-impl(this.f)))) != ResolvedTextDirection.Rtl;
    }

    public static b apply$default(b b0, Object object0, boolean z, l l0, int v, Object object1) {
        if(object1 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: apply");
        }
        if((v & 1) != 0) {
            z = true;
        }
        if(z) {
            b0.getState().resetCachedX();
        }
        if(b0.getText$foundation_release().length() > 0) {
            l0.invoke(object0);
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return (b)object0;
    }

    public final int b(a0 a00, int v) {
        M m0 = this.d;
        int v1 = m0.originalToTransformed(h0.getEnd-impl(this.f));
        V v2 = this.e;
        if(v2.getCachedX() == null) {
            v2.setCachedX(a00.getCursorRect(v1).getLeft());
        }
        int v3 = a00.getLineForOffset(v1) + v;
        if(v3 < 0) {
            return 0;
        }
        if(v3 >= a00.getLineCount()) {
            return this.getText$foundation_release().length();
        }
        float f = a00.getLineBottom(v3);
        Float float0 = v2.getCachedX();
        A.checkNotNull(float0);
        float f1 = float0.floatValue();
        return (!this.a() || f1 < a00.getLineRight(v3)) && (this.a() || f1 > a00.getLineLeft(v3)) ? m0.transformedToOriginal(a00.getOffsetForPosition-k-4lQ0M(j.Offset(float0.floatValue(), f - 1.0f))) : a00.getLineEnd(v3, true);
    }

    public final void c() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            int v = this.getNextCharacterIndex();
            if(v != -1) {
                this.g(v, v);
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
    }

    public final b collapseLeftOr(l l0) {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            if(h0.getCollapsed-impl(this.f)) {
                A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection.collapseLeftOr$lambda$4");
                l0.invoke(this);
            }
            else if(this.a()) {
                int v = h0.getMin-impl(this.f);
                this.g(v, v);
            }
            else {
                int v1 = h0.getMax-impl(this.f);
                this.g(v1, v1);
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b collapseRightOr(l l0) {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            if(h0.getCollapsed-impl(this.f)) {
                A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection.collapseRightOr$lambda$5");
                l0.invoke(this);
            }
            else if(this.a()) {
                int v = h0.getMax-impl(this.f);
                this.g(v, v);
            }
            else {
                int v1 = h0.getMin-impl(this.f);
                this.g(v1, v1);
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final void d() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            Integer integer0 = this.getNextWordOffset();
            if(integer0 != null) {
                int v = integer0.intValue();
                this.g(v, v);
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
    }

    public final b deselect() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            int v = h0.getEnd-impl(this.f);
            this.g(v, v);
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final void e() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            int v = this.getPrecedingCharacterIndex();
            if(v != -1) {
                this.g(v, v);
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
    }

    public final void f() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            Integer integer0 = this.getPreviousWordOffset();
            if(integer0 != null) {
                int v = integer0.intValue();
                this.g(v, v);
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
    }

    public final void g(int v, int v1) {
        this.f = i0.TextRange(v, v1);
    }

    public final i getAnnotatedString() {
        return this.g;
    }

    public final a0 getLayoutResult() {
        return this.c;
    }

    public final Integer getLineEndByOffset() {
        a0 a00 = this.c;
        if(a00 != null) {
            int v = a00.getLineEnd(a00.getLineForOffset(this.d.originalToTransformed(h0.getMax-impl(this.f))), true);
            return this.d.transformedToOriginal(v);
        }
        return null;
    }

    public final Integer getLineStartByOffset() {
        a0 a00 = this.c;
        if(a00 != null) {
            int v = a00.getLineStart(a00.getLineForOffset(this.d.originalToTransformed(h0.getMin-impl(this.f))));
            return this.d.transformedToOriginal(v);
        }
        return null;
    }

    public final int getNextCharacterIndex() {
        return J.findFollowingBreak(this.g.getText(), h0.getEnd-impl(this.f));
    }

    public final Integer getNextWordOffset() {
        long v1;
        a0 a00 = this.c;
        if(a00 != null) {
            M m0 = this.d;
            for(int v = m0.originalToTransformed(h0.getEnd-impl(this.f)); true; ++v) {
                i i0 = this.a;
                if(v >= i0.length()) {
                    return i0.length();
                }
                v1 = a00.getWordBoundary--jx7JFs(B.coerceAtMost(v, this.getText$foundation_release().length() - 1));
                if(h0.getEnd-impl(v1) > v) {
                    break;
                }
            }
            return m0.transformedToOriginal(h0.getEnd-impl(v1));
        }
        return null;
    }

    public final M getOffsetMapping() {
        return this.d;
    }

    public final long getOriginalSelection-d9O1mEE() {
        return this.b;
    }

    public final i getOriginalText() {
        return this.a;
    }

    public final int getPrecedingCharacterIndex() {
        return J.findPrecedingBreak(this.g.getText(), h0.getEnd-impl(this.f));
    }

    public final Integer getPreviousWordOffset() {
        long v1;
        a0 a00 = this.c;
        if(a00 != null) {
            M m0 = this.d;
            for(int v = m0.originalToTransformed(h0.getEnd-impl(this.f)); true; --v) {
                if(v <= 0) {
                    return 0;
                }
                v1 = a00.getWordBoundary--jx7JFs(B.coerceAtMost(v, this.getText$foundation_release().length() - 1));
                if(h0.getStart-impl(v1) < v) {
                    break;
                }
            }
            return m0.transformedToOriginal(h0.getStart-impl(v1));
        }
        return null;
    }

    public final long getSelection-d9O1mEE() {
        return this.f;
    }

    public final V getState() {
        return this.e;
    }

    public final String getText$foundation_release() {
        return this.g.getText();
    }

    public final b moveCursorDownByLine() {
        if(this.getText$foundation_release().length() > 0) {
            a0 a00 = this.c;
            if(a00 != null) {
                int v = this.b(a00, 1);
                this.g(v, v);
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b moveCursorLeft() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            if(this.a()) {
                this.e();
            }
            else {
                this.c();
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b moveCursorLeftByWord() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            if(this.a()) {
                this.f();
            }
            else {
                this.d();
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b moveCursorNextByParagraph() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            int v = I.findParagraphEnd(this.getText$foundation_release(), h0.getMax-impl(this.f));
            if(v == h0.getMax-impl(this.f) && v != this.getText$foundation_release().length()) {
                v = I.findParagraphEnd(this.getText$foundation_release(), v + 1);
            }
            this.g(v, v);
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b moveCursorPrevByParagraph() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            int v = I.findParagraphStart(this.getText$foundation_release(), h0.getMin-impl(this.f));
            if(v == h0.getMin-impl(this.f) && v != 0) {
                v = I.findParagraphStart(this.getText$foundation_release(), v - 1);
            }
            this.g(v, v);
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b moveCursorRight() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            if(this.a()) {
                this.c();
            }
            else {
                this.e();
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b moveCursorRightByWord() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            if(this.a()) {
                this.d();
            }
            else {
                this.f();
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b moveCursorToEnd() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            int v = this.getText$foundation_release().length();
            this.g(v, v);
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b moveCursorToHome() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            this.g(0, 0);
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b moveCursorToLineEnd() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            Integer integer0 = this.getLineEndByOffset();
            if(integer0 != null) {
                int v = integer0.intValue();
                this.g(v, v);
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b moveCursorToLineLeftSide() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            if(this.a()) {
                this.moveCursorToLineStart();
            }
            else {
                this.moveCursorToLineEnd();
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b moveCursorToLineRightSide() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            if(this.a()) {
                this.moveCursorToLineEnd();
            }
            else {
                this.moveCursorToLineStart();
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b moveCursorToLineStart() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            Integer integer0 = this.getLineStartByOffset();
            if(integer0 != null) {
                int v = integer0.intValue();
                this.g(v, v);
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b moveCursorUpByLine() {
        if(this.getText$foundation_release().length() > 0) {
            a0 a00 = this.c;
            if(a00 != null) {
                int v = this.b(a00, -1);
                this.g(v, v);
            }
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b selectAll() {
        this.getState().resetCachedX();
        if(this.getText$foundation_release().length() > 0) {
            this.g(0, this.getText$foundation_release().length());
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final b selectMovement() {
        if(this.getText$foundation_release().length() > 0) {
            this.f = i0.TextRange(h0.getStart-impl(this.b), h0.getEnd-impl(this.f));
        }
        A.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final void setAnnotatedString(i i0) {
        this.g = i0;
    }

    public final void setSelection-5zc-tL8(long v) {
        this.f = v;
    }
}

