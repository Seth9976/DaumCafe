package G3;

import j4.E;
import j4.Q;
import j4.Y;
import x3.j;
import x3.n;
import x3.z;

public final class y {
    public final Q a;
    public final E b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public long g;
    public long h;

    public y() {
        super();
        this.a = new Q(0L);
        this.f = 0x8000000000000001L;
        this.g = 0x8000000000000001L;
        this.h = 0x8000000000000001L;
        this.b = new E();
    }

    public final void a(n n0) {
        this.b.reset(Y.EMPTY_BYTE_ARRAY);
        this.c = true;
        ((j)n0).resetPeekPosition();
    }

    public static int b(int v, byte[] arr_b) {
        return arr_b[v + 3] & 0xFF | ((arr_b[v] & 0xFF) << 24 | (arr_b[v + 1] & 0xFF) << 16 | (arr_b[v + 2] & 0xFF) << 8);
    }

    public long getDurationUs() {
        return this.h;
    }

    public Q getScrTimestampAdjuster() {
        return this.a;
    }

    public boolean isDurationReadFinished() {
        return this.c;
    }

    public int readDuration(n n0, z z0) {
        E e0 = this.b;
        long v = 0x8000000000000001L;
        if(!this.e) {
            long v1 = ((j)n0).getLength();
            int v2 = (int)Math.min(20000L, v1);
            long v3 = v1 - ((long)v2);
            if(((j)n0).getPosition() != v3) {
                z0.position = v3;
                return 1;
            }
            e0.reset(v2);
            ((j)n0).resetPeekPosition();
            ((j)n0).peekFully(e0.data, 0, v2);
            int v4 = e0.getPosition();
            for(int v5 = e0.limit() - 4; v5 >= v4; --v5) {
                if(y.b(v5, e0.data) == 442) {
                    e0.setPosition(v5 + 4);
                    long v6 = y.readScrValueFromPack(e0);
                    if(v6 != 0x8000000000000001L) {
                        v = v6;
                        break;
                    }
                }
            }
            this.g = v;
            this.e = true;
            return 0;
        }
        if(this.g == 0x8000000000000001L) {
            this.a(n0);
            return 0;
        }
        if(!this.d) {
            int v7 = (int)Math.min(20000L, ((j)n0).getLength());
            if(((j)n0).getPosition() != 0L) {
                z0.position = 0L;
                return 1;
            }
            e0.reset(v7);
            ((j)n0).resetPeekPosition();
            ((j)n0).peekFully(e0.data, 0, v7);
            int v8 = e0.getPosition();
            int v9 = e0.limit();
            while(v8 < v9 - 3) {
                if(y.b(v8, e0.data) == 442) {
                    e0.setPosition(v8 + 4);
                    long v10 = y.readScrValueFromPack(e0);
                    if(v10 != 0x8000000000000001L) {
                        v = v10;
                        break;
                    }
                }
                ++v8;
            }
            this.f = v;
            this.d = true;
            return 0;
        }
        long v11 = this.f;
        if(v11 == 0x8000000000000001L) {
            this.a(n0);
            return 0;
        }
        long v12 = this.a.adjustTsTimestamp(v11);
        this.h = this.a.adjustTsTimestamp(this.g) - v12;
        this.a(n0);
        return 0;
    }

    public static long readScrValueFromPack(E e0) {
        int v = e0.getPosition();
        if(e0.bytesLeft() < 9) {
            return 0x8000000000000001L;
        }
        byte[] arr_b = new byte[9];
        e0.readBytes(arr_b, 0, 9);
        e0.setPosition(v);
        int v1 = arr_b[0];
        if((v1 & 0xC4) == 68) {
            int v2 = arr_b[2];
            if((v2 & 4) == 4) {
                int v3 = arr_b[4];
                return (v3 & 4) != 4 || (arr_b[5] & 1) != 1 || (arr_b[8] & 3) != 3 ? 0x8000000000000001L : (((long)v2) & 3L) << 13 | ((((long)v1) & 3L) << 28 | (56L & ((long)v1)) >> 3 << 30 | (((long)arr_b[1]) & 0xFFL) << 20 | (((long)v2) & 0xF8L) >> 3 << 15) | (((long)arr_b[3]) & 0xFFL) << 5 | (((long)v3) & 0xF8L) >> 3;
            }
        }
        return 0x8000000000000001L;
    }
}

