package net.daum.android.cafe.extension;

import U7.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;

public interface SuspendLazy extends l {
    @Override  // U7.l
    Object invoke(Object arg1);

    boolean isInitialized();

    Object reset(l arg1, d arg2);

    static Object reset$default(SuspendLazy suspendLazy0, l l0, d d0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reset");
        }
        if((v & 1) != 0) {
            l0 = new l(null) {
                int label;

                {
                    super(1, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(d d0) {
                    return new net.daum.android.cafe.extension.SuspendLazy.reset.1(d0);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((d)object0));
                }

                public final Object invoke(d d0) {
                    return ((net.daum.android.cafe.extension.SuspendLazy.reset.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    return null;
                }
            };
        }
        return ((SuspendLazyKt.suspendLazy.1)suspendLazy0).reset(l0, d0);
    }
}

