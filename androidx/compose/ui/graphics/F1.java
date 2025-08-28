package androidx.compose.ui.graphics;

public final class f1 {
    public final int[] a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public f1(int[] arr_v, int v, int v1, int v2, int v3) {
        super();
        this.a = arr_v;
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = v3;
    }

    public final long get-WaAFU9c(int v, int v1) {
        return e0.Color(this.a[v1 * this.e + this.d + v]);
    }

    public final int[] getBuffer() {
        return this.a;
    }

    public final int getBufferOffset() {
        return this.d;
    }

    public final int getHeight() {
        return this.c;
    }

    public final int getStride() {
        return this.e;
    }

    public final int getWidth() {
        return this.b;
    }
}

