package androidx.room;

import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.i;

public final class ObservedTableVersions {
    public final P a;

    public ObservedTableVersions(int v) {
        super();
        this.a = f0.MutableStateFlow(new int[v]);
    }

    public final Object collect(i i0, d d0) {
        androidx.room.ObservedTableVersions.collect.1 observedTableVersions$collect$10;
        if(d0 instanceof androidx.room.ObservedTableVersions.collect.1) {
            observedTableVersions$collect$10 = (androidx.room.ObservedTableVersions.collect.1)d0;
            int v = observedTableVersions$collect$10.label;
            if((v & 0x80000000) == 0) {
                observedTableVersions$collect$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        ObservedTableVersions.this = observedTableVersions0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ObservedTableVersions.this.collect(null, this);
                    }
                };
            }
            else {
                observedTableVersions$collect$10.label = v ^ 0x80000000;
            }
        }
        else {
            observedTableVersions$collect$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    ObservedTableVersions.this = observedTableVersions0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ObservedTableVersions.this.collect(null, this);
                }
            };
        }
        Object object0 = observedTableVersions$collect$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(observedTableVersions$collect$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                observedTableVersions$collect$10.label = 1;
                if(((StateFlowImpl)this.a).collect(i0, observedTableVersions$collect$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new KotlinNothingValueException();
    }

    public final void increment(Set set0) {
        A.checkNotNullParameter(set0, "tableIds");
        if(set0.isEmpty()) {
            return;
        }
        do {
            StateFlowImpl stateFlowImpl0 = (StateFlowImpl)this.a;
            Object object0 = stateFlowImpl0.getValue();
            int[] arr_v = (int[])object0;
            int[] arr_v1 = new int[arr_v.length];
            for(int v = 0; v < arr_v.length; ++v) {
                arr_v1[v] = set0.contains(v) ? arr_v[v] + 1 : arr_v[v];
            }
        }
        while(!stateFlowImpl0.compareAndSet(object0, arr_v1));
    }
}

