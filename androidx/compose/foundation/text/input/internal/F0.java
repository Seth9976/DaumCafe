package androidx.compose.foundation.text.input.internal;

import kotlin.jvm.internal.A;

public final class f0 implements CharSequence {
    public static final int $stable = 0;
    public static final int BUF_SIZE = 0xFF;
    public static final e0 Companion = null;
    public static final int NOWHERE = -1;
    public static final int SURROUNDING_SIZE = 0x40;
    public CharSequence b;
    public J c;
    public int d;
    public int e;

    static {
        f0.Companion = new e0(null);
        f0.$stable = 8;
    }

    public f0(CharSequence charSequence0) {
        super();
        this.b = charSequence0;
        this.d = -1;
        this.e = -1;
    }

    @Override
    public final char charAt(int v) {
        return this.get(v);
    }

    public final boolean contentEquals(CharSequence charSequence0) {
        return A.areEqual(this.toString(), charSequence0.toString());
    }

    public char get(int v) {
        J j0 = this.c;
        if(j0 == null) {
            return this.b.charAt(v);
        }
        if(v < this.d) {
            return this.b.charAt(v);
        }
        int v1 = j0.length();
        int v2 = this.d;
        return v >= v1 + v2 ? this.b.charAt(v - (v1 - this.e + v2)) : j0.get(v - v2);
    }

    public int getLength() {
        return this.c == null ? this.b.length() : this.c.length() + (this.b.length() - (this.e - this.d));
    }

    @Override
    public final int length() {
        return this.getLength();
    }

    public final void replace(int v, int v1, CharSequence charSequence0, int v2, int v3) {
        if(v > v1) {
            throw new IllegalArgumentException(("start=" + v + " > end=" + v1).toString());
        }
        if(v2 > v3) {
            throw new IllegalArgumentException(("textStart=" + v2 + " > textEnd=" + v3).toString());
        }
        if(v < 0) {
            throw new IllegalArgumentException(("start must be non-negative, but was " + v).toString());
        }
        if(v2 < 0) {
            throw new IllegalArgumentException(("textStart must be non-negative, but was " + v2).toString());
        }
        J j0 = this.c;
        int v4 = v3 - v2;
        if(j0 == null) {
            int v5 = Math.max(0xFF, v4 + 0x80);
            char[] arr_c = new char[v5];
            int v6 = Math.min(v, 0x40);
            int v7 = Math.min(this.b.length() - v1, 0x40);
            int v8 = v - v6;
            D0.toCharArray(this.b, arr_c, 0, v8, v);
            int v9 = v5 - v7;
            int v10 = v7 + v1;
            D0.toCharArray(this.b, arr_c, v9, v1, v10);
            D0.toCharArray(charSequence0, arr_c, v6, v2, v3);
            this.c = new J(arr_c, v6 + v4, v9);
            this.d = v8;
            this.e = v10;
            return;
        }
        int v11 = v - this.d;
        int v12 = v1 - this.d;
        if(v11 >= 0 && v12 <= j0.length()) {
            j0.replace(v11, v12, charSequence0, v2, v3);
            return;
        }
        this.b = this.toString();
        this.c = null;
        this.d = -1;
        this.e = -1;
        this.replace(v, v1, charSequence0, v2, v3);
    }

    public static void replace$default(f0 f00, int v, int v1, CharSequence charSequence0, int v2, int v3, int v4, Object object0) {
        if((v4 & 8) != 0) {
            v2 = 0;
        }
        if((v4 & 16) != 0) {
            v3 = charSequence0.length();
        }
        f00.replace(v, v1, charSequence0, v2, v3);
    }

    @Override
    public CharSequence subSequence(int v, int v1) {
        return this.toString().subSequence(v, v1);
    }

    @Override
    public String toString() {
        J j0 = this.c;
        if(j0 == null) {
            return this.b.toString();
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.b, 0, this.d);
        j0.append(stringBuilder0);
        stringBuilder0.append(this.b, this.e, this.b.length());
        return stringBuilder0.toString();
    }
}

