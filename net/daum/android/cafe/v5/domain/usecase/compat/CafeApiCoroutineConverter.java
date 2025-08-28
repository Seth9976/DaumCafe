package net.daum.android.cafe.v5.domain.usecase.compat;

import O7.f;
import U7.p;
import kotlin.L;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.s;
import net.daum.android.cafe.external.retrofit.RetrofitManager;

public final class CafeApiCoroutineConverter {
    public static final int $stable = 8;
    public final RetrofitManager a;

    public CafeApiCoroutineConverter(RetrofitManager retrofitManager0) {
        A.checkNotNullParameter(retrofitManager0, "retrofitManager");
        super();
        this.a = retrofitManager0;
    }

    public final RetrofitManager getRetrofitManager() {
        return this.a;
    }

    public final h invoke(d d0) {
        A.checkNotNullParameter(d0, "consumer");
        return j.flow(new p(d0, null) {
            final d $consumer;
            int I$0;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                CafeApiCoroutineConverter.this = cafeApiCoroutineConverter0;
                this.$consumer = d0;
                super(2, d1);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter.invoke.1(CafeApiCoroutineConverter.this, this.$consumer, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(i i0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter.invoke.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i1;
                i i0 = (i)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.L$0 = null;
                        this.L$1 = CafeApiCoroutineConverter.this;
                        this.L$2 = this.$consumer;
                        this.L$3 = i0;
                        this.I$0 = 0;
                        this.label = 1;
                        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                        s0.initCancellability();
                        s0.invokeOnCancellation(new c(CafeApiCoroutineConverter.this.getRetrofitManager().subscribe(this.$consumer.provideApi(), new net.daum.android.cafe.v5.domain.usecase.compat.a(s0), new b(s0))));
                        object0 = s0.getResult();
                        if(object0 == a.getCOROUTINE_SUSPENDED()) {
                            f.probeCoroutineSuspended(this);
                        }
                        if(object0 == object1) {
                            return object1;
                        }
                        i1 = i0;
                        break;
                    }
                    case 1: {
                        i1 = (i)this.L$3;
                        d d0 = (d)this.L$2;
                        CafeApiCoroutineConverter cafeApiCoroutineConverter0 = (CafeApiCoroutineConverter)this.L$1;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                return i1.emit(object0, this) == object1 ? object1 : L.INSTANCE;
            }
        });
    }
}

