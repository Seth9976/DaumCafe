package kotlinx.coroutines.flow;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public abstract class FlowKt__CollectionKt {
    public static final Object toCollection(h h0, Collection collection0, d d0) {
        kotlinx.coroutines.flow.FlowKt__CollectionKt.toCollection.1 flowKt__CollectionKt$toCollection$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__CollectionKt.toCollection.1) {
            flowKt__CollectionKt$toCollection$10 = (kotlinx.coroutines.flow.FlowKt__CollectionKt.toCollection.1)d0;
            int v = flowKt__CollectionKt$toCollection$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__CollectionKt$toCollection$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return j.toCollection(null, null, this);
                    }
                };
            }
            else {
                flowKt__CollectionKt$toCollection$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__CollectionKt$toCollection$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return j.toCollection(null, null, this);
                }
            };
        }
        Object object0 = flowKt__CollectionKt$toCollection$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__CollectionKt$toCollection$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                p p0 = new p(collection0);
                flowKt__CollectionKt$toCollection$10.L$0 = collection0;
                flowKt__CollectionKt$toCollection$10.label = 1;
                return h0.collect(p0, flowKt__CollectionKt$toCollection$10) == object1 ? object1 : collection0;
            }
            case 1: {
                collection0 = (Collection)flowKt__CollectionKt$toCollection$10.L$0;
                r.throwOnFailure(object0);
                return collection0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object toList(h h0, List list0, d d0) {
        return j.toCollection(h0, list0, d0);
    }

    public static Object toList$default(h h0, List list0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = new ArrayList();
        }
        return j.toList(h0, list0, d0);
    }

    public static final Object toSet(h h0, Set set0, d d0) {
        return j.toCollection(h0, set0, d0);
    }

    public static Object toSet$default(h h0, Set set0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            set0 = new LinkedHashSet();
        }
        return j.toSet(h0, set0, d0);
    }
}

