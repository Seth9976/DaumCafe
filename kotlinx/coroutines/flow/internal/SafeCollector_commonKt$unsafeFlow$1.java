package kotlinx.coroutines.flow.internal;

import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class SafeCollector_commonKt.unsafeFlow.1 implements h {
    public final p b;

    public SafeCollector_commonKt.unsafeFlow.1(p p0) {
        this.b = p0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        Object object0 = this.b.invoke(i0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0xB0)
        public final class kotlinx.coroutines.flow.internal.SafeCollector_commonKt.unsafeFlow.1.collect.1 extends ContinuationImpl {
            int label;
            Object result;

            public kotlinx.coroutines.flow.internal.SafeCollector_commonKt.unsafeFlow.1.collect.1(SafeCollector_commonKt.unsafeFlow.1 safeCollector_commonKt$unsafeFlow$10, d d0) {
                SafeCollector_commonKt.unsafeFlow.1.this = safeCollector_commonKt$unsafeFlow$10;
                super(d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                this.result = object0;
                this.label |= 0x80000000;
                return SafeCollector_commonKt.unsafeFlow.1.this.collect(null, this);
            }
        }

    }

    public Object collect$$forInline(i i0, d d0) {
        new kotlinx.coroutines.flow.internal.SafeCollector_commonKt.unsafeFlow.1.collect.1(this, d0);
        this.b.invoke(i0, d0);
        return L.INSTANCE;
    }
}

