package androidx.compose.ui.text.input;

import kotlin.collections.G;
import kotlin.jvm.internal.A;

public final class p {
    public int a;
    public char[] b;
    public int c;
    public int d;

    public p(char[] arr_c, int v, int v1) {
        super();
        this.a = arr_c.length;
        this.b = arr_c;
        this.c = v;
        this.d = v1;
    }

    public final int a() {
        return this.d - this.c;
    }

    public final void append(StringBuilder stringBuilder0) {
        stringBuilder0.append(this.b, 0, this.c);
        A.checkNotNullExpressionValue(stringBuilder0, "this.append(value, start…x, endIndex - startIndex)");
        stringBuilder0.append(this.b, this.d, this.a - this.d);
        A.checkNotNullExpressionValue(stringBuilder0, "this.append(value, start…x, endIndex - startIndex)");
    }

    public final char get(int v) {
        return v >= this.c ? this.b[v - this.c + this.d] : this.b[v];
    }

    public final int length() {
        return this.a - this.a();
    }

    public final void replace(int v, int v1, String s) {
        int v2 = s.length() - (v1 - v);
        if(v2 > this.a()) {
            int v3 = this.a();
            int v4 = this.a;
            do {
                v4 *= 2;
            }
            while(v4 - this.a < v2 - v3);
            char[] arr_c = new char[v4];
            G.copyInto(this.b, arr_c, 0, 0, this.c);
            int v5 = this.a - this.d;
            int v6 = v4 - v5;
            G.copyInto(this.b, arr_c, v6, this.d, v5 + this.d);
            this.b = arr_c;
            this.a = v4;
            this.d = v6;
        }
        int v7 = this.c;
        if(v < v7 && v1 <= v7) {
            int v8 = v7 - v1;
            G.copyInto(this.b, this.b, this.d - v8, v1, v7);
            this.c = v;
            this.d -= v8;
        }
        else if(v >= v7 || v1 < v7) {
            int v9 = this.a() + v;
            int v10 = v9 - this.d;
            G.copyInto(this.b, this.b, this.c, this.d, v9);
            this.c += v10;
            this.d = this.a() + v1;
        }
        else {
            this.d = this.a() + v1;
            this.c = v;
        }
        q.access$toCharArray(s, this.b, this.c);
        this.c = s.length() + this.c;
    }

    @Override
    public String toString() {
        return "";
    }
}

