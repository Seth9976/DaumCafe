package x3;

import j4.a;

public final class G {
    public final byte[] a;
    public final int b;
    public int c;
    public int d;

    public G(byte[] arr_b) {
        super();
        this.a = arr_b;
        this.b = arr_b.length;
    }

    public int bitsLeft() {
        return (this.b - this.c) * 8 - this.d;
    }

    public int getPosition() {
        return this.c * 8 + this.d;
    }

    public boolean readBit() {
        boolean z = ((this.a[this.c] & 0xFF) >> this.d & 1) == 1;
        this.skipBits(1);
        return z;
    }

    public int readBits(int v) {
        int v1 = Math.min(v, 8 - this.d);
        int v2 = this.c + 1;
        byte[] arr_b = this.a;
        int v3 = (arr_b[this.c] & 0xFF) >> this.d & 0xFF >> 8 - v1;
        while(v1 < v) {
            v3 |= (arr_b[v2] & 0xFF) << v1;
            v1 += 8;
            ++v2;
        }
        this.skipBits(v);
        return v3 & -1 >>> 0x20 - v;
    }

    public void reset() {
        this.c = 0;
        this.d = 0;
    }

    public void setPosition(int v) {
        this.c = v / 8;
        int v1 = v - v / 8 * 8;
        this.d = v1;
        a.checkState(v / 8 >= 0 && (v / 8 < this.b || v / 8 == this.b && v1 == 0));
    }

    public void skipBits(int v) {
        int v1 = this.c + v / 8;
        this.c = v1;
        int v2 = v - v / 8 * 8 + this.d;
        this.d = v2;
        boolean z = true;
        if(v2 > 7) {
            this.c = v1 + 1;
            this.d = v2 - 8;
        }
        if(this.c < 0 || this.c >= this.b && (this.c != this.b || this.d != 0)) {
            z = false;
        }
        a.checkState(z);
    }
}

