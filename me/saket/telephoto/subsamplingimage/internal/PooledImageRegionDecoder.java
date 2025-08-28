package me.saket.telephoto.subsamplingimage.internal;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;

public final class PooledImageRegionDecoder implements s {
    public static final u Companion;
    public final long a;
    public final ExifMetadata.ImageOrientation b;
    public final ResourcePool c;
    public static Integer d;

    static {
        PooledImageRegionDecoder.Companion = new u(null);
    }

    public PooledImageRegionDecoder(long v, ExifMetadata.ImageOrientation exifMetadata$ImageOrientation0, ResourcePool resourcePool0, kotlin.jvm.internal.s s0) {
        super();
        this.a = v;
        this.b = exifMetadata$ImageOrientation0;
        this.c = resourcePool0;
    }

    @Override  // me.saket.telephoto.subsamplingimage.internal.s
    public Object decodeRegion(h h0, d d0) {
        me.saket.telephoto.subsamplingimage.internal.PooledImageRegionDecoder.decodeRegion.2 pooledImageRegionDecoder$decodeRegion$20 = new p(null) {
            final h $region;
            Object L$0;
            int label;

            {
                this.$region = h0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new me.saket.telephoto.subsamplingimage.internal.PooledImageRegionDecoder.decodeRegion.2(this.$region, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((s)object0), ((d)object1));
            }

            public final Object invoke(s s0, d d0) {
                return ((me.saket.telephoto.subsamplingimage.internal.PooledImageRegionDecoder.decodeRegion.2)this.create(s0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = ((s)this.L$0).decodeRegion(this.$region, this);
                        return object0 == object1 ? object1 : object0;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        return this.c.borrow(pooledImageRegionDecoder$decodeRegion$20, d0);
    }

    @Override  // me.saket.telephoto.subsamplingimage.internal.s
    public ExifMetadata.ImageOrientation getImageOrientation() {
        return this.b;
    }

    @Override  // me.saket.telephoto.subsamplingimage.internal.s
    public long getImageSize-YbymL2g() {
        return this.a;
    }

    @Override  // me.saket.telephoto.subsamplingimage.internal.s
    public void recycle() {
        for(Object object0: this.c.getResources()) {
            ((s)object0).recycle();
        }
    }
}

