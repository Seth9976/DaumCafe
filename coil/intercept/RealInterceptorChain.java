package coil.intercept;

import coil.h;
import coil.request.l;
import coil.request.m;
import coil.request.n;
import coil.size.j;
import java.util.List;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class RealInterceptorChain implements c {
    public final l a;
    public final List b;
    public final int c;
    public final l d;
    public final j e;
    public final h f;
    public final boolean g;

    public RealInterceptorChain(l l0, List list0, int v, l l1, j j0, h h0, boolean z) {
        super();
        this.a = l0;
        this.b = list0;
        this.c = v;
        this.d = l1;
        this.e = j0;
        this.f = h0;
        this.g = z;
    }

    public final void a(l l0, d d0) {
        l l1 = this.a;
        if(l0.getContext() != l1.getContext()) {
            throw new IllegalStateException(("Interceptor \'" + d0 + "\' cannot modify the request\'s context.").toString());
        }
        if(l0.getData() == n.INSTANCE) {
            throw new IllegalStateException(("Interceptor \'" + d0 + "\' cannot set the request\'s data to null.").toString());
        }
        if(l0.getTarget() != l1.getTarget()) {
            throw new IllegalStateException(("Interceptor \'" + d0 + "\' cannot modify the request\'s target.").toString());
        }
        if(l0.getLifecycle() != l1.getLifecycle()) {
            throw new IllegalStateException(("Interceptor \'" + d0 + "\' cannot modify the request\'s lifecycle.").toString());
        }
        if(l0.getSizeResolver() != l1.getSizeResolver()) {
            throw new IllegalStateException(("Interceptor \'" + d0 + "\' cannot modify the request\'s size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
        }
    }

    public static RealInterceptorChain b(RealInterceptorChain realInterceptorChain0, int v, l l0, j j0, int v1) {
        if((v1 & 1) != 0) {
            v = realInterceptorChain0.c;
        }
        if((v1 & 2) != 0) {
            l0 = realInterceptorChain0.getRequest();
        }
        if((v1 & 4) != 0) {
            j0 = realInterceptorChain0.getSize();
        }
        return new RealInterceptorChain(realInterceptorChain0.a, realInterceptorChain0.b, v, l0, j0, realInterceptorChain0.f, realInterceptorChain0.g);
    }

    public final h getEventListener() {
        return this.f;
    }

    public final int getIndex() {
        return this.c;
    }

    public final l getInitialRequest() {
        return this.a;
    }

    public final List getInterceptors() {
        return this.b;
    }

    @Override  // coil.intercept.c
    public l getRequest() {
        return this.d;
    }

    @Override  // coil.intercept.c
    public j getSize() {
        return this.e;
    }

    public final boolean isPlaceholderCached() {
        return this.g;
    }

    @Override  // coil.intercept.c
    public Object proceed(l l0, kotlin.coroutines.d d0) {
        d d2;
        RealInterceptorChain realInterceptorChain1;
        coil.intercept.RealInterceptorChain.proceed.1 realInterceptorChain$proceed$10;
        if(d0 instanceof coil.intercept.RealInterceptorChain.proceed.1) {
            realInterceptorChain$proceed$10 = (coil.intercept.RealInterceptorChain.proceed.1)d0;
            int v = realInterceptorChain$proceed$10.label;
            if((v & 0x80000000) == 0) {
                realInterceptorChain$proceed$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        RealInterceptorChain.this = realInterceptorChain0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return RealInterceptorChain.this.proceed(null, this);
                    }
                };
            }
            else {
                realInterceptorChain$proceed$10.label = v ^ 0x80000000;
            }
        }
        else {
            realInterceptorChain$proceed$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    RealInterceptorChain.this = realInterceptorChain0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return RealInterceptorChain.this.proceed(null, this);
                }
            };
        }
        Object object0 = realInterceptorChain$proceed$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(realInterceptorChain$proceed$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                List list0 = this.b;
                int v1 = this.c;
                if(v1 > 0) {
                    this.a(l0, ((d)list0.get(v1 - 1)));
                }
                d d1 = (d)list0.get(v1);
                RealInterceptorChain realInterceptorChain0 = RealInterceptorChain.b(this, v1 + 1, l0, null, 4);
                realInterceptorChain$proceed$10.L$0 = this;
                realInterceptorChain$proceed$10.L$1 = d1;
                realInterceptorChain$proceed$10.label = 1;
                Object object2 = d1.intercept(realInterceptorChain0, realInterceptorChain$proceed$10);
                if(object2 == object1) {
                    return object1;
                }
                realInterceptorChain1 = this;
                object0 = object2;
                d2 = d1;
                break;
            }
            case 1: {
                d2 = (d)realInterceptorChain$proceed$10.L$1;
                realInterceptorChain1 = (RealInterceptorChain)realInterceptorChain$proceed$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        realInterceptorChain1.a(((m)object0).getRequest(), d2);
        return (m)object0;
    }

    @Override  // coil.intercept.c
    public c withRequest(l l0) {
        int v = this.c;
        if(v > 0) {
            this.a(l0, ((d)this.b.get(v - 1)));
        }
        return RealInterceptorChain.b(this, 0, l0, null, 5);
    }

    @Override  // coil.intercept.c
    public c withSize(j j0) {
        return RealInterceptorChain.b(this, 0, null, j0, 3);
    }
}

