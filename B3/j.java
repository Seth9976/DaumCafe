package B3;

import x3.n;

public final class j {
    public final byte[] a;
    public int b;
    public int c;
    public static final long[] d;

    static {
        j.d = new long[]{0x80L, 0x40L, 0x20L, 16L, 8L, 4L, 2L, 1L};
    }

    public j() {
        super();
        this.a = new byte[8];
    }

    public static long assembleVarint(byte[] arr_b, int v, boolean z) {
        long v1 = ((long)arr_b[0]) & 0xFFL;
        if(z) {
            v1 &= ~j.d[v - 1];
        }
        for(int v2 = 1; v2 < v; ++v2) {
            v1 = v1 << 8 | ((long)arr_b[v2]) & 0xFFL;
        }
        return v1;
    }

    public int getLastLength() {
        return this.c;
    }

    public static int parseUnsignedVarintLength(int v) {
        for(int v1 = 0; v1 < 8; ++v1) {
            if((j.d[v1] & ((long)v)) != 0L) {
                return v1 + 1;
            }
        }
        return -1;
    }

    public long readUnsignedVarint(n n0, boolean z, boolean z1, int v) {
        byte[] arr_b = this.a;
        if(this.b == 0) {
            if(!((x3.j)n0).readFully(arr_b, 0, 1, z)) {
                return -1L;
            }
            int v1 = j.parseUnsignedVarintLength(arr_b[0] & 0xFF);
            this.c = v1;
            if(v1 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.b = 1;
        }
        int v2 = this.c;
        if(v2 > v) {
            this.b = 0;
            return -2L;
        }
        if(v2 != 1) {
            ((x3.j)n0).readFully(arr_b, 1, v2 - 1);
        }
        this.b = 0;
        return j.assembleVarint(arr_b, this.c, z1);
    }

    public void reset() {
        this.b = 0;
        this.c = 0;
    }
}

