package w3;

public final class e {
    public final boolean allowRetry;
    public int errorCount;
    public final Object request;
    public final long startTimeMs;

    public e(boolean z, long v, Object object0) {
        super();
        this.allowRetry = z;
        this.startTimeMs = v;
        this.request = object0;
    }
}

