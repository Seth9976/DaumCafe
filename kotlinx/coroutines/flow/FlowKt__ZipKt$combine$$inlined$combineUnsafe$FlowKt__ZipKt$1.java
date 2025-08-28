package kotlinx.coroutines.flow;

import U7.a;
import U7.q;
import U7.r;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.internal.CombineKt;

public final class FlowKt__ZipKt.combine..inlined.combineUnsafe.FlowKt__ZipKt.1 implements h {
    public final h[] b;
    public final r c;

    public FlowKt__ZipKt.combine..inlined.combineUnsafe.FlowKt__ZipKt.1(h[] arr_h, r r0) {
        this.b = arr_h;
        this.c = r0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        a a0 = FlowKt__ZipKt.access$nullArrayFactory();
        kotlinx.coroutines.flow.FlowKt__ZipKt.combine..inlined.combineUnsafe.FlowKt__ZipKt.1.2 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$20 = new q(this.c) {
            final r $transform$inlined;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$transform$inlined = r0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Object[])object1), ((d)object2));
            }

            public final Object invoke(i i0, Object[] arr_object, d d0) {
                kotlinx.coroutines.flow.FlowKt__ZipKt.combine..inlined.combineUnsafe.FlowKt__ZipKt.1.2 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$20 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combine..inlined.combineUnsafe.FlowKt__ZipKt.1.2(d0, this.$transform$inlined);
                flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$20.L$0 = i0;
                flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$20.L$1 = arr_object;
                return flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        i0 = (i)this.L$0;
                        Object[] arr_object = (Object[])this.L$1;
                        this.L$0 = i0;
                        this.label = 1;
                        object0 = this.$transform$inlined.invoke(arr_object[0], arr_object[1], arr_object[2], this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        i0 = (i)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.L$0 = null;
                this.label = 2;
                return i0.emit(object0, this) == object1 ? object1 : L.INSTANCE;
            }
        };
        Object object0 = CombineKt.combineInternal(i0, this.b, a0, flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$20, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

