package kotlinx.coroutines.flow.internal;

import kotlin.L;
import kotlin.collections.x0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.F1;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.flow.i;

public final class CombineKt.combineInternal.2.1.1 implements i {
    public final k b;
    public final int c;

    public CombineKt.combineInternal.2.1.1(k k0, int v) {
        super();
        this.b = k0;
        this.c = v;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        kotlinx.coroutines.flow.internal.CombineKt.combineInternal.2.1.1.emit.1 combineKt$combineInternal$2$1$1$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.internal.CombineKt.combineInternal.2.1.1.emit.1) {
            combineKt$combineInternal$2$1$1$emit$10 = (kotlinx.coroutines.flow.internal.CombineKt.combineInternal.2.1.1.emit.1)d0;
            int v = combineKt$combineInternal$2$1$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                combineKt$combineInternal$2$1$1$emit$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        CombineKt.combineInternal.2.1.1.this = combineKt$combineInternal$2$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CombineKt.combineInternal.2.1.1.this.emit(null, this);
                    }
                };
            }
            else {
                combineKt$combineInternal$2$1$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            combineKt$combineInternal$2$1$1$emit$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    CombineKt.combineInternal.2.1.1.this = combineKt$combineInternal$2$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CombineKt.combineInternal.2.1.1.this.emit(null, this);
                }
            };
        }
        Object object1 = combineKt$combineInternal$2$1$1$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(combineKt$combineInternal$2$1$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                x0 x00 = new x0(this.c, object0);
                combineKt$combineInternal$2$1$1$emit$10.label = 1;
                if(this.b.send(x00, combineKt$combineInternal$2$1$1$emit$10) == object2) {
                    return object2;
                }
                break;
            }
            case 1: {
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
        combineKt$combineInternal$2$1$1$emit$10.label = 2;
        return F1.yield(combineKt$combineInternal$2$1$1$emit$10) == object2 ? object2 : L.INSTANCE;
    }
}

