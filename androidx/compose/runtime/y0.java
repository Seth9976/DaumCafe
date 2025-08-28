package androidx.compose.runtime;

import U7.a;
import U7.l;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlinx.coroutines.V;

public interface Y0 extends D0, V {
    Object awaitDispose(a arg1, d arg2);

    @Override  // androidx.compose.runtime.D0
    Object component1();

    @Override  // androidx.compose.runtime.D0
    l component2();

    @Override  // kotlinx.coroutines.V
    m getCoroutineContext();

    @Override  // androidx.compose.runtime.D0
    Object getValue();

    @Override  // androidx.compose.runtime.D0
    void setValue(Object arg1);
}

