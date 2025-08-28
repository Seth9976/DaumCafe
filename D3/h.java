package D3;

import j4.E;

public final class h implements e {
    public final E a;
    public final int b;
    public final int c;
    public int d;
    public int e;

    public h(b b0) {
        super();
        this.a = b0.data;
        b0.data.setPosition(12);
        this.c = b0.data.readUnsignedIntToInt() & 0xFF;
        this.b = b0.data.readUnsignedIntToInt();
    }

    @Override  // D3.e
    public int getSampleCount() {
        return this.b;
    }

    @Override  // D3.e
    public boolean isFixedSampleSize() {
        return false;
    }

    @Override  // D3.e
    public int readNextSampleSize() {
        E e0 = this.a;
        int v = this.c;
        if(v == 8) {
            return e0.readUnsignedByte();
        }
        if(v == 16) {
            return e0.readUnsignedShort();
        }
        int v1 = this.d;
        this.d = v1 + 1;
        if(v1 % 2 == 0) {
            int v2 = e0.readUnsignedByte();
            this.e = v2;
            return (v2 & 0xF0) >> 4;
        }
        return this.e & 15;
    }
}

