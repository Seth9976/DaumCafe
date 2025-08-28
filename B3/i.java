package B3;

import j4.E;
import x3.j;
import x3.n;

public final class i {
    public final E a;
    public int b;

    public i() {
        super();
        this.a = new E(8);
    }

    public final long a(n n0) {
        E e0 = this.a;
        int v = 0;
        ((j)n0).peekFully(e0.data, 0, 1);
        int v1 = e0.data[0] & 0xFF;
        if(v1 == 0) {
            return 0x8000000000000000L;
        }
        int v2 = 0x80;
        int v3;
        for(v3 = 0; (v1 & v2) == 0; ++v3) {
            v2 >>= 1;
        }
        int v4 = v1 & ~v2;
        ((j)n0).peekFully(e0.data, 1, v3);
        while(v < v3) {
            ++v;
            v4 = (e0.data[v] & 0xFF) + (v4 << 8);
        }
        this.b = v3 + 1 + this.b;
        return (long)v4;
    }

    public boolean sniff(n n0) {
        long v7;
        int v6;
        long v = ((j)n0).getLength();
        int v1 = Long.compare(v, -1L);
        E e0 = this.a;
        ((j)n0).peekFully(e0.data, 0, 4);
        long v2 = e0.readUnsignedInt();
        this.b = 4;
        while(Long.compare(v2, 0x1A45DFA3L) != 0) {
            int v3 = this.b + 1;
            this.b = v3;
            if(v3 == ((int)(v1 == 0 || v > 0x400L ? 0x400L : v))) {
                return false;
            }
            ((j)n0).peekFully(e0.data, 0, 1);
            v2 = v2 << 8 & 0xFFFFFFFFFFFFFF00L | ((long)(e0.data[0] & 0xFF));
        }
        long v4 = this.a(((j)n0));
        long v5 = (long)this.b;
        if(v4 != 0x8000000000000000L && (v1 == 0 || v5 + v4 < v)) {
            while(true) {
                v6 = this.b;
                v7 = v5 + v4;
                if(((long)v6) >= v7) {
                    break;
                }
                if(this.a(((j)n0)) == 0x8000000000000000L) {
                    return false;
                }
                long v8 = this.a(((j)n0));
                int v9 = Long.compare(v8, 0L);
                if(v9 >= 0 && v8 <= 0x7FFFFFFFL) {
                    if(v9 == 0) {
                        continue;
                    }
                    ((j)n0).advancePeekPosition(((int)v8));
                    this.b += (int)v8;
                    continue;
                }
                return false;
            }
            return ((long)v6) == v7;
        }
        return false;
    }
}

