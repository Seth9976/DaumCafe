package i4;

public interface h extends a {
    void onCacheInitialized();

    @Override  // i4.a
    void onSpanAdded(b arg1, l arg2);

    @Override  // i4.a
    void onSpanRemoved(b arg1, l arg2);

    @Override  // i4.a
    void onSpanTouched(b arg1, l arg2, l arg3);

    void onStartFile(b arg1, String arg2, long arg3, long arg4);

    boolean requiresCacheSpanTouches();
}

