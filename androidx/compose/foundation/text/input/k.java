package androidx.compose.foundation.text.input;

import B.e;
import Z7.B;
import androidx.compose.foundation.text.input.internal.b0;
import androidx.compose.foundation.text.input.internal.f0;
import androidx.compose.foundation.text.input.internal.m;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import kotlin.jvm.internal.s;

public final class k implements Appendable {
    public static final int $stable = 8;
    public final l b;
    public final b0 c;
    public final f0 d;
    public m e;
    public long f;

    public k(l l0, m m0, l l1, b0 b00) {
        super();
        this.b = l1;
        this.c = b00;
        this.d = new f0(l0);
        this.e = m0 == null ? null : new m(m0);
        this.f = l0.getSelection-d9O1mEE();
    }

    public k(l l0, m m0, l l1, b0 b00, int v, s s0) {
        if((v & 2) != 0) {
            m0 = null;
        }
        if((v & 4) != 0) {
            l1 = l0;
        }
        if((v & 8) != 0) {
            b00 = null;
        }
        this(l0, m0, l1, b00);
    }

    public final void a(int v, int v1, int v2) {
        int v7;
        m m0 = this.e;
        if(m0 == null) {
            m0 = new m(null, 1, null);
            this.e = m0;
        }
        m0.trackChange(v, v1, v2);
        b0 b00 = this.c;
        if(b00 != null) {
            b00.recordEditOperation(v, v1, v2);
        }
        int v3 = Math.min(v, v1);
        int v4 = Math.max(v, v1);
        int v5 = h0.getMin-impl(this.getSelection-d9O1mEE());
        int v6 = h0.getMax-impl(this.getSelection-d9O1mEE());
        if(v6 < v3) {
            return;
        }
        if(v5 <= v3 && v4 <= v6) {
            v7 = v2 - (v4 - v3);
            if(v5 == v6) {
                v5 += v7;
            }
            v3 = v6 + v7;
        }
        else if(v5 > v3 && v6 < v4) {
            v3 += v2;
            v5 = v3;
        }
        else if(v5 >= v4) {
            v7 = v2 - (v4 - v3);
            v5 += v7;
            v3 = v6 + v7;
        }
        else if(v3 < v5) {
            v5 = v3 + v2;
            v3 = v2 - (v4 - v3) + v6;
        }
        this.f = i0.TextRange(v5, v3);
    }

    @Override
    public Appendable append(char c) {
        this.a(this.getLength(), this.getLength(), 1);
        int v = this.d.length();
        int v1 = this.d.length();
        f0.replace$default(this.d, v, v1, String.valueOf(c), 0, 0, 24, null);
        return this;
    }

    @Override
    public Appendable append(CharSequence charSequence0) {
        if(charSequence0 != null) {
            this.a(this.getLength(), this.getLength(), charSequence0.length());
            int v = this.d.length();
            int v1 = this.d.length();
            f0.replace$default(this.d, v, v1, charSequence0, 0, 0, 24, null);
        }
        return this;
    }

    @Override
    public Appendable append(CharSequence charSequence0, int v, int v1) {
        if(charSequence0 != null) {
            this.a(this.getLength(), this.getLength(), v1 - v);
            int v2 = this.d.length();
            int v3 = this.d.length();
            CharSequence charSequence1 = charSequence0.subSequence(v, v1);
            f0.replace$default(this.d, v2, v3, charSequence1, 0, 0, 24, null);
        }
        return this;
    }

    public final CharSequence asCharSequence() {
        return this.d;
    }

    public final void b(int v, boolean z, boolean z1) {
        int v1 = z1 ? this.getLength() : this.getLength() + 1;
        if((z ? 0 : -1) > v || v >= v1) {
            throw new IllegalArgumentException(e.r(e.t(v, (z ? 0 : -1), "Expected ", " to be in [", ", "), v1, ')').toString());
        }
    }

    public final char charAt(int v) {
        return this.d.charAt(v);
    }

    public final j getChanges() {
        m m0 = this.e;
        if(m0 == null) {
            m0 = new m(null, 1, null);
            this.e = m0;
        }
        return m0;
    }

    public static void getChanges$annotations() {
    }

    public final int getLength() {
        return this.d.length();
    }

    public final long getOriginalSelection-d9O1mEE() {
        return this.b.getSelection-d9O1mEE();
    }

