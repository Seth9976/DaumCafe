package androidx.compose.foundation.gestures;

import O7.d;
import U7.l;
import U7.p;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.channels.k;

@d(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1", f = "Draggable.kt", i = {0, 0, 1, 1, 2, 2, 3, 4, 5}, l = {0x1AF, 433, 435, 442, 444, 0x1BF}, m = "invokeSuspend", n = {"$this$launch", "event", "$this$launch", "event", "$this$launch", "event", "$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$0"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class DragGestureNode.startListeningForEvents.1 extends SuspendLambda implements p {
    private Object L$0;
    Object L$1;
    Object L$2;
    int label;

    public DragGestureNode.startListeningForEvents.1(DragGestureNode dragGestureNode0, kotlin.coroutines.d d0) {
        DragGestureNode.this = dragGestureNode0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new DragGestureNode.startListeningForEvents.1(DragGestureNode.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((DragGestureNode.startListeningForEvents.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        V v3;
        V v2;
        Ref.ObjectRef ref$ObjectRef2;
        v v1;
        Ref.ObjectRef ref$ObjectRef1;
        Ref.ObjectRef ref$ObjectRef0;
        V v0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                v0 = (V)this.L$0;
                goto label_28;
            }
            case 1: {
                ref$ObjectRef0 = (Ref.ObjectRef)this.L$2;
                ref$ObjectRef1 = (Ref.ObjectRef)this.L$1;
                v0 = (V)this.L$0;
                r.throwOnFailure(object0);
                v1 = (v)object0;
                goto label_44;
            }
            case 2: {
                ref$ObjectRef2 = (Ref.ObjectRef)this.L$1;
                v2 = (V)this.L$0;
                r.throwOnFailure(object0);
                goto label_55;
            }
            case 3: {
                ref$ObjectRef2 = (Ref.ObjectRef)this.L$1;
                v2 = (V)this.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_64;
                }
                catch(CancellationException unused_ex) {
                    v3 = v2;
                    goto label_80;
                }
            }
            case 4: {
                v3 = (V)this.L$0;
                goto label_23;
            }
            case 5: {
                v3 = (V)this.L$0;
                try {
                label_23:
                    r.throwOnFailure(object0);
                    break;
                }
                catch(CancellationException unused_ex) {
                    goto label_80;
                }
            }
            case 6: {
                v3 = (V)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            v0 = v3;
            while(true) {
            label_28:
                if(!W.isActive(v0)) {
                    return L.INSTANCE;
                }
                ref$ObjectRef0 = new Ref.ObjectRef();
                k k0 = DragGestureNode.this.u;
                if(k0 == null) {
                    ref$ObjectRef1 = ref$ObjectRef0;
                    v1 = null;
                }
                else {
                    this.L$0 = v0;
                    this.L$1 = ref$ObjectRef0;
                    this.L$2 = ref$ObjectRef0;
                    this.label = 1;
                    object0 = k0.receive(this);
                    if(object0 == object1) {
                        return object1;
                    }
                    ref$ObjectRef1 = ref$ObjectRef0;
                    v1 = (v)object0;
                }
            label_44:
                ref$ObjectRef0.element = v1;
                Object object2 = ref$ObjectRef1.element;
                if(!(object2 instanceof t)) {
                    continue;
                }
                this.L$0 = v0;
                this.L$1 = ref$ObjectRef1;
                this.L$2 = null;
                this.label = 2;
                if(DragGestureNode.access$processDragStart(DragGestureNode.this, ((t)object2), this) == object1) {
                    return object1;
                }
                ref$ObjectRef2 = ref$ObjectRef1;
                v2 = v0;
                try {
                label_55:
                    androidx.compose.foundation.gestures.DragGestureNode.startListeningForEvents.1.1 dragGestureNode$startListeningForEvents$1$10 = new p(DragGestureNode.this, null) {
                        final Ref.ObjectRef $event;
                        Object L$0;
                        Object L$1;
                        int label;

                        {
                            this.$event = ref$ObjectRef0;
                            DragGestureNode.this = dragGestureNode0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new androidx.compose.foundation.gestures.DragGestureNode.startListeningForEvents.1.1(this.$event, DragGestureNode.this, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        public final Object invoke(l l0, kotlin.coroutines.d d0) {
                            return ((androidx.compose.foundation.gestures.DragGestureNode.startListeningForEvents.1.1)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((l)object0), ((kotlin.coroutines.d)object1));
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Ref.ObjectRef ref$ObjectRef0;
                            l l0;
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    l0 = (l)this.L$0;
                                    goto label_11;
                                }
                                case 1: {
                                    ref$ObjectRef0 = (Ref.ObjectRef)this.L$1;
                                    l0 = (l)this.L$0;
                                    r.throwOnFailure(object0);
                                    break;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        alab1:
                            while(true) {
                                v v0 = (v)object0;
                                while(true) {
                                    ref$ObjectRef0.element = v0;
                                label_11:
                                    v0 = null;
                                    Object object2 = this.$event.element;
                                    if(object2 instanceof u || object2 instanceof androidx.compose.foundation.gestures.r) {
                                        break alab1;
                                    }
                                    s s0 = object2 instanceof s ? ((s)object2) : null;
                                    if(s0 != null) {
                                        l0.invoke(s0);
                                    }
                                    ref$ObjectRef0 = this.$event;
                                    k k0 = DragGestureNode.this.u;
                                    if(k0 == null) {
                                        continue;
                                    }
                                    this.L$0 = l0;
                                    this.L$1 = ref$ObjectRef0;
                                    this.label = 1;
                                    object0 = k0.receive(this);
                                    if(object0 != object1) {
                                        break;
                                    }
                                    return object1;
                                }
                            }
                            return L.INSTANCE;
                        }
                    };
                    this.L$0 = v2;
                    this.L$1 = ref$ObjectRef2;
                    this.label = 3;
                    if(DragGestureNode.this.drag(dragGestureNode$startListeningForEvents$1$10, this) == object1) {
                        return object1;
                    }
                    goto label_64;
                }
                catch(CancellationException unused_ex) {
                    v3 = v2;
                    goto label_80;
                }
                return object1;
                try {
                label_64:
                    v0 = v2;
                    Object object3 = ref$ObjectRef2.element;
                    if(object3 instanceof u) {
                        A.checkNotNull(object3, "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped");
                        this.L$0 = v0;
                        this.L$1 = null;
                        this.label = 4;
                        if(DragGestureNode.access$processDragStop(DragGestureNode.this, ((u)object3), this) != object1) {
                            continue;
                        }
                        return object1;
                    }
                    if(!(object3 instanceof androidx.compose.foundation.gestures.r)) {
                        continue;
                    }
                    this.L$0 = v0;
                    this.L$1 = null;
                    this.label = 5;
                    if(DragGestureNode.access$processDragCancel(DragGestureNode.this, this) != object1) {
                        continue;
                    }
                    return object1;
                label_79:
                    v3 = v0;
                }
                catch(CancellationException unused_ex) {
                    goto label_79;
                }
            label_80:
                this.L$0 = v3;
                this.L$1 = null;
                this.label = 6;
                if(DragGestureNode.access$processDragCancel(DragGestureNode.this, this) != object1) {
                    break;
                }
                break alab1;
            }
        }
        return object1;
    }
}

