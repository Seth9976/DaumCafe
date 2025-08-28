package x3;

import j4.Y;
import java.util.Arrays;

public final class h implements C {
    public final long a;
    public final long[] durationsUs;
    public final int length;
    public final long[] offsets;
    public final int[] sizes;
    public final long[] timesUs;

    public h(int[] arr_v, long[] arr_v1, long[] arr_v2, long[] arr_v3) {
        super();
        this.sizes = arr_v;
        this.offsets = arr_v1;
        this.durationsUs = arr_v2;
        this.timesUs = arr_v3;
        this.length = arr_v.length;
        if(arr_v.length > 0) {
            this.a = arr_v2[arr_v.length - 1] + arr_v3[arr_v.length - 1];
            return;
        }
        this.a = 0L;
    }

    public int getChunkIndex(long v) {
        return Y.binarySearchFloor(this.timesUs, v, true, true);
    }

    @Override  // x3.C
    public long getDurationUs() {
        return this.a;
    }

    @Override  // x3.C
    public A getSeekPoints(long v) {
        int v1 = this.getChunkIndex(v);
        D d0 = new D(this.timesUs[v1], this.offsets[v1]);
        return d0.timeUs >= v || v1 == this.length - 1 ? new A(d0) : new A(d0, new D(this.timesUs[v1 + 1], this.offsets[v1 + 1]));
    }

    @Override  // x3.C
    public boolean isSeekable() {
        return true;
    }

    @Override
    public String toString() {
        return "ChunkIndex(length=" + this.length + ", sizes=" + Arrays.toString(this.sizes) + ", offsets=" + Arrays.toString(this.offsets) + ", timeUs=" + Arrays.toString(this.timesUs) + ", durationsUs=" + Arrays.toString(this.durationsUs) + ")";
    }
}

