package kotlinx.coroutines.flow;

import U7.p;
import U7.q;
import java.util.NoSuchElementException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.n;
import kotlinx.coroutines.flow.internal.s;

public abstract class FlowKt__ReduceKt {
    public static final Object first(h h0, p p0, d d0) {
        FlowKt__ReduceKt.first..inlined.collectWhile.2 flowKt__ReduceKt$first$$inlined$collectWhile$21;
        AbortFlowException abortFlowException1;
        Ref.ObjectRef ref$ObjectRef1;
        p p1;
        kotlinx.coroutines.flow.FlowKt__ReduceKt.first.3 flowKt__ReduceKt$first$30;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt.first.3) {
            flowKt__ReduceKt$first$30 = (kotlinx.coroutines.flow.FlowKt__ReduceKt.first.3)d0;
            int v = flowKt__ReduceKt$first$30.label;
            if((v & 0x80000000) == 0) {
                flowKt__ReduceKt$first$30 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return j.first(null, null, this);
                    }
                };
            }
            else {
                flowKt__ReduceKt$first$30.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ReduceKt$first$30 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return j.first(null, null, this);
                }
            };
        }
        Object object0 = flowKt__ReduceKt$first$30.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ReduceKt$first$30.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                ref$ObjectRef0.element = s.NULL;
                FlowKt__ReduceKt.first..inlined.collectWhile.2 flowKt__ReduceKt$first$$inlined$collectWhile$20 = new FlowKt__ReduceKt.first..inlined.collectWhile.2(p0, ref$ObjectRef0);
                try {
                    flowKt__ReduceKt$first$30.L$0 = p0;
                    flowKt__ReduceKt$first$30.L$1 = ref$ObjectRef0;
                    flowKt__ReduceKt$first$30.L$2 = flowKt__ReduceKt$first$$inlined$collectWhile$20;
                    flowKt__ReduceKt$first$30.label = 1;
                    if(h0.collect(flowKt__ReduceKt$first$$inlined$collectWhile$20, flowKt__ReduceKt$first$30) == object1) {
                        return object1;
                    }
                }
                catch(AbortFlowException abortFlowException0) {
                    p1 = p0;
                    ref$ObjectRef1 = ref$ObjectRef0;
                    abortFlowException1 = abortFlowException0;
                    flowKt__ReduceKt$first$$inlined$collectWhile$21 = flowKt__ReduceKt$first$$inlined$collectWhile$20;
                    n.checkOwnership(abortFlowException1, flowKt__ReduceKt$first$$inlined$collectWhile$21);
                    break;
                }
                p1 = p0;
                ref$ObjectRef1 = ref$ObjectRef0;
                break;
            }
            case 1: {
                flowKt__ReduceKt$first$$inlined$collectWhile$21 = (FlowKt__ReduceKt.first..inlined.collectWhile.2)flowKt__ReduceKt$first$30.L$2;
                ref$ObjectRef1 = (Ref.ObjectRef)flowKt__ReduceKt$first$30.L$1;
                p1 = (p)flowKt__ReduceKt$first$30.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(AbortFlowException abortFlowException1) {
                }
                n.checkOwnership(abortFlowException1, flowKt__ReduceKt$first$$inlined$collectWhile$21);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Object object2 = ref$ObjectRef1.element;
        if(object2 == s.NULL) {
            throw new NoSuchElementException("Expected at least one element matching the predicate " + p1);
        }
        return object2;
    }

    public static final Object first(h h0, d d0) {
        y y1;
        AbortFlowException abortFlowException1;
        Ref.ObjectRef ref$ObjectRef1;
        kotlinx.coroutines.flow.FlowKt__ReduceKt.first.1 flowKt__ReduceKt$first$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt.first.1) {
            flowKt__ReduceKt$first$10 = (kotlinx.coroutines.flow.FlowKt__ReduceKt.first.1)d0;
            int v = flowKt__ReduceKt$first$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ReduceKt$first$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return j.first(null, this);
                    }
                };
            }
            else {
                flowKt__ReduceKt$first$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ReduceKt$first$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return j.first(null, this);
                }
            };
        }
        Object object0 = flowKt__ReduceKt$first$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ReduceKt$first$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                ref$ObjectRef0.element = s.NULL;
                y y0 = new y(ref$ObjectRef0);
                try {
                    flowKt__ReduceKt$first$10.L$0 = ref$ObjectRef0;
                    flowKt__ReduceKt$first$10.L$1 = y0;
                    flowKt__ReduceKt$first$10.label = 1;
                    if(h0.collect(y0, flowKt__ReduceKt$first$10) == object1) {
                        return object1;
                    }
                }
                catch(AbortFlowException abortFlowException0) {
                    ref$ObjectRef1 = ref$ObjectRef0;
                    abortFlowException1 = abortFlowException0;
                    y1 = y0;
                    n.checkOwnership(abortFlowException1, y1);
                    break;
                }
                ref$ObjectRef1 = ref$ObjectRef0;
                break;
            }
            case 1: {
                y1 = (y)flowKt__ReduceKt$first$10.L$1;
                ref$ObjectRef1 = (Ref.ObjectRef)flowKt__ReduceKt$first$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(AbortFlowException abortFlowException1) {
                }
                n.checkOwnership(abortFlowException1, y1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Object object2 = ref$ObjectRef1.element;
        if(object2 == s.NULL) {
            throw new NoSuchElementException("Expected at least one element");
        }
        return object2;
    }

    public static final Object firstOrNull(h h0, p p0, d d0) {
        FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2 flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$21;
        AbortFlowException abortFlowException1;
        Ref.ObjectRef ref$ObjectRef1;
        kotlinx.coroutines.flow.FlowKt__ReduceKt.firstOrNull.3 flowKt__ReduceKt$firstOrNull$30;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt.firstOrNull.3) {
            flowKt__ReduceKt$firstOrNull$30 = (kotlinx.coroutines.flow.FlowKt__ReduceKt.firstOrNull.3)d0;
            int v = flowKt__ReduceKt$firstOrNull$30.label;
            if((v & 0x80000000) == 0) {
                flowKt__ReduceKt$firstOrNull$30 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return j.firstOrNull(null, null, this);
                    }
                };
            }
            else {
                flowKt__ReduceKt$firstOrNull$30.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ReduceKt$firstOrNull$30 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return j.firstOrNull(null, null, this);
                }
            };
        }
        Object object0 = flowKt__ReduceKt$firstOrNull$30.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ReduceKt$firstOrNull$30.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2 flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$20 = new FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2(p0, ref$ObjectRef0);
                try {
                    flowKt__ReduceKt$firstOrNull$30.L$0 = ref$ObjectRef0;
                    flowKt__ReduceKt$firstOrNull$30.L$1 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$20;
                    flowKt__ReduceKt$firstOrNull$30.label = 1;
                    return h0.collect(flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$20, flowKt__ReduceKt$firstOrNull$30) == object1 ? object1 : ref$ObjectRef0.element;
                }
                catch(AbortFlowException abortFlowException0) {
                    ref$ObjectRef1 = ref$ObjectRef0;
                    abortFlowException1 = abortFlowException0;
                    flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$21 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$20;
                    n.checkOwnership(abortFlowException1, flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$21);
                    return ref$ObjectRef1.element;
                }
            }
            case 1: {
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$21 = (FlowKt__ReduceKt.firstOrNull..inlined.collectWhile.2)flowKt__ReduceKt$firstOrNull$30.L$1;
                ref$ObjectRef1 = (Ref.ObjectRef)flowKt__ReduceKt$firstOrNull$30.L$0;
                try {
                    r.throwOnFailure(object0);
                    return ref$ObjectRef1.element;
                }
                catch(AbortFlowException abortFlowException1) {
                }
                n.checkOwnership(abortFlowException1, flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$21);
                return ref$ObjectRef1.element;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object firstOrNull(h h0, d d0) {
        z z1;
        AbortFlowException abortFlowException1;
        Ref.ObjectRef ref$ObjectRef1;
        kotlinx.coroutines.flow.FlowKt__ReduceKt.firstOrNull.1 flowKt__ReduceKt$firstOrNull$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt.firstOrNull.1) {
            flowKt__ReduceKt$firstOrNull$10 = (kotlinx.coroutines.flow.FlowKt__ReduceKt.firstOrNull.1)d0;
            int v = flowKt__ReduceKt$firstOrNull$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ReduceKt$firstOrNull$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return j.firstOrNull(null, this);
                    }
                };
            }
            else {
                flowKt__ReduceKt$firstOrNull$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ReduceKt$firstOrNull$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return j.firstOrNull(null, this);
                }
            };
        }
        Object object0 = flowKt__ReduceKt$firstOrNull$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ReduceKt$firstOrNull$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                z z0 = new z(ref$ObjectRef0);
                try {
                    flowKt__ReduceKt$firstOrNull$10.L$0 = ref$ObjectRef0;
                    flowKt__ReduceKt$firstOrNull$10.L$1 = z0;
                    flowKt__ReduceKt$firstOrNull$10.label = 1;
                    return h0.collect(z0, flowKt__ReduceKt$firstOrNull$10) == object1 ? object1 : ref$ObjectRef0.element;
                }
                catch(AbortFlowException abortFlowException0) {
                    ref$ObjectRef1 = ref$ObjectRef0;
                    abortFlowException1 = abortFlowException0;
                    z1 = z0;
                    n.checkOwnership(abortFlowException1, z1);
                    return ref$ObjectRef1.element;
                }
            }
            case 1: {
                z1 = (z)flowKt__ReduceKt$firstOrNull$10.L$1;
                ref$ObjectRef1 = (Ref.ObjectRef)flowKt__ReduceKt$firstOrNull$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    return ref$ObjectRef1.element;
                }
                catch(AbortFlowException abortFlowException1) {
                }
                n.checkOwnership(abortFlowException1, z1);
                return ref$ObjectRef1.element;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object fold(h h0, Object object0, q q0, d d0) {
        kotlinx.coroutines.flow.FlowKt__ReduceKt.fold.1 flowKt__ReduceKt$fold$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt.fold.1) {
            flowKt__ReduceKt$fold$10 = (kotlinx.coroutines.flow.FlowKt__ReduceKt.fold.1)d0;
            int v = flowKt__ReduceKt$fold$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ReduceKt$fold$10 = new ContinuationImpl(d0) {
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
                        return FlowKt__ReduceKt.fold(null, null, null, this);
                    }
                };
            }
            else {
                flowKt__ReduceKt$fold$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ReduceKt$fold$10 = new ContinuationImpl(d0) {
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
                    return FlowKt__ReduceKt.fold(null, null, null, this);
                }
            };
        }
        Object object1 = flowKt__ReduceKt$fold$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ReduceKt$fold$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                ref$ObjectRef0.element = object0;
                FlowKt__ReduceKt.fold.2 flowKt__ReduceKt$fold$20 = new FlowKt__ReduceKt.fold.2(ref$ObjectRef0, q0);
                flowKt__ReduceKt$fold$10.L$0 = ref$ObjectRef0;
                flowKt__ReduceKt$fold$10.label = 1;
                return h0.collect(flowKt__ReduceKt$fold$20, flowKt__ReduceKt$fold$10) == object2 ? object2 : ref$ObjectRef0.element;
            }
            case 1: {
                Ref.ObjectRef ref$ObjectRef1 = (Ref.ObjectRef)flowKt__ReduceKt$fold$10.L$0;
                r.throwOnFailure(object1);
                return ref$ObjectRef1.element;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object last(h h0, d d0) {
        Ref.ObjectRef ref$ObjectRef1;
        kotlinx.coroutines.flow.FlowKt__ReduceKt.last.1 flowKt__ReduceKt$last$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt.last.1) {
            flowKt__ReduceKt$last$10 = (kotlinx.coroutines.flow.FlowKt__ReduceKt.last.1)d0;
            int v = flowKt__ReduceKt$last$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ReduceKt$last$10 = new ContinuationImpl(d0) {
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
                        return j.last(null, this);
                    }
                };
            }
            else {
                flowKt__ReduceKt$last$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ReduceKt$last$10 = new ContinuationImpl(d0) {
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
                    return j.last(null, this);
                }
            };
        }
        Object object0 = flowKt__ReduceKt$last$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ReduceKt$last$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                ref$ObjectRef0.element = s.NULL;
                A a0 = new A(ref$ObjectRef0);
                flowKt__ReduceKt$last$10.L$0 = ref$ObjectRef0;
                flowKt__ReduceKt$last$10.label = 1;
                if(h0.collect(a0, flowKt__ReduceKt$last$10) == object1) {
                    return object1;
                }
                ref$ObjectRef1 = ref$ObjectRef0;
                break;
            }
            case 1: {
                ref$ObjectRef1 = (Ref.ObjectRef)flowKt__ReduceKt$last$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Object object2 = ref$ObjectRef1.element;
        if(object2 == s.NULL) {
            throw new NoSuchElementException("Expected at least one element");
        }
        return object2;
    }

    public static final Object lastOrNull(h h0, d d0) {
        kotlinx.coroutines.flow.FlowKt__ReduceKt.lastOrNull.1 flowKt__ReduceKt$lastOrNull$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt.lastOrNull.1) {
            flowKt__ReduceKt$lastOrNull$10 = (kotlinx.coroutines.flow.FlowKt__ReduceKt.lastOrNull.1)d0;
            int v = flowKt__ReduceKt$lastOrNull$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ReduceKt$lastOrNull$10 = new ContinuationImpl(d0) {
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
                        return j.lastOrNull(null, this);
                    }
                };
            }
            else {
                flowKt__ReduceKt$lastOrNull$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ReduceKt$lastOrNull$10 = new ContinuationImpl(d0) {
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
                    return j.lastOrNull(null, this);
                }
            };
        }
        Object object0 = flowKt__ReduceKt$lastOrNull$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ReduceKt$lastOrNull$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                B b0 = new B(ref$ObjectRef0);
                flowKt__ReduceKt$lastOrNull$10.L$0 = ref$ObjectRef0;
                flowKt__ReduceKt$lastOrNull$10.label = 1;
                return h0.collect(b0, flowKt__ReduceKt$lastOrNull$10) == object1 ? object1 : ref$ObjectRef0.element;
            }
            case 1: {
                Ref.ObjectRef ref$ObjectRef1 = (Ref.ObjectRef)flowKt__ReduceKt$lastOrNull$10.L$0;
                r.throwOnFailure(object0);
                return ref$ObjectRef1.element;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object reduce(h h0, q q0, d d0) {
        Ref.ObjectRef ref$ObjectRef1;
        kotlinx.coroutines.flow.FlowKt__ReduceKt.reduce.1 flowKt__ReduceKt$reduce$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt.reduce.1) {
            flowKt__ReduceKt$reduce$10 = (kotlinx.coroutines.flow.FlowKt__ReduceKt.reduce.1)d0;
            int v = flowKt__ReduceKt$reduce$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ReduceKt$reduce$10 = new ContinuationImpl(d0) {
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
                        return j.reduce(null, null, this);
                    }
                };
            }
            else {
                flowKt__ReduceKt$reduce$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ReduceKt$reduce$10 = new ContinuationImpl(d0) {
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
                    return j.reduce(null, null, this);
                }
            };
        }
        Object object0 = flowKt__ReduceKt$reduce$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ReduceKt$reduce$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                ref$ObjectRef0.element = s.NULL;
                FlowKt__ReduceKt.reduce.2 flowKt__ReduceKt$reduce$20 = new FlowKt__ReduceKt.reduce.2(ref$ObjectRef0, q0);
                flowKt__ReduceKt$reduce$10.L$0 = ref$ObjectRef0;
                flowKt__ReduceKt$reduce$10.label = 1;
                if(h0.collect(flowKt__ReduceKt$reduce$20, flowKt__ReduceKt$reduce$10) == object1) {
                    return object1;
                }
                ref$ObjectRef1 = ref$ObjectRef0;
                break;
            }
            case 1: {
                ref$ObjectRef1 = (Ref.ObjectRef)flowKt__ReduceKt$reduce$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Object object2 = ref$ObjectRef1.element;
        if(object2 == s.NULL) {
            throw new NoSuchElementException("Empty flow can\'t be reduced");
        }
        return object2;
    }

    public static final Object single(h h0, d d0) {
        Ref.ObjectRef ref$ObjectRef1;
        kotlinx.coroutines.flow.FlowKt__ReduceKt.single.1 flowKt__ReduceKt$single$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt.single.1) {
            flowKt__ReduceKt$single$10 = (kotlinx.coroutines.flow.FlowKt__ReduceKt.single.1)d0;
            int v = flowKt__ReduceKt$single$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ReduceKt$single$10 = new ContinuationImpl(d0) {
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
                        return j.single(null, this);
                    }
                };
            }
            else {
                flowKt__ReduceKt$single$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ReduceKt$single$10 = new ContinuationImpl(d0) {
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
                    return j.single(null, this);
                }
            };
        }
        Object object0 = flowKt__ReduceKt$single$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ReduceKt$single$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                ref$ObjectRef0.element = s.NULL;
                C c0 = new C(ref$ObjectRef0);
                flowKt__ReduceKt$single$10.L$0 = ref$ObjectRef0;
                flowKt__ReduceKt$single$10.label = 1;
                if(h0.collect(c0, flowKt__ReduceKt$single$10) == object1) {
                    return object1;
                }
                ref$ObjectRef1 = ref$ObjectRef0;
                break;
            }
            case 1: {
                ref$ObjectRef1 = (Ref.ObjectRef)flowKt__ReduceKt$single$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Object object2 = ref$ObjectRef1.element;
        if(object2 == s.NULL) {
            throw new NoSuchElementException("Flow is empty");
        }
        return object2;
    }

    public static final Object singleOrNull(h h0, d d0) {
        D d2;
        AbortFlowException abortFlowException1;
        Ref.ObjectRef ref$ObjectRef1;
        kotlinx.coroutines.flow.FlowKt__ReduceKt.singleOrNull.1 flowKt__ReduceKt$singleOrNull$10;
        if(d0 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt.singleOrNull.1) {
            flowKt__ReduceKt$singleOrNull$10 = (kotlinx.coroutines.flow.FlowKt__ReduceKt.singleOrNull.1)d0;
            int v = flowKt__ReduceKt$singleOrNull$10.label;
            if((v & 0x80000000) == 0) {
                flowKt__ReduceKt$singleOrNull$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return j.singleOrNull(null, this);
                    }
                };
            }
            else {
                flowKt__ReduceKt$singleOrNull$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowKt__ReduceKt$singleOrNull$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return j.singleOrNull(null, this);
                }
            };
        }
        Object object0 = flowKt__ReduceKt$singleOrNull$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(flowKt__ReduceKt$singleOrNull$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                ref$ObjectRef0.element = s.NULL;
                D d1 = new D(ref$ObjectRef0);
                try {
                    flowKt__ReduceKt$singleOrNull$10.L$0 = ref$ObjectRef0;
                    flowKt__ReduceKt$singleOrNull$10.L$1 = d1;
                    flowKt__ReduceKt$singleOrNull$10.label = 1;
                    if(h0.collect(d1, flowKt__ReduceKt$singleOrNull$10) == object1) {
                        return object1;
                    }
                    return ref$ObjectRef0.element == s.NULL ? null : ref$ObjectRef0.element;
                }
                catch(AbortFlowException abortFlowException0) {
                    ref$ObjectRef1 = ref$ObjectRef0;
                    abortFlowException1 = abortFlowException0;
                    d2 = d1;
                    n.checkOwnership(abortFlowException1, d2);
                    return ref$ObjectRef1.element == s.NULL ? null : ref$ObjectRef1.element;
                }
            }
            case 1: {
                d2 = (D)flowKt__ReduceKt$singleOrNull$10.L$1;
                ref$ObjectRef1 = (Ref.ObjectRef)flowKt__ReduceKt$singleOrNull$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    return ref$ObjectRef1.element == s.NULL ? null : ref$ObjectRef1.element;
                }
                catch(AbortFlowException abortFlowException1) {
                }
                n.checkOwnership(abortFlowException1, d2);
                return ref$ObjectRef1.element == s.NULL ? null : ref$ObjectRef1.element;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

