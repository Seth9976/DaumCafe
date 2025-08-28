package kotlinx.coroutines;

import U7.p;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.g;
import kotlin.coroutines.m;

public abstract class k {
    public static final Object runBlocking(m m0, p p0) {
        m m2;
        p0 p00;
        Thread thread0 = Thread.currentThread();
        g g0 = (g)m0.get(g.Key);
        if(g0 == null) {
            p00 = s1.INSTANCE.getEventLoop$kotlinx_coroutines_core();
            m m1 = m0.plus(p00);
            m2 = J.newCoroutineContext(D0.INSTANCE, m1);
        }
        else {
            if(g0 instanceof p0) {
                p0 p01 = (p0)g0;
            }
            p00 = s1.INSTANCE.currentOrNull$kotlinx_coroutines_core();
            m2 = J.newCoroutineContext(D0.INSTANCE, m0);
        }
        h h0 = new h(m2, thread0, p00);
        h0.start(CoroutineStart.DEFAULT, h0, p0);
        return h0.joinBlocking();
    }

    public static Object runBlocking$default(m m0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        return j.runBlocking(m0, p0);
    }
}

