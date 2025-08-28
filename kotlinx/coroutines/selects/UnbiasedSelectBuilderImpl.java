package kotlinx.coroutines.selects;

import U7.p;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.l;
import kotlinx.coroutines.s;

public final class UnbiasedSelectBuilderImpl extends r {
    public final s i;

    public UnbiasedSelectBuilderImpl(d d0) {
        super(d0.getContext());
        this.i = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
    }

    public final void handleBuilderException(Throwable throwable0) {
        Object object0 = Result.constructor-impl(kotlin.r.createFailure(throwable0));
        this.i.resumeWith(object0);
    }

    public final Object initSelectResult() {
        s s0 = this.i;
        if(s0.isCompleted()) {
            return s0.getResult();
        }
        V v0 = W.CoroutineScope(this.getContext());
        kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl.initSelectResult.1 unbiasedSelectBuilderImpl$initSelectResult$10 = new p(null) {
            int label;

            {
                UnbiasedSelectBuilderImpl.this = unbiasedSelectBuilderImpl0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl.initSelectResult.1(UnbiasedSelectBuilderImpl.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl.initSelectResult.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        try {
                            this.label = 1;
                            object0 = UnbiasedSelectBuilderImpl.this.doSelect(this);
                            if(object0 == object1) {
                                return object1;
                            label_8:
                                kotlin.r.throwOnFailure(object0);
                            }
                            break;
                        }
                        catch(Throwable throwable0) {
                            q.access$resumeUndispatchedWithException(UnbiasedSelectBuilderImpl.this.i, throwable0);
                            return L.INSTANCE;
                        }
                    }
                    case 1: {
                        goto label_8;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                q.access$resumeUndispatched(UnbiasedSelectBuilderImpl.this.i, object0);
                return L.INSTANCE;
            }
        };
        l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, unbiasedSelectBuilderImpl$initSelectResult$10, 1, null);
        return s0.getResult();
    }
}

