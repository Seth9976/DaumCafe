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
import kotlinx.coroutines.selects.g;

public interface A extends b0 {
    @Override  // kotlinx.coroutines.b0
    x attachChild(z arg1);

    @Override  // kotlinx.coroutines.b0
    Object await(d arg1);

    @Override  // kotlinx.coroutines.b0
    @f
    void cancel();

    @Override  // kotlinx.coroutines.b0
    void cancel(CancellationException arg1);

    @Override  // kotlinx.coroutines.b0
    @f
    boolean cancel(Throwable arg1);

    boolean complete(Object arg1);

    boolean completeExceptionally(Throwable arg1);

    @Override  // kotlinx.coroutines.b0
    Object fold(Object arg1, p arg2);

    @Override  // kotlinx.coroutines.b0
    k get(l arg1);

    @Override  // kotlinx.coroutines.b0
    CancellationException getCancellationException();

    @Override  // kotlinx.coroutines.b0
    t getChildren();

    @Override  // kotlinx.coroutines.b0
    Object getCompleted();

    @Override  // kotlinx.coroutines.b0
    Throwable getCompletionExceptionOrNull();

    @Override  // kotlinx.coroutines.b0
    l getKey();

    @Override  // kotlinx.coroutines.b0
    g getOnAwait();

    @Override  // kotlinx.coroutines.b0
    e getOnJoin();

    @Override  // kotlinx.coroutines.b0
    N0 getParent();

    @Override  // kotlinx.coroutines.b0
    l0 invokeOnCompletion(U7.l arg1);

    @Override  // kotlinx.coroutines.b0
    l0 invokeOnCompletion(boolean arg1, boolean arg2, U7.l arg3);

    @Override  // kotlinx.coroutines.b0
    boolean isActive();

    @Override  // kotlinx.coroutines.b0
    boolean isCancelled();

    @Override  // kotlinx.coroutines.b0
    boolean isCompleted();

    @Override  // kotlinx.coroutines.b0
    Object join(d arg1);

    @Override  // kotlinx.coroutines.b0
    m minusKey(l arg1);

    @Override  // kotlinx.coroutines.b0
    m plus(m arg1);

    @Override  // kotlinx.coroutines.b0
    @f
    N0 plus(N0 arg1);

    @Override  // kotlinx.coroutines.b0
    boolean start();
}

