package me.saket.telephoto.subsamplingimage.internal;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.i;

public final class BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1.1 implements i {
    public final i b;
    public final long c;

    public BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1.1(i i0, long v) {
        this.c = v;
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1.1 bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$10;
        me.saket.telephoto.subsamplingimage.internal.BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1.1.1 bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10;
        if(d0 instanceof me.saket.telephoto.subsamplingimage.internal.BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1.1.1) {
            bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10 = (me.saket.telephoto.subsamplingimage.internal.BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1.1.1)d0;
            int v = bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10.label;
            if((v & 0x80000000) == 0) {
                bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1.1.this = bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1.1.this.emit(null, this);
                    }
                };
            }
            else {
                bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10.label = v ^ 0x80000000;
            }
        }
        else {
            bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1.1.this = bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1.1.this.emit(null, this);
                }
            };
        }
        Object object1 = bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10.L$0 = this;
                bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10.label = 1;
                if(this.b.emit(object0, bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10) == object2) {
                    return object2;
                }
                bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$10 = this;
                break;
            }
            case 1: {
                bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$10 = (BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1.1)bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            case 2: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10.L$0 = null;
        bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10.label = 2;
        return DelayKt.delay-VtjQ1oo(bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$10.c, bitmapCache$throttleLatest-HG0u8IE$$inlined$transform$1$1$10) == object2 ? object2 : L.INSTANCE;
    }
}

