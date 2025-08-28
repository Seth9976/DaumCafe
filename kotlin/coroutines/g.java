package kotlin.coroutines;

import U7.p;

public interface g extends k {
    public static final f Key;

    static {
        g.Key = f.b;
    }

    @Override  // kotlin.coroutines.k
    Object fold(Object arg1, p arg2);

    @Override  // kotlin.coroutines.k
    k get(l arg1);

    @Override  // kotlin.coroutines.k
    l getKey();

    d interceptContinuation(d arg1);

    @Override  // kotlin.coroutines.k
    m minusKey(l arg1);

    @Override  // kotlin.coroutines.k
    m plus(m arg1);

    void releaseInterceptedContinuation(d arg1);
}

