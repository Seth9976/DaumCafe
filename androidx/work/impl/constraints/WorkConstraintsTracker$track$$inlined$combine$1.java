package androidx.work.impl.constraints;

import U7.a;
import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.internal.CombineKt;

public final class WorkConstraintsTracker.track..inlined.combine.1 implements h {
    public final h[] b;

    public WorkConstraintsTracker.track..inlined.combine.1(h[] arr_h) {
        this.b = arr_h;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        androidx.work.impl.constraints.WorkConstraintsTracker.track..inlined.combine.1.2 workConstraintsTracker$track$$inlined$combine$1$20 = new a() {
            final h[] $flowArray;

            {
                this.$flowArray = arr_h;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Object[] invoke() {
                return new androidx.work.impl.constraints.d[this.$flowArray.length];
            }
        };
        androidx.work.impl.constraints.WorkConstraintsTracker.track..inlined.combine.1.3 workConstraintsTracker$track$$inlined$combine$1$30 = new q() {
            private Object L$0;
            Object L$1;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Object[])object1), ((d)object2));
            }

            public final Object invoke(i i0, Object[] arr_object, d d0) {
                androidx.work.impl.constraints.WorkConstraintsTracker.track..inlined.combine.1.3 workConstraintsTracker$track$$inlined$combine$1$30 = new androidx.work.impl.constraints.WorkConstraintsTracker.track..inlined.combine.1.3(d0);
                workConstraintsTracker$track$$inlined$combine$1$30.L$0 = i0;
                workConstraintsTracker$track$$inlined$combine$1$30.L$1 = arr_object;
                return workConstraintsTracker$track$$inlined$combine$1$30.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                androidx.work.impl.constraints.d d0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        androidx.work.impl.constraints.d[] arr_d = (androidx.work.impl.constraints.d[])(((Object[])this.L$1));
                        for(int v = 0; true; ++v) {
                            d0 = null;
                            if(v >= arr_d.length) {
                                break;
                            }
                            androidx.work.impl.constraints.d d1 = arr_d[v];
                            if(!A.areEqual(d1, b.INSTANCE)) {
                                d0 = d1;
                                break;
                            }
                        }
                        if(d0 == null) {
                            d0 = b.INSTANCE;
                        }
                        this.label = 1;
                        return i0.emit(d0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        Object object0 = CombineKt.combineInternal(i0, this.b, workConstraintsTracker$track$$inlined$combine$1$20, workConstraintsTracker$track$$inlined$combine$1$30, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

