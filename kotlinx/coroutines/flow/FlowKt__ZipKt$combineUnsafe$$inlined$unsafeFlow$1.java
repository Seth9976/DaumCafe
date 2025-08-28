package kotlinx.coroutines.flow;

import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.internal.CombineKt;

public final class FlowKt__ZipKt.combineUnsafe..inlined.unsafeFlow.1 implements h {
    public final h[] b;
    public final p c;

    public FlowKt__ZipKt.combineUnsafe..inlined.unsafeFlow.1(h[] arr_h, p p0) {
        this.b = arr_h;
        this.c = p0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        A.needClassReification();
        FlowKt__ZipKt.combineUnsafe.1.1 flowKt__ZipKt$combineUnsafe$1$10 = new FlowKt__ZipKt.combineUnsafe.1.1(this.c, null);
        Object object0 = CombineKt.combineInternal(i0, this.b, FlowKt__ZipKt.access$nullArrayFactory(), flowKt__ZipKt$combineUnsafe$1$10, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        public final class kotlinx.coroutines.flow.FlowKt__ZipKt.combineUnsafe..inlined.unsafeFlow.1.1 extends ContinuationImpl {
            int label;
            Object result;

            public kotlinx.coroutines.flow.FlowKt__ZipKt.combineUnsafe..inlined.unsafeFlow.1.1(FlowKt__ZipKt.combineUnsafe..inlined.unsafeFlow.1 flowKt__ZipKt$combineUnsafe$$inlined$unsafeFlow$10, d d0) {
                FlowKt__ZipKt.combineUnsafe..inlined.unsafeFlow.1.this = flowKt__ZipKt$combineUnsafe$$inlined$unsafeFlow$10;
                super(d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                this.result = object0;
                this.label |= 0x80000000;
                return FlowKt__ZipKt.combineUnsafe..inlined.unsafeFlow.1.this.collect(null, this);
            }
        }

    }

    public Object collect$$forInline(i i0, d d0) {
        new kotlinx.coroutines.flow.FlowKt__ZipKt.combineUnsafe..inlined.unsafeFlow.1.1(this, d0);
        A.needClassReification();
        FlowKt__ZipKt.combineUnsafe.1.1 flowKt__ZipKt$combineUnsafe$1$10 = new FlowKt__ZipKt.combineUnsafe.1.1(this.c, null);
        CombineKt.combineInternal(i0, this.b, FlowKt__ZipKt.access$nullArrayFactory(), flowKt__ZipKt$combineUnsafe$1$10, d0);
        return L.INSTANCE;
    }
}

