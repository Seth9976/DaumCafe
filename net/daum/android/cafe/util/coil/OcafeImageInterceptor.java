package net.daum.android.cafe.util.coil;

import O7.i;
import coil.intercept.RealInterceptorChain;
import coil.intercept.c;
import coil.intercept.d;
import coil.network.HttpException;
import coil.request.e;
import coil.request.l;
import coil.request.m;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.model.OcafeImageRequest;

public final class OcafeImageInterceptor implements d {
    public static final int $stable = 0;
    public static final a Companion = null;
    public static final int UNSUPPORTED_MEDIA_TYPE = 0x19F;

    static {
        OcafeImageInterceptor.Companion = new a(null);
    }

    public OcafeImageInterceptor() {
        super();
    }

    @Override  // coil.intercept.d
    public Object intercept(c c0, kotlin.coroutines.d d0) {
        Object object2;
        c c3;
        net.daum.android.cafe.util.coil.OcafeImageInterceptor.intercept.1 ocafeImageInterceptor$intercept$10;
        if(d0 instanceof net.daum.android.cafe.util.coil.OcafeImageInterceptor.intercept.1) {
            ocafeImageInterceptor$intercept$10 = (net.daum.android.cafe.util.coil.OcafeImageInterceptor.intercept.1)d0;
            int v = ocafeImageInterceptor$intercept$10.label;
            if((v & 0x80000000) == 0) {
                ocafeImageInterceptor$intercept$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        OcafeImageInterceptor.this = ocafeImageInterceptor0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OcafeImageInterceptor.this.intercept(null, this);
                    }
                };
            }
            else {
                ocafeImageInterceptor$intercept$10.label = v ^ 0x80000000;
            }
        }
        else {
            ocafeImageInterceptor$intercept$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    OcafeImageInterceptor.this = ocafeImageInterceptor0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OcafeImageInterceptor.this.intercept(null, this);
                }
            };
        }
        Object object0 = ocafeImageInterceptor$intercept$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(ocafeImageInterceptor$intercept$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                c3 = (RealInterceptorChain)c0;
                object2 = ((RealInterceptorChain)c3).getRequest().getData();
                if(!(object2 instanceof OcafeImageRequest)) {
                    ocafeImageInterceptor$intercept$10.L$0 = null;
                    ocafeImageInterceptor$intercept$10.L$1 = null;
                    ocafeImageInterceptor$intercept$10.label = 1;
                    object0 = ((RealInterceptorChain)c3).proceed(((RealInterceptorChain)c3).getRequest(), ocafeImageInterceptor$intercept$10);
                    return object0 == object1 ? object1 : object0;
                }
                l l0 = ((RealInterceptorChain)c3).getRequest();
                String s = ((OcafeImageRequest)object2).getRequestUrl();
                l l1 = l0.newBuilder(l0.getContext()).data(s).build();
                ocafeImageInterceptor$intercept$10.L$0 = c3;
                ocafeImageInterceptor$intercept$10.L$1 = object2;
                ocafeImageInterceptor$intercept$10.label = 2;
                object0 = ((RealInterceptorChain)c3).proceed(l1, ocafeImageInterceptor$intercept$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                c c1 = (c)ocafeImageInterceptor$intercept$10.L$0;
                r.throwOnFailure(object0);
                return object0;
            }
            case 2: {
                object2 = ocafeImageInterceptor$intercept$10.L$1;
                c3 = (c)ocafeImageInterceptor$intercept$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 3: {
                Throwable throwable0 = (Throwable)ocafeImageInterceptor$intercept$10.L$3;
                m m0 = (m)ocafeImageInterceptor$intercept$10.L$2;
                c c2 = (c)ocafeImageInterceptor$intercept$10.L$0;
                r.throwOnFailure(object0);
                return (m)object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((m)object0) instanceof e) {
            Throwable throwable1 = ((e)(((m)object0))).getThrowable();
            if(throwable1 instanceof HttpException && ((HttpException)throwable1).getResponse().code() == 0x19F) {
                l l2 = ((RealInterceptorChain)c3).getRequest();
                String s1 = ((OcafeImageRequest)object2).getErrorUrl();
                l l3 = l2.newBuilder(l2.getContext()).data(s1).build();
                ocafeImageInterceptor$intercept$10.L$0 = i.nullOutSpilledVariable(((RealInterceptorChain)c3));
                ocafeImageInterceptor$intercept$10.L$1 = null;
                ocafeImageInterceptor$intercept$10.L$2 = null;
                ocafeImageInterceptor$intercept$10.L$3 = null;
                ocafeImageInterceptor$intercept$10.label = 3;
                object0 = ((RealInterceptorChain)c3).proceed(l3, ocafeImageInterceptor$intercept$10);
                return object0 == object1 ? object1 : ((m)object0);
            }
        }
        return (m)object0;
    }
}

