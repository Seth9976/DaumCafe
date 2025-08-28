package Q3;

import h4.a;

public final class c0 {
    public a allocation;
    public final long endPosition;
    public c0 next;
    public final long startPosition;
    public boolean wasInitialized;

    public c0(long v, int v1) {
        super();
        this.startPosition = v;
        this.endPosition = v + ((long)v1);
    }

    public c0 clear() {
        this.allocation = null;
        c0 c00 = this.next;
        this.next = null;
        return c00;
    }

    public void initialize(a a0, c0 c00) {
        this.allocation = a0;
        this.next = c00;
        this.wasInitialized = true;
    }

    public int translateOffset(long v) {
        return ((int)(v - this.startPosition)) + this.allocation.offset;
    }
}

