package androidx.room;

import java.util.ArrayList;
import java.util.Set;
import kotlin.L;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class TriggerBasedInvalidationTracker.createFlow.1.2 implements i {
    public final Ref.ObjectRef b;
    public final boolean c;
    public final i d;
    public final String[] e;
    public final int[] f;

    public TriggerBasedInvalidationTracker.createFlow.1.2(Ref.ObjectRef ref$ObjectRef0, boolean z, i i0, String[] arr_s, int[] arr_v) {
        super();
        this.b = ref$ObjectRef0;
        this.c = z;
        this.d = i0;
        this.e = arr_s;
        this.f = arr_v;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((int[])object0), d0);
    }

    public final Object emit(int[] arr_v, d d0) {
        TriggerBasedInvalidationTracker.createFlow.1.2 triggerBasedInvalidationTracker$createFlow$1$20;
        androidx.room.TriggerBasedInvalidationTracker.createFlow.1.2.emit.1 triggerBasedInvalidationTracker$createFlow$1$2$emit$10;
        if(d0 instanceof androidx.room.TriggerBasedInvalidationTracker.createFlow.1.2.emit.1) {
            triggerBasedInvalidationTracker$createFlow$1$2$emit$10 = (androidx.room.TriggerBasedInvalidationTracker.createFlow.1.2.emit.1)d0;
            int v = triggerBasedInvalidationTracker$createFlow$1$2$emit$10.label;
            if((v & 0x80000000) == 0) {
                triggerBasedInvalidationTracker$createFlow$1$2$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        TriggerBasedInvalidationTracker.createFlow.1.2.this = triggerBasedInvalidationTracker$createFlow$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TriggerBasedInvalidationTracker.createFlow.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                triggerBasedInvalidationTracker$createFlow$1$2$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            triggerBasedInvalidationTracker$createFlow$1$2$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    TriggerBasedInvalidationTracker.createFlow.1.2.this = triggerBasedInvalidationTracker$createFlow$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TriggerBasedInvalidationTracker.createFlow.1.2.this.emit(null, this);
                }
            };
        }
        Object object0 = triggerBasedInvalidationTracker$createFlow$1$2$emit$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(triggerBasedInvalidationTracker$createFlow$1$2$emit$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.ObjectRef ref$ObjectRef0 = this.b;
                String[] arr_s = this.e;
                i i0 = this.d;
                if(ref$ObjectRef0.element != null) {
                    ArrayList arrayList0 = new ArrayList();
                    int v1 = 0;
                    for(int v2 = 0; v1 < arr_s.length; ++v2) {
                        String s = arr_s[v1];
                        Object object2 = ref$ObjectRef0.element;
                        if(object2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        int v3 = this.f[v2];
                        if(((int[])object2)[v3] != arr_v[v3]) {
                            arrayList0.add(s);
                        }
                        ++v1;
                    }
                    if(!arrayList0.isEmpty()) {
                        Set set1 = s0.toSet(arrayList0);
                        triggerBasedInvalidationTracker$createFlow$1$2$emit$10.L$0 = this;
                        triggerBasedInvalidationTracker$createFlow$1$2$emit$10.L$1 = arr_v;
                        triggerBasedInvalidationTracker$createFlow$1$2$emit$10.label = 2;
                        if(i0.emit(set1, triggerBasedInvalidationTracker$createFlow$1$2$emit$10) == object1) {
                            return object1;
                        }
                    }
                }
                else if(this.c) {
                    Set set0 = b0.toSet(arr_s);
                    triggerBasedInvalidationTracker$createFlow$1$2$emit$10.L$0 = this;
                    triggerBasedInvalidationTracker$createFlow$1$2$emit$10.L$1 = arr_v;
                    triggerBasedInvalidationTracker$createFlow$1$2$emit$10.label = 1;
                    if(i0.emit(set0, triggerBasedInvalidationTracker$createFlow$1$2$emit$10) == object1) {
                        return object1;
                    }
                }
                triggerBasedInvalidationTracker$createFlow$1$20 = this;
                break;
            }
            case 1: 
            case 2: {
                arr_v = (int[])triggerBasedInvalidationTracker$createFlow$1$2$emit$10.L$1;
                triggerBasedInvalidationTracker$createFlow$1$20 = (TriggerBasedInvalidationTracker.createFlow.1.2)triggerBasedInvalidationTracker$createFlow$1$2$emit$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        triggerBasedInvalidationTracker$createFlow$1$20.b.element = arr_v;
        return L.INSTANCE;
    }
}

