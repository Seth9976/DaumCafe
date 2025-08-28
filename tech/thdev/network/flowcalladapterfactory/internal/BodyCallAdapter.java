package tech.thdev.network.flowcalladapterfactory.internal;

import O7.f;
import U7.l;
import U7.p;
import java.lang.reflect.Type;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.s;
import retrofit2.HttpException;
import retrofit2.d0;
import retrofit2.h;
import retrofit2.j;

public final class BodyCallAdapter implements j {
    public final Type a;

    public BodyCallAdapter(Type type0) {
        A.checkNotNullParameter(type0, "responseType");
        super();
        this.a = type0;
    }

    @Override  // retrofit2.j
    public Object adapt(h h0) {
        return this.adapt(h0);
    }

    public kotlinx.coroutines.flow.h adapt(h h0) {
        A.checkNotNullParameter(h0, "call");
        return kotlinx.coroutines.flow.j.flow(new p(null) {
            final h $call;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$call = h0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new tech.thdev.network.flowcalladapterfactory.internal.BodyCallAdapter.adapt.1(this.$call, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((tech.thdev.network.flowcalladapterfactory.internal.BodyCallAdapter.adapt.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i0 = (i)this.L$0;
                        this.L$0 = this.$call;
                        this.L$1 = i0;
                        this.label = 1;
                        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                        s0.initCancellability();
                        tech.thdev.network.flowcalladapterfactory.internal.BodyCallAdapter.adapt.1.1.1 bodyCallAdapter$adapt$1$1$10 = new l() {
                            final kotlinx.coroutines.r $continuation;

                            {
                                this.$continuation = r0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((d0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(d0 d00) {
                                Object object1;
                                A.checkNotNullParameter(d00, "response");
                                kotlinx.coroutines.r r0 = this.$continuation;
                                try {
                                    if(!d00.isSuccessful()) {
                                        throw new HttpException(d00);
                                    }
                                    Object object0 = d00.body();
                                    if(object0 == null) {
                                        throw new NullPointerException("Response body is null: " + d00);
                                    }
                                    object1 = object0;
                                }
                                catch(Throwable throwable0) {
                                    object1 = Result.constructor-impl(r.createFailure(throwable0));
                                }
                                r0.resumeWith(object1);
                            }
                        };
                        InternalUtilKt.registerCallback(this.$call, s0, bodyCallAdapter$adapt$1$1$10);
                        InternalUtilKt.registerOnCancellation(this.$call, s0);
                        object0 = s0.getResult();
                        if(object0 == a.getCOROUTINE_SUSPENDED()) {
                            f.probeCoroutineSuspended(this);
                        }
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        i0 = (i)this.L$1;
                        h h0 = (h)this.L$0;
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
                this.label = 2;
                return i0.emit(object0, this) == object1 ? object1 : L.INSTANCE;
            }
        });
    }

    @Override  // retrofit2.j
    public Type responseType() {
        return this.a;
    }
}

