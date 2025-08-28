package androidx.compose.runtime;

import O7.f;
import U7.a;
import U7.l;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.r;
import kotlinx.coroutines.s;

public final class ProduceStateScopeImpl implements D0, Y0 {
    public final m b;
    public final D0 c;

    public ProduceStateScopeImpl(D0 d00, m m0) {
        super();
        this.b = m0;
        this.c = d00;
    }

    @Override  // androidx.compose.runtime.Y0
    public Object awaitDispose(a a0, d d0) {
        androidx.compose.runtime.ProduceStateScopeImpl.awaitDispose.1 produceStateScopeImpl$awaitDispose$10;
        if(d0 instanceof androidx.compose.runtime.ProduceStateScopeImpl.awaitDispose.1) {
            produceStateScopeImpl$awaitDispose$10 = (androidx.compose.runtime.ProduceStateScopeImpl.awaitDispose.1)d0;
            int v = produceStateScopeImpl$awaitDispose$10.label;
            if((v & 0x80000000) == 0) {
                produceStateScopeImpl$awaitDispose$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        ProduceStateScopeImpl.this = produceStateScopeImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ProduceStateScopeImpl.this.awaitDispose(null, this);
                    }
                };
            }
            else {
                produceStateScopeImpl$awaitDispose$10.label = v ^ 0x80000000;
            }
        }
        else {
            produceStateScopeImpl$awaitDispose$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    ProduceStateScopeImpl.this = produceStateScopeImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ProduceStateScopeImpl.this.awaitDispose(null, this);
                }
            };
        }
        Object object0 = produceStateScopeImpl$awaitDispose$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(produceStateScopeImpl$awaitDispose$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    produceStateScopeImpl$awaitDispose$10.L$0 = a0;
                    produceStateScopeImpl$awaitDispose$10.label = 1;
                    s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(produceStateScopeImpl$awaitDispose$10), 1);
                    s0.initCancellability();
                    Object object2 = s0.getResult();
                    if(object2 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                        f.probeCoroutineSuspended(produceStateScopeImpl$awaitDispose$10);
                    }
                    if(object2 != object1) {
                        throw new KotlinNothingValueException();
                    }
                    return object1;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                a0 = (a)produceStateScopeImpl$awaitDispose$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    throw new KotlinNothingValueException();
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        a0.invoke();
        throw throwable0;
    }

    @Override  // androidx.compose.runtime.Y0, androidx.compose.runtime.D0
    public Object component1() {
        return this.c.component1();
    }

    @Override  // androidx.compose.runtime.Y0, androidx.compose.runtime.D0
    public l component2() {
        return this.c.component2();
    }

    @Override  // androidx.compose.runtime.Y0
    public m getCoroutineContext() {
        return this.b;
    }

    @Override  // androidx.compose.runtime.Y0, androidx.compose.runtime.D0
    public Object getValue() {
        return this.c.getValue();
    }

    @Override  // androidx.compose.runtime.Y0, androidx.compose.runtime.D0
    public void setValue(Object object0) {
        this.c.setValue(object0);
    }
}

