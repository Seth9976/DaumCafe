package kotlinx.coroutines.flow.internal;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.channels.C;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.i;

public final class CombineKt.zipImpl.1.1.second.1.1 implements i {
    public final y b;

    public CombineKt.zipImpl.1.1.second.1.1(y y0) {
        super();
        this.b = y0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1.second.1.1.emit.1 combineKt$zipImpl$1$1$second$1$1$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1.second.1.1.emit.1) {
            combineKt$zipImpl$1$1$second$1$1$emit$10 = (kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1.second.1.1.emit.1)d0;
            int v = combineKt$zipImpl$1$1$second$1$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                combineKt$zipImpl$1$1$second$1$1$emit$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        CombineKt.zipImpl.1.1.second.1.1.this = combineKt$zipImpl$1$1$second$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CombineKt.zipImpl.1.1.second.1.1.this.emit(null, this);
                    }
                };
            }
            else {
                combineKt$zipImpl$1$1$second$1$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            combineKt$zipImpl$1$1$second$1$1$emit$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    CombineKt.zipImpl.1.1.second.1.1.this = combineKt$zipImpl$1$1$second$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CombineKt.zipImpl.1.1.second.1.1.this.emit(null, this);
                }
            };
        }
        Object object1 = combineKt$zipImpl$1$1$second$1$1$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(combineKt$zipImpl$1$1$second$1$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                C c0 = this.b.getChannel();
                if(object0 == null) {
                    object0 = s.NULL;
                }
                combineKt$zipImpl$1$1$second$1$1$emit$10.label = 1;
                return c0.send(object0, combineKt$zipImpl$1$1$second$1$1$emit$10) == object2 ? object2 : L.INSTANCE;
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

