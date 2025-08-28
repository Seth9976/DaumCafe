package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class f implements CharSequence {
    public final char[] b;
    public int c;

    public f(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "buffer");
        super();
        this.b = arr_c;
        this.c = arr_c.length;
    }

    @Override
    public final char charAt(int v) {
        return this.get(v);
    }

    public char get(int v) {
        return this.b[v];
    }

    public final char[] getBuffer$kotlinx_serialization_json() {
        return this.b;
    }

    public int getLength() {
        return this.c;
    }

    @Override
    public final int length() {
        return this.getLength();
    }

    public void setLength(int v) {
        this.c = v;
    }

    @Override
    public CharSequence subSequence(int v, int v1) {
        int v2 = Math.min(v1, this.length());
        return N.concatToString(this.b, v, v2);
    }

    public final String substring(int v, int v1) {
        int v2 = Math.min(v1, this.length());
        return N.concatToString(this.b, v, v2);
    }

    @Override
    public String toString() {
        return this.substring(0, this.length());
    }

    public final void trim(int v) {
        this.setLength(Math.min(this.b.length, v));
    }
}

