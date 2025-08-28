package androidx.compose.foundation.text.input.internal.selection;

import U7.a;
import Z7.B;
import androidx.compose.foundation.text.I;
import androidx.compose.foundation.text.J;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.l;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.A;

public final class j {
    public static final int $stable = 0;
    public static final i Companion = null;
    public static final int NoCharacterFound = -1;
    public final TransformedTextFieldState a;
    public final a0 b;
    public final boolean c;
    public final float d;
    public final k e;
    public final l f;
    public long g;
    public final String h;

    static {
        j.Companion = new i(null);
        j.$stable = 8;
    }

    public j(TransformedTextFieldState transformedTextFieldState0, a0 a00, boolean z, float f, k k0) {
        super();
        l l3;
        this.a = transformedTextFieldState0;
        this.b = a00;
        this.c = z;
        this.d = f;
        this.e = k0;
        androidx.compose.runtime.snapshots.k k1 = androidx.compose.runtime.snapshots.l.Companion;
        androidx.compose.runtime.snapshots.l l0 = k1.getCurrentThreadSnapshot();
        U7.l l1 = l0 == null ? null : l0.getReadObserver();
        androidx.compose.runtime.snapshots.l l2 = k1.makeCurrentNonObservable(l0);
        try {
            l3 = transformedTextFieldState0.getVisualText();
        }
        catch(Throwable throwable0) {
            k1.restoreNonObservable(l0, l2, l1);
            throw throwable0;
        }
        k1.restoreNonObservable(l0, l2, l1);
        this.f = l3;
        this.g = l3.getSelection-d9O1mEE();
        this.h = l3.toString();
    }

    public final boolean a() {
        a0 a00 = this.b;
        if(a00 != null) {
            ResolvedTextDirection resolvedTextDirection0 = a00.getParagraphDirection(h0.getEnd-impl(this.g));
            return resolvedTextDirection0 == null || resolvedTextDirection0 == ResolvedTextDirection.Ltr;
        }
        return true;
    }

    public final int b(a0 a00, int v) {
        int v1 = h0.getEnd-impl(this.g);
        k k0 = this.e;
        if(Float.isNaN(k0.getCachedX())) {
            k0.setCachedX(a00.getCursorRect(v1).getLeft());
        }
        int v2 = a00.getLineForOffset(v1) + v;
        if(v2 < 0) {
            return 0;
        }
        if(v2 >= a00.getLineCount()) {
            return this.h.length();
        }
        float f = a00.getLineBottom(v2);
        float f1 = k0.getCachedX();
        return (!this.a() || f1 < a00.getLineRight(v2)) && (this.a() || f1 > a00.getLineLeft(v2)) ? a00.getOffsetForPosition-k-4lQ0M(O.j.Offset(f1, f - 1.0f)) : a00.getLineEnd(v2, true);
    }

    public final int c(int v) {
        int v1 = h0.getEnd-impl(this.f.getSelection-d9O1mEE());
        a0 a00 = this.b;
        if(a00 != null) {
            float f = this.d;
            if(!Float.isNaN(f)) {
                O.l l0 = a00.getCursorRect(v1).translate(0.0f, f * ((float)v));
                float f1 = a00.getLineBottom(a00.getLineForVerticalPosition(l0.getTop()));
                return Math.abs(l0.getTop() - f1) > Math.abs(l0.getBottom() - f1) ? a00.getOffsetForPosition-k-4lQ0M(l0.getTopLeft-F1C5BW0()) : a00.getOffsetForPosition-k-4lQ0M(l0.getBottomLeft-F1C5BW0());
            }
        }
        return v1;
    }

