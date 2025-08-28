package me.saket.telephoto.subsamplingimage.internal;

import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

public final class PooledImageRegionDecoder.Companion.Factory.1 implements q {
    public final q a;

    public PooledImageRegionDecoder.Companion.Factory.1(q q0) {
        super();
        this.a = q0;
    }

    @Override  // me.saket.telephoto.subsamplingimage.internal.q
    public final Object create(r r0, d d0) {
        List list6;
        int v3;
        int v2;
        List list5;
        List list4;
        r r2;
        q q1;
        List list3;
        List list2;
        List list1;
        r r1;
        q q0;
        me.saket.telephoto.subsamplingimage.internal.PooledImageRegionDecoder.Companion.Factory.1.create.1 pooledImageRegionDecoder$Companion$Factory$1$create$10;
        if(d0 instanceof me.saket.telephoto.subsamplingimage.internal.PooledImageRegionDecoder.Companion.Factory.1.create.1) {
            pooledImageRegionDecoder$Companion$Factory$1$create$10 = (me.saket.telephoto.subsamplingimage.internal.PooledImageRegionDecoder.Companion.Factory.1.create.1)d0;
            int v = pooledImageRegionDecoder$Companion$Factory$1$create$10.label;
            if((v & 0x80000000) == 0) {
                pooledImageRegionDecoder$Companion$Factory$1$create$10 = new ContinuationImpl(d0) {
                    int I$0;
                    int I$1;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        PooledImageRegionDecoder.Companion.Factory.1.this = pooledImageRegionDecoder$Companion$Factory$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PooledImageRegionDecoder.Companion.Factory.1.this.create(null, this);
                    }
                };
            }
            else {
                pooledImageRegionDecoder$Companion$Factory$1$create$10.label = v ^ 0x80000000;
            }
        }
        else {
            pooledImageRegionDecoder$Companion$Factory$1$create$10 = new ContinuationImpl(d0) {
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    PooledImageRegionDecoder.Companion.Factory.1.this = pooledImageRegionDecoder$Companion$Factory$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PooledImageRegionDecoder.Companion.Factory.1.this.create(null, this);
                }
            };
        }
        Object object0 = pooledImageRegionDecoder$Companion$Factory$1$create$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(pooledImageRegionDecoder$Companion$Factory$1$create$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                List list0 = f0.createListBuilder();
                pooledImageRegionDecoder$Companion$Factory$1$create$10.L$0 = r0;
                q0 = this.a;
                pooledImageRegionDecoder$Companion$Factory$1$create$10.L$1 = q0;
                pooledImageRegionDecoder$Companion$Factory$1$create$10.L$2 = list0;
                pooledImageRegionDecoder$Companion$Factory$1$create$10.L$3 = list0;
                pooledImageRegionDecoder$Companion$Factory$1$create$10.L$4 = list0;
                pooledImageRegionDecoder$Companion$Factory$1$create$10.label = 1;
                Object object2 = q0.create(r0, pooledImageRegionDecoder$Companion$Factory$1$create$10);
                if(object2 == object1) {
                    return object1;
                }
                r1 = r0;
                list1 = list0;
                list2 = list1;
                object0 = object2;
                list3 = list2;
                goto label_37;
            }
            case 1: {
                list1 = (List)pooledImageRegionDecoder$Companion$Factory$1$create$10.L$4;
                list3 = (List)pooledImageRegionDecoder$Companion$Factory$1$create$10.L$3;
                list2 = (List)pooledImageRegionDecoder$Companion$Factory$1$create$10.L$2;
                q0 = (q)pooledImageRegionDecoder$Companion$Factory$1$create$10.L$1;
                r1 = (r)pooledImageRegionDecoder$Companion$Factory$1$create$10.L$0;
                kotlin.r.throwOnFailure(object0);
            label_37:
                list1.add(object0);
                long v1 = ((s)s0.first(list3)).getImageSize-YbymL2g();
                q1 = q0;
                r2 = r1;
                list4 = list2;
                list5 = list3;
                v2 = u.access$calculatePoolCount-O0kMr_c(PooledImageRegionDecoder.Companion, r1, v1) - 1;
                v3 = 0;
                goto label_57;
            }
            case 2: {
                v3 = pooledImageRegionDecoder$Companion$Factory$1$create$10.I$1;
                v2 = pooledImageRegionDecoder$Companion$Factory$1$create$10.I$0;
                list5 = (List)pooledImageRegionDecoder$Companion$Factory$1$create$10.L$4;
                list6 = (List)pooledImageRegionDecoder$Companion$Factory$1$create$10.L$3;
                list4 = (List)pooledImageRegionDecoder$Companion$Factory$1$create$10.L$2;
                q1 = (q)pooledImageRegionDecoder$Companion$Factory$1$create$10.L$1;
                r2 = (r)pooledImageRegionDecoder$Companion$Factory$1$create$10.L$0;
                kotlin.r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            list5.add(object0);
            ++v3;
            list5 = list6;
        label_57:
            if(v3 >= v2) {
                break;
            }
            pooledImageRegionDecoder$Companion$Factory$1$create$10.L$0 = r2;
            pooledImageRegionDecoder$Companion$Factory$1$create$10.L$1 = q1;
            pooledImageRegionDecoder$Companion$Factory$1$create$10.L$2 = list4;
            pooledImageRegionDecoder$Companion$Factory$1$create$10.L$3 = list5;
            pooledImageRegionDecoder$Companion$Factory$1$create$10.L$4 = list5;
            pooledImageRegionDecoder$Companion$Factory$1$create$10.I$0 = v2;
            pooledImageRegionDecoder$Companion$Factory$1$create$10.I$1 = v3;
            pooledImageRegionDecoder$Companion$Factory$1$create$10.label = 2;
            object0 = q1.create(r2, pooledImageRegionDecoder$Companion$Factory$1$create$10);
            if(object0 == object1) {
                return object1;
            }
            list6 = list5;
        }
        List list7 = f0.build(list4);
        return new PooledImageRegionDecoder(((s)s0.first(list7)).getImageSize-YbymL2g(), r2.getExif().getOrientation(), new ResourcePool(list7), null);
    }
}

