package net.daum.android.cafe.v5.presentation.base;

import O7.d;
import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.selects.m;

@d(c = "net.daum.android.cafe.v5.presentation.base.CafeStateStore$setup$1", f = "CafeStateStore.kt", i = {0, 0, 0, 0}, l = {97}, m = "invokeSuspend", n = {"$this$launch", "$this$select_u24lambda_u241$iv", "$i$f$select", "$i$a$-run-SelectKt$select$3$iv"}, s = {"L$0", "L$1", "I$0", "I$1"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeStateStore.setup.1 extends SuspendLambda implements p {
    int I$0;
    int I$1;
    private Object L$0;
    Object L$1;
    int label;

    public CafeStateStore.setup.1(CafeStateStore cafeStateStore0, kotlin.coroutines.d d0) {
        CafeStateStore.this = cafeStateStore0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeStateStore.setup.1(CafeStateStore.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CafeStateStore.setup.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        V v0 = (V)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        int v1 = this.label;
        if(v1 != 0) {
            if(v1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
            m m0 = (m)this.L$1;
        }
        r.throwOnFailure(object0);
        while(W.isActive(v0)) {
            m m1 = new m(this.getContext());
            m1.invoke(CafeStateStore.access$getSetStateChannel$p(CafeStateStore.this).getOnReceive(), new p(null) {
                Object L$0;
                Object L$1;
                int label;

                {
                    CafeStateStore.this = cafeStateStore0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                    kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.base.CafeStateStore.setup.1.1.1(CafeStateStore.this, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                public final Object invoke(l l0, kotlin.coroutines.d d0) {
                    return ((net.daum.android.cafe.v5.presentation.base.CafeStateStore.setup.1.1.1)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((l)object0), ((kotlin.coroutines.d)object1));
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    l l0 = (l)this.L$0;
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            s s0 = (s)l0.invoke(CafeStateStore.this.getState$app_prodRelease());
                            if(!A.areEqual(s0, CafeStateStore.this.getState$app_prodRelease())) {
                                CafeStateStore.this.setState$app_prodRelease(s0);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.label = 1;
                                if(CafeStateStore.this.emit(CafeStateStore.this.getStateFlow$app_prodRelease(), s0, this) == object1) {
                                    return object1;
                                }
                            }
                            return L.INSTANCE;
                        }
                        case 1: {
                            s s1 = (s)this.L$1;
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                }
            });
            m1.invoke(CafeStateStore.access$getWithStateChannel$p(CafeStateStore.this).getOnReceive(), new p(null) {
                Object L$0;
                int label;

                {
                    CafeStateStore.this = cafeStateStore0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                    kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.base.CafeStateStore.setup.1.1.2(CafeStateStore.this, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                public final Object invoke(l l0, kotlin.coroutines.d d0) {
                    return ((net.daum.android.cafe.v5.presentation.base.CafeStateStore.setup.1.1.2)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((l)object0), ((kotlin.coroutines.d)object1));
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    l l0 = (l)this.L$0;
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    l0.invoke(CafeStateStore.this.getState$app_prodRelease());
                    return L.INSTANCE;
                }
            });
            this.L$0 = v0;
            this.L$1 = null;
            this.I$0 = 0;
            this.I$1 = 0;
            this.label = 1;
            if(m1.doSelect(this) == object1) {
                return object1;
            }
            if(false) {
                break;
            }
        }
        return L.INSTANCE;
    }
}

