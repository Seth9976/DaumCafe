package coil.util;

import O7.f;
import androidx.lifecycle.E;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.s;

public abstract class -Lifecycles {
    public static final Object awaitStarted(y y0, d d0) {
        Throwable throwable1;
        Ref.ObjectRef ref$ObjectRef1;
        y y1;
        coil.util.-Lifecycles.awaitStarted.1 -Lifecycles$awaitStarted$10;
        if(d0 instanceof coil.util.-Lifecycles.awaitStarted.1) {
            -Lifecycles$awaitStarted$10 = (coil.util.-Lifecycles.awaitStarted.1)d0;
            int v = -Lifecycles$awaitStarted$10.label;
            if((v & 0x80000000) == 0) {
                -Lifecycles$awaitStarted$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return -Lifecycles.awaitStarted(null, this);
                    }
                };
            }
            else {
                -Lifecycles$awaitStarted$10.label = v ^ 0x80000000;
            }
        }
        else {
            -Lifecycles$awaitStarted$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return -Lifecycles.awaitStarted(null, this);
                }
            };
        }
        Object object0 = -Lifecycles$awaitStarted$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(-Lifecycles$awaitStarted$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(y0.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                    return L.INSTANCE;
                }
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                try {
                    -Lifecycles$awaitStarted$10.L$0 = y0;
                    -Lifecycles$awaitStarted$10.L$1 = ref$ObjectRef0;
                    -Lifecycles$awaitStarted$10.label = 1;
                    s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(-Lifecycles$awaitStarted$10), 1);
                    s0.initCancellability();
                    l l0 = new l(s0);
                    ref$ObjectRef0.element = l0;
                    A.checkNotNull(l0);
                    y0.addObserver(l0);
                    Object object2 = s0.getResult();
                    if(object2 == a.getCOROUTINE_SUSPENDED()) {
                        f.probeCoroutineSuspended(-Lifecycles$awaitStarted$10);
                    }
                }
                catch(Throwable throwable0) {
                    y1 = y0;
                    ref$ObjectRef1 = ref$ObjectRef0;
                    throwable1 = throwable0;
                    goto label_45;
                }
                if(object2 == object1) {
                    return object1;
                }
                y1 = y0;
                ref$ObjectRef1 = ref$ObjectRef0;
                break;
            }
            case 1: {
                ref$ObjectRef1 = (Ref.ObjectRef)-Lifecycles$awaitStarted$10.L$1;
                y1 = (y)-Lifecycles$awaitStarted$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable1) {
                }
            label_45:
                E e0 = (E)ref$ObjectRef1.element;
                if(e0 != null) {
                    y1.removeObserver(e0);
                }
                throw throwable1;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        E e1 = (E)ref$ObjectRef1.element;
        if(e1 != null) {
            y1.removeObserver(e1);
        }
        return L.INSTANCE;
    }

    public static final void removeAndAddObserver(y y0, E e0) {
        y0.removeObserver(e0);
        y0.addObserver(e0);
    }
}

