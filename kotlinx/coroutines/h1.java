package kotlinx.coroutines;

import U7.p;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.d;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.sequences.t;
import kotlinx.coroutines.selects.e;

public interface h1 extends N0 {
    @Override  // kotlinx.coroutines.N0
    x attachChild(z arg1);

    @Override  // kotlinx.coroutines.N0
    @f
    void cancel();

    @Override  // kotlinx.coroutines.N0
    void cancel(CancellationException arg1);

    @Override  // kotlinx.coroutines.N0
    @f
    boolean cancel(Throwable arg1);

    @Override  // kotlinx.coroutines.N0
    Object fold(Object arg1, p arg2);

    @Override  // kotlinx.coroutines.N0
    k get(l arg1);

    @Override  // kotlinx.coroutines.N0
    CancellationException getCancellationException();

    CancellationException getChildJobCancellationCause();

    @Override  // kotlinx.coroutines.N0
    t getChildren();

    @Override  // kotlinx.coroutines.N0
    l getKey();

    @Override  // kotlinx.coroutines.N0
    e getOnJoin();

    @Override  // kotlinx.coroutines.N0
    N0 getParent();

    @Override  // kotlinx.coroutines.N0
    l0 invokeOnCompletion(U7.l arg1);

    @Override  // kotlinx.coroutines.N0
    l0 invokeOnCompletion(boolean arg1, boolean arg2, U7.l arg3);

    @Override  // kotlinx.coroutines.N0
    boolean isActive();

    @Override  // kotlinx.coroutines.N0
    boolean isCancelled();

    @Override  // kotlinx.coroutines.N0
    boolean isCompleted();

    @Override  // kotlinx.coroutines.N0
    Object join(d arg1);

    @Override  // kotlinx.coroutines.N0
    m minusKey(l arg1);

    @Override  // kotlinx.coroutines.N0
    m plus(m arg1);

    @Override  // kotlinx.coroutines.N0
    @f
    N0 plus(N0 arg1);

    @Override  // kotlinx.coroutines.N0
    boolean start();
}

