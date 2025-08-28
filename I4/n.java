package i4;

public final class n {
    public long a;

    public n(m m0) {
        super();
    }

    public void init(long v, long v1) {
        this.a = v;
        throw null;
    }

    public void onBytesCached(long v) {
        throw null;
    }

    public void onRequestLengthResolved(long v) {
        if(this.a == -1L && v != -1L) {
            this.a = v;
            throw null;
        }
    }
}

