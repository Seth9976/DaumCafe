package D3;

import j4.E;

public final class g implements e {
    public final int a;
    public final int b;
    public final E c;

    public g(b b0) {
        super();
        this.c = b0.data;
        b0.data.setPosition(12);
        this.a = b0.data.readUnsignedIntToInt();
        this.b = b0.data.readUnsignedIntToInt();
    }

    @Override  // D3.e
    public int getSampleCount() {
        return this.b;
    }

    @Override  // D3.e
    public boolean isFixedSampleSize() {
        return this.a != 0;
    }

    @Override  // D3.e
    public int readNextSampleSize() {
        return this.a == 0 ? this.c.readUnsignedIntToInt() : this.a;
    }
}

