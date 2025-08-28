package androidx.compose.foundation.lazy.staggeredgrid;

public final class k {
    public final int a;
    public int[] b;

    public k(int v, int[] arr_v) {
        super();
        this.a = v;
        this.b = arr_v;
    }

    public final int[] getGaps() {
        return this.b;
    }

    public final int getIndex() {
        return this.a;
    }

    public final void setGaps(int[] arr_v) {
        this.b = arr_v;
    }
}

