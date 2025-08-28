package kotlinx.coroutines;

import U7.p;
import kotlin.coroutines.d;
import kotlin.coroutines.m;

public abstract class j {
    public static final b0 async(V v0, m m0, CoroutineStart coroutineStart0, p p0) {
        return l.async(v0, m0, coroutineStart0, p0);
    }

    public static final Object invoke(L l0, p p0, d d0) {
        return l.invoke(l0, p0, d0);
    }

    public static final N0 launch(V v0, m m0, CoroutineStart coroutineStart0, p p0) {
        return l.launch(v0, m0, coroutineStart0, p0);
    }

    public static final Object runBlocking(m m0, p p0) {
        return k.runBlocking(m0, p0);
    }

    public static final Object withContext(m m0, p p0, d d0) {
        return l.withContext(m0, p0, d0);
    }
}

