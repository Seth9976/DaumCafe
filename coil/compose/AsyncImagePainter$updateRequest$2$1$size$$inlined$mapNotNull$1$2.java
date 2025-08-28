package coil.compose;

import coil.size.j;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class AsyncImagePainter.updateRequest.2.1.size..inlined.mapNotNull.1.2 implements i {
    public final i b;

    public AsyncImagePainter.updateRequest.2.1.size..inlined.mapNotNull.1.2(i i0) {
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        coil.compose.AsyncImagePainter.updateRequest.2.1.size..inlined.mapNotNull.1.2.1 asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$10;
        if(d0 instanceof coil.compose.AsyncImagePainter.updateRequest.2.1.size..inlined.mapNotNull.1.2.1) {
            asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$10 = (coil.compose.AsyncImagePainter.updateRequest.2.1.size..inlined.mapNotNull.1.2.1)d0;
            int v = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$10.label;
            if((v & 0x80000000) == 0) {
                asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        AsyncImagePainter.updateRequest.2.1.size..inlined.mapNotNull.1.2.this = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AsyncImagePainter.updateRequest.2.1.size..inlined.mapNotNull.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    AsyncImagePainter.updateRequest.2.1.size..inlined.mapNotNull.1.2.this = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AsyncImagePainter.updateRequest.2.1.size..inlined.mapNotNull.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                j j0 = l.access$toSizeOrNull-uvyYCjk(((O.r)object0).unbox-impl());
                if(j0 != null) {
                    asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$10.label = 1;
                    if(this.b.emit(j0, asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$10) == object2) {
                        return object2;
                    }
                }
                return L.INSTANCE;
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

