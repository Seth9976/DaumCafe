package me.saket.telephoto.subsamplingimage.internal;

import java.util.Map.Entry;
import java.util.Map;
import kotlin.L;
import kotlin.collections.F0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class BitmapCache.cachedBitmaps..inlined.map.1.2 implements i {
    public final i b;

    public BitmapCache.cachedBitmaps..inlined.map.1.2(i i0) {
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        me.saket.telephoto.subsamplingimage.internal.BitmapCache.cachedBitmaps..inlined.map.1.2.1 bitmapCache$cachedBitmaps$$inlined$map$1$2$10;
        if(d0 instanceof me.saket.telephoto.subsamplingimage.internal.BitmapCache.cachedBitmaps..inlined.map.1.2.1) {
            bitmapCache$cachedBitmaps$$inlined$map$1$2$10 = (me.saket.telephoto.subsamplingimage.internal.BitmapCache.cachedBitmaps..inlined.map.1.2.1)d0;
            int v = bitmapCache$cachedBitmaps$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                bitmapCache$cachedBitmaps$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        BitmapCache.cachedBitmaps..inlined.map.1.2.this = bitmapCache$cachedBitmaps$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return BitmapCache.cachedBitmaps..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                bitmapCache$cachedBitmaps$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            bitmapCache$cachedBitmaps$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    BitmapCache.cachedBitmaps..inlined.map.1.2.this = bitmapCache$cachedBitmaps$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return BitmapCache.cachedBitmaps..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = bitmapCache$cachedBitmaps$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(bitmapCache$cachedBitmaps$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Map map0 = F0.createMapBuilder(((Map)object0).size());
                for(Object object3: ((Map)object0).entrySet()) {
                    h h0 = (h)((Map.Entry)object3).getKey();
                    e e0 = (e)((Map.Entry)object3).getValue();
                    if(e0 instanceof me.saket.telephoto.subsamplingimage.internal.d) {
                        map0.put(h0, ((me.saket.telephoto.subsamplingimage.internal.d)e0).getBitmap());
                    }
                }
                Map map1 = F0.build(map0);
                bitmapCache$cachedBitmaps$$inlined$map$1$2$10.label = 1;
                return this.b.emit(map1, bitmapCache$cachedBitmaps$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

