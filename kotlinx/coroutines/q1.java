package kotlinx.coroutines;

import U7.p;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;

public interface q1 extends k {
    @Override  // kotlin.coroutines.k
    Object fold(Object arg1, p arg2);

    @Override  // kotlin.coroutines.k
    k get(l arg1);

    @Override  // kotlin.coroutines.k
    l getKey();

    @Override  // kotlin.coroutines.k
    m minusKey(l arg1);

    @Override  // kotlin.coroutines.k
    m plus(m arg1);

    void restoreThreadContext(m arg1, Object arg2);

    Object updateThreadContext(m arg1);
}

