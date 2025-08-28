package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.input.internal.D0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;

public final class l implements CharSequence {
    public static final int $stable = 8;
    public final CharSequence b;
    public final long c;
    public final h0 d;
    public final Pair e;

    public l(CharSequence charSequence0, long v, h0 h00, Pair pair0, int v1, s s0) {
        if((v1 & 1) != 0) {
            charSequence0 = "";
        }
        if((v1 & 2) != 0) {
            v = h0.Companion.getZero-d9O1mEE();
        }
        this(charSequence0, v, ((v1 & 4) == 0 ? h00 : null), ((v1 & 8) == 0 ? pair0 : null), null);
    }

    public l(CharSequence charSequence0, long v, h0 h00, Pair pair0, s s0) {
        super();
        this.b = charSequence0 instanceof l ? ((l)charSequence0).b : charSequence0;
        this.c = i0.coerceIn-8ffj60Q(v, 0, charSequence0.length());
        Pair pair1 = null;
        this.d = h00 == null ? null : h0.box-impl(i0.coerceIn-8ffj60Q(h00.unbox-impl(), 0, charSequence0.length()));
        if(pair0 != null) {
            pair1 = Pair.copy$default(pair0, null, h0.box-impl(i0.coerceIn-8ffj60Q(((h0)pair0.getSecond()).unbox-impl(), 0, charSequence0.length())), 1, null);
        }
        this.e = pair1;
    }

    @Override
    public final char charAt(int v) {
        return this.get(v);
    }

    public final boolean contentEquals(CharSequence charSequence0) {
        return N.contentEquals(this.b, charSequence0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        Class class0 = object0.getClass();
        if(l.class != class0) {
            return false;
        }
        if(!h0.equals-impl0(this.c, ((l)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((l)object0).d)) {
            return false;
        }
        return A.areEqual(this.e, ((l)object0).e) ? this.contentEquals(((l)object0).b) : false;
    }

    public char get(int v) {
        return this.b.charAt(v);
    }

    public final h0 getComposition-MzsxiRA() {
        return this.d;
    }

    public final Pair getHighlight() {
        return this.e;
    }

    public int getLength() {
        return this.b.length();
    }

    public final long getSelection-d9O1mEE() {
        return this.c;
    }

    public final CharSequence getText() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = this.b.hashCode();
        int v1 = h0.hashCode-impl(this.c);
        int v2 = 0;
        int v3 = this.d == null ? 0 : h0.hashCode-impl(this.d.unbox-impl());
        Pair pair0 = this.e;
        if(pair0 != null) {
            v2 = pair0.hashCode();
        }
        return ((v1 + v * 0x1F) * 0x1F + v3) * 0x1F + v2;
    }

    @Override
    public final int length() {
        return this.getLength();
    }

    public final boolean shouldShowSelection() {
        return this.e == null;
    }

    @Override
    public CharSequence subSequence(int v, int v1) {
        return this.b.subSequence(v, v1);
    }

    public final void toCharArray(char[] arr_c, int v, int v1, int v2) {
        D0.toCharArray(this.b, arr_c, v, v1, v2);
    }

    @Override
    public String toString() {
        return this.b.toString();
    }
}

