package me.saket.telephoto.zoomable.coil;

import coil.size.k;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

public final class CoilImageSource.resolve.resolver.1.1 implements k {
    public final a b;
    public final h c;

    public CoilImageSource.resolve.resolver.1.1(a a0, h h0) {
        super();
        this.b = a0;
        this.c = h0;
    }

    @Override  // coil.size.k
    public final Object size(d d0) {
        me.saket.telephoto.zoomable.coil.CoilImageSource.resolve.resolver.1.1.size.1 coilImageSource$resolve$resolver$1$1$size$10;
        if(d0 instanceof me.saket.telephoto.zoomable.coil.CoilImageSource.resolve.resolver.1.1.size.1) {
            coilImageSource$resolve$resolver$1$1$size$10 = (me.saket.telephoto.zoomable.coil.CoilImageSource.resolve.resolver.1.1.size.1)d0;
            int v = coilImageSource$resolve$resolver$1$1$size$10.label;
            if((v & 0x80000000) == 0) {
                coilImageSource$resolve$resolver$1$1$size$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        CoilImageSource.resolve.resolver.1.1.this = coilImageSource$resolve$resolver$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CoilImageSource.resolve.resolver.1.1.this.size(this);
                    }
                };
            }
            else {
                coilImageSource$resolve$resolver$1$1$size$10.label = v ^ 0x80000000;
            }
        }
        else {
            coilImageSource$resolve$resolver$1$1$size$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    CoilImageSource.resolve.resolver.1.1.this = coilImageSource$resolve$resolver$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CoilImageSource.resolve.resolver.1.1.this.size(this);
                }
            };
        }
        Object object0 = coilImageSource$resolve$resolver$1$1$size$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(coilImageSource$resolve$resolver$1$1$size$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                a a0 = this.b;
                coilImageSource$resolve$resolver$1$1$size$10.L$0 = a0;
                coilImageSource$resolve$resolver$1$1$size$10.label = 1;
                Object object2 = j.first(this.c, coilImageSource$resolve$resolver$1$1$size$10);
                return object2 == object1 ? object1 : a.access$toCoilSize-uvyYCjk(a0, ((O.r)object2).unbox-impl());
            }
            case 1: {
                a a1 = (a)coilImageSource$resolve$resolver$1$1$size$10.L$0;
                r.throwOnFailure(object0);
                return a.access$toCoilSize-uvyYCjk(a1, ((O.r)object0).unbox-impl());
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

