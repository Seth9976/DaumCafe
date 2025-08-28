package androidx.work.impl.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class WorkSpecDaoKt.dedup..inlined.map.1.2 implements i {
    public final i b;

    public WorkSpecDaoKt.dedup..inlined.map.1.2(i i0) {
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        androidx.work.impl.model.WorkSpecDaoKt.dedup..inlined.map.1.2.1 workSpecDaoKt$dedup$$inlined$map$1$2$10;
        if(d0 instanceof androidx.work.impl.model.WorkSpecDaoKt.dedup..inlined.map.1.2.1) {
            workSpecDaoKt$dedup$$inlined$map$1$2$10 = (androidx.work.impl.model.WorkSpecDaoKt.dedup..inlined.map.1.2.1)d0;
            int v = workSpecDaoKt$dedup$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                workSpecDaoKt$dedup$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        WorkSpecDaoKt.dedup..inlined.map.1.2.this = workSpecDaoKt$dedup$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return WorkSpecDaoKt.dedup..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                workSpecDaoKt$dedup$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            workSpecDaoKt$dedup$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    WorkSpecDaoKt.dedup..inlined.map.1.2.this = workSpecDaoKt$dedup$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return WorkSpecDaoKt.dedup..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = workSpecDaoKt$dedup$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(workSpecDaoKt$dedup$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(((List)object0), 10));
                for(Object object3: ((List)object0)) {
                    arrayList0.add(((J)object3).toWorkInfo());
                }
                workSpecDaoKt$dedup$$inlined$map$1$2$10.label = 1;
                return this.b.emit(arrayList0, workSpecDaoKt$dedup$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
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

