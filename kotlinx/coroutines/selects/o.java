package kotlinx.coroutines.selects;

import kotlin.coroutines.m;
import kotlinx.coroutines.C1;
import kotlinx.coroutines.internal.K;
import kotlinx.coroutines.l0;

public interface o extends C1, n {
    @Override  // kotlinx.coroutines.selects.n
    void disposeOnCompletion(l0 arg1);

    @Override  // kotlinx.coroutines.selects.n
    m getContext();

    @Override  // kotlinx.coroutines.C1
    void invokeOnCancellation(K arg1, int arg2);

    @Override  // kotlinx.coroutines.selects.n
    void selectInRegistrationPhase(Object arg1);

    @Override  // kotlinx.coroutines.selects.n
    boolean trySelect(Object arg1, Object arg2);
}