    public final CharSequence getOriginalText() {
        return this.b.getText();
    }

    public final l getOriginalValue$foundation_release() {
        return this.b;
    }

    public final long getSelection-d9O1mEE() {
        return this.f;
    }

    public final boolean hasSelection() {
        return !h0.getCollapsed-impl(this.getSelection-d9O1mEE());
    }

    public final void placeCursorAfterCharAt(int v) {
        this.b(v, false, true);
        this.f = i0.TextRange(B.coerceAtMost(v + 1, this.getLength()));
    }

    public final void placeCursorBeforeCharAt(int v) {
        this.b(v, true, false);
        this.f = i0.TextRange(v);
    }

    public final void replace(int v, int v1, CharSequence charSequence0) {
        this.replace$foundation_release(v, v1, charSequence0, 0, charSequence0.length());
    }

    public final void replace$foundation_release(int v, int v1, CharSequence charSequence0, int v2, int v3) {
        if(v > v1) {
            throw new IllegalArgumentException(("Expected start=" + v + " <= end=" + v1).toString());
        }
        if(v2 > v3) {
            throw new IllegalArgumentException(("Expected textStart=" + v2 + " <= textEnd=" + v3).toString());
        }
        this.a(v, v1, v3 - v2);
        this.d.replace(v, v1, charSequence0, v2, v3);
    }

    public static void replace$foundation_release$default(k k0, int v, int v1, CharSequence charSequence0, int v2, int v3, int v4, Object object0) {
        if((v4 & 8) != 0) {
            v2 = 0;
        }
        if((v4 & 16) != 0) {
            v3 = charSequence0.length();
        }
        k0.replace$foundation_release(v, v1, charSequence0, v2, v3);
    }

    public final void revertAllChanges() {
        this.replace(0, this.getLength(), this.b.toString());
        this.setSelection-5zc-tL8(this.b.getSelection-d9O1mEE());
        m m0 = this.e;
        if(m0 == null) {
            m0 = new m(null, 1, null);
            this.e = m0;
        }
        m0.clearChanges();
    }

    public final void setSelection-5zc-tL8(long v) {
        long v1 = i0.TextRange(0, this.getLength());
        if(!h0.contains-5zc-tL8(v1, v)) {
            throw new IllegalArgumentException(("Expected " + h0.toString-impl(v) + " to be in " + h0.toString-impl(v1)).toString());
        }
        this.f = v;
    }

    public final void setTextIfChanged$foundation_release(CharSequence charSequence0) {
        int v7;
        int v6;
        int v5;
        int v4;
        f0 f00 = this.d;
        int v = f00.length();
        int v1 = charSequence0.length();
        boolean z = false;
        if(f00.length() <= 0 || charSequence0.length() <= 0) {
            v4 = v;
            v5 = v1;
            v6 = 0;
            v7 = 0;
        }
        else {
            int v2 = 0;
            int v3 = 0;
            boolean z1 = false;
            do {
                if(!z) {
                    if(f00.charAt(v2) == charSequence0.charAt(v3)) {
                        ++v2;
                        ++v3;
                    }
                    else {
                        z = true;
                    }
                }
                if(!z1) {
                    if(f00.charAt(v - 1) == charSequence0.charAt(v1 - 1)) {
                        --v;
                        --v1;
                    }
                    else {
                        z1 = true;
                    }
                }
            }
            while(v2 < v && v3 < v1 && (!z || !z1));
            v4 = v;
            v5 = v1;
            v6 = v2;
            v7 = v3;
        }
        if(v6 < v4 || v7 < v5) {
            this.replace$foundation_release(v6, v4, charSequence0, v7, v5);
        }
    }

    @Override
    public String toString() {
        return this.d.toString();
    }

    public final l toTextFieldCharSequence-udt6zUU$foundation_release(long v, h0 h00) {
        return new l(this.d.toString(), v, h00, null, 8, null);
    }

    public static l toTextFieldCharSequence-udt6zUU$foundation_release$default(k k0, long v, h0 h00, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = k0.getSelection-d9O1mEE();
        }
        if((v1 & 2) != 0) {
            h00 = null;
        }
        return k0.toTextFieldCharSequence-udt6zUU$foundation_release(v, h00);
    }
}

