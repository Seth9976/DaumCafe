package androidx.compose.foundation.lazy;

public abstract class t {
    public static final s LazyListPrefetchStrategy(int v) {
        return new a(v);
    }

    public static s LazyListPrefetchStrategy$default(int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 2;
        }
        return t.LazyListPrefetchStrategy(v);
    }
}

