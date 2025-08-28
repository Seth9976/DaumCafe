package androidx.compose.ui.text;

import Z7.B;

public abstract class i0 {
    public static final long TextRange(int v) {
        return i0.TextRange(v, v);
    }

    public static final long TextRange(int v, int v1) {
        if(v < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + v + ", end: " + v1 + ']').toString());
        }
        if(v1 < 0) {
            throw new IllegalArgumentException(("end cannot be negative. [start: " + v + ", end: " + v1 + ']').toString());
        }
        return ((long)v1) & 0xFFFFFFFFL | ((long)v) << 0x20;
    }

    public static final long coerceIn-8ffj60Q(long v, int v1, int v2) {
        int v3 = B.coerceIn(h0.getStart-impl(v), v1, v2);
        int v4 = B.coerceIn(h0.getEnd-impl(v), v1, v2);
        return v3 != h0.getStart-impl(v) || v4 != h0.getEnd-impl(v) ? i0.TextRange(v3, v4) : v;
    }

    public static final String substring-FDrldGo(CharSequence charSequence0, long v) {
        return charSequence0.subSequence(h0.getMin-impl(v), h0.getMax-impl(v)).toString();
    }
}

