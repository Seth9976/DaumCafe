package okio.internal;

public final class e {
    public final long a;
    public final long b;
    public final int c;

    public e(long v, long v1, int v2) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
    }

    public final long getCentralDirectoryOffset() {
        return this.b;
    }

    public final int getCommentByteCount() {
        return this.c;
    }

    public final long getEntryCount() {
        return this.a;
    }
}