    public final j collapseLeftOr(U7.l l0) {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            if(h0.getCollapsed-impl(this.g)) {
                l0.invoke(this);
                return this;
            }
            if(this.a()) {
                this.f(h0.getMin-impl(this.g));
                return this;
            }
            this.f(h0.getMax-impl(this.g));
        }
        return this;
    }

    public final j collapseRightOr(U7.l l0) {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            if(h0.getCollapsed-impl(this.g)) {
                l0.invoke(this);
                return this;
            }
            if(this.a()) {
                this.f(h0.getMax-impl(this.g));
                return this;
            }
            this.f(h0.getMin-impl(this.g));
        }
        return this;
    }

    public final void d() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            int v = h0.getEnd-impl(this.g);
            int v1 = r.calculateAdjacentCursorPosition(this.h, v, true, this.a);
            if(v1 != v) {
                this.f(v1);
            }
        }
    }

    public final void deleteIfSelectedOr(a a0) {
        if(!h0.getCollapsed-impl(this.getSelection-d9O1mEE())) {
            TransformedTextFieldState.replaceText-M8tDOmk$default(this.a, "", this.getSelection-d9O1mEE(), null, !this.c, 4, null);
            return;
        }
        h0 h00 = (h0)a0.invoke();
        if(h00 != null) {
            TransformedTextFieldState.replaceText-M8tDOmk$default(this.a, "", h00.unbox-impl(), null, !this.c, 4, null);
        }
    }

    public final j deselect() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            this.f(h0.getEnd-impl(this.g));
        }
        return this;
    }

    public final void e() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            int v = h0.getEnd-impl(this.g);
            int v1 = r.calculateAdjacentCursorPosition(this.h, v, false, this.a);
            if(v1 != v) {
                this.f(v1);
            }
        }
    }

    public final void f(int v) {
        this.g = i0.TextRange(v, v);
    }

    public final l getInitialValue() {
        return this.f;
    }

    public final int getLineEndByOffset() {
        return this.b == null ? this.h.length() : this.b.getLineEnd(this.b.getLineForOffset(h0.getMax-impl(this.g)), true);
    }

    public final int getLineStartByOffset() {
        return this.b == null ? 0 : this.b.getLineStart(this.b.getLineForOffset(h0.getMin-impl(this.g)));
    }

    public final int getNextCharacterIndex() {
        return J.findFollowingBreak(this.h, h0.getEnd-impl(this.g));
    }

    public final int getNextWordOffset() {
        long v1;
        String s = this.h;
        a0 a00 = this.b;
        if(a00 != null) {
            for(int v = h0.getEnd-impl(this.g); true; ++v) {
                l l0 = this.f;
                if(v >= l0.length()) {
                    return l0.length();
                }
                v1 = a00.getWordBoundary--jx7JFs(B.coerceAtMost(v, s.length() - 1));
                if(h0.getEnd-impl(v1) > v) {
                    break;
                }
            }
            return h0.getEnd-impl(v1);
        }
        return s.length();
    }

    public final int getPrecedingCharacterIndex() {
        return J.findPrecedingBreak(this.h, h0.getEnd-impl(this.g));
    }

    public final int getPreviousWordOffset() {
        a0 a00 = this.b;
        if(a00 != null) {
            int v = h0.getEnd-impl(this.g);
            while(v > 0) {
                long v1 = a00.getWordBoundary--jx7JFs(B.coerceAtMost(v, this.h.length() - 1));
                if(h0.getStart-impl(v1) >= v) {
                    --v;
                    continue;
                }
                return h0.getStart-impl(v1);
            }
        }
        return 0;
    }

    public final long getSelection-d9O1mEE() {
        return this.g;
    }

    public final j moveCursorDownByLine() {
        a0 a00 = this.b;
        if(a00 == null) {
            return this;
        }
        if(this.h.length() > 0) {
            A.checkNotNull(a00);
            this.f(this.b(a00, 1));
        }
        return this;
    }

    public final j moveCursorDownByPage() {
        if(this.h.length() > 0) {
            this.f(this.c(1));
        }
        return this;
    }

    public final j moveCursorLeft() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            if(this.a()) {
                this.e();
                return this;
            }
            this.d();
        }
        return this;
    }

    public final j moveCursorLeftByWord() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            if(this.a()) {
                this.e.resetCachedX();
                if(this.h.length() > 0) {
                    this.f(this.getPreviousWordOffset());
                    return this;
                }
            }
            else {
                this.e.resetCachedX();
                if(this.h.length() > 0) {
                    this.f(this.getNextWordOffset());
                }
            }
        }
        return this;
    }

    public final j moveCursorNextByParagraph() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            String s = this.h;
            int v = I.findParagraphEnd(s, h0.getMax-impl(this.g));
            if(v == h0.getMax-impl(this.g) && v != s.length()) {
                v = I.findParagraphEnd(s, v + 1);
            }
            this.f(v);
        }
        return this;
    }

    public final j moveCursorPrevByParagraph() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            String s = this.h;
            int v = I.findParagraphStart(s, h0.getMin-impl(this.g));
            if(v == h0.getMin-impl(this.g) && v != 0) {
                v = I.findParagraphStart(s, v - 1);
            }
            this.f(v);
        }
        return this;
    }

    public final j moveCursorRight() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            if(this.a()) {
                this.d();
                return this;
            }
            this.e();
        }
        return this;
    }

    public final j moveCursorRightByWord() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            if(this.a()) {
                this.e.resetCachedX();
                if(this.h.length() > 0) {
                    this.f(this.getNextWordOffset());
                    return this;
                }
            }
            else {
                this.e.resetCachedX();
                if(this.h.length() > 0) {
                    this.f(this.getPreviousWordOffset());
                }
            }
        }
        return this;
    }

    public final j moveCursorToEnd() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            this.f(this.h.length());
        }
        return this;
    }

    public final j moveCursorToHome() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            this.f(0);
        }
        return this;
    }

    public final j moveCursorToLineEnd() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            this.f(this.getLineEndByOffset());
        }
        return this;
    }

    public final j moveCursorToLineLeftSide() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            if(this.a()) {
                this.moveCursorToLineStart();
                return this;
            }
            this.moveCursorToLineEnd();
        }
        return this;
    }

    public final j moveCursorToLineRightSide() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            if(this.a()) {
                this.moveCursorToLineEnd();
                return this;
            }
            this.moveCursorToLineStart();
        }
        return this;
    }

    public final j moveCursorToLineStart() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            this.f(this.getLineStartByOffset());
        }
        return this;
    }

    public final j moveCursorUpByLine() {
        a0 a00 = this.b;
        if(a00 == null) {
            return this;
        }
        if(this.h.length() > 0) {
            A.checkNotNull(a00);
            this.f(this.b(a00, -1));
        }
        return this;
    }

    public final j moveCursorUpByPage() {
        if(this.h.length() > 0) {
            this.f(this.c(-1));
        }
        return this;
    }

    public final j selectAll() {
        this.e.resetCachedX();
        if(this.h.length() > 0) {
            this.g = i0.TextRange(0, this.h.length());
        }
        return this;
    }

    public final j selectMovement() {
        if(this.h.length() > 0) {
            this.g = i0.TextRange(h0.getStart-impl(this.f.getSelection-d9O1mEE()), h0.getEnd-impl(this.g));
        }
        return this;
    }

    public final void setSelection-5zc-tL8(long v) {
        this.g = v;
    }
}

