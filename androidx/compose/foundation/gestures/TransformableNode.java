package androidx.compose.foundation.gestures;

import O.i;
import U7.l;
import U7.p;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.pointer.T;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.node.m;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;

public final class TransformableNode extends m {
    public d0 q;
    public l r;
    public boolean s;
    public boolean t;
    public final l u;
    public final k v;
    public final T w;

    public TransformableNode(d0 d00, l l0, boolean z, boolean z1) {
        super();
        this.q = d00;
        this.r = l0;
        this.s = z;
        this.t = z1;
        this.u = new l() {
            {
                TransformableNode.this = transformableNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-k-4lQ0M(((i)object0).unbox-impl());
            }

            public final Boolean invoke-k-4lQ0M(long v) {
                return (Boolean)TransformableNode.access$getCanPan$p(TransformableNode.this).invoke(i.box-impl(v));
            }
        };
        this.v = n.Channel$default(0x7FFFFFFF, null, null, 6, null);
        this.w = (T)this.b(Q.SuspendingPointerInputModifierNode(new p(null) {
            private Object L$0;
            int label;

            {
                TransformableNode.this = transformableNode0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.TransformableNode.pointerInputNode.1(TransformableNode.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(H h0, d d0) {
                return ((androidx.compose.foundation.gestures.TransformableNode.pointerInputNode.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((H)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        H h0 = (H)this.L$0;
                        if(!TransformableNode.access$getEnabled$p(TransformableNode.this)) {
                            return L.INSTANCE;
                        }
                        androidx.compose.foundation.gestures.TransformableNode.pointerInputNode.1.1 transformableNode$pointerInputNode$1$10 = new p(TransformableNode.this, null) {
                            final H $$this$SuspendingPointerInputModifierNode;
                            private Object L$0;
                            int label;

                            {
                                this.$$this$SuspendingPointerInputModifierNode = h0;
                                TransformableNode.this = transformableNode0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.compose.foundation.gestures.TransformableNode.pointerInputNode.1.1(this.$$this$SuspendingPointerInputModifierNode, TransformableNode.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.compose.foundation.gestures.TransformableNode.pointerInputNode.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        V v0 = (V)this.L$0;
                                        androidx.compose.foundation.gestures.TransformableNode.pointerInputNode.1.1.1 transformableNode$pointerInputNode$1$1$10 = new p(null) {
                                            private Object L$0;
                                            Object L$1;
                                            Object L$2;
                                            int label;

                                            {
                                                TransformableNode.this = transformableNode0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                d d1 = new androidx.compose.foundation.gestures.TransformableNode.pointerInputNode.1.1.1(TransformableNode.this, d0);
                                                d1.L$0 = object0;
                                                return d1;
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((d)object1));
                                            }

                                            public final Object invoke(V v0, d d0) {
                                                return ((androidx.compose.foundation.gestures.TransformableNode.pointerInputNode.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                V v1;
                                                Ref.ObjectRef ref$ObjectRef1;
                                                Ref.ObjectRef ref$ObjectRef0;
                                                V v0;
                                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        v0 = (V)this.L$0;
                                                        break;
                                                    }
                                                    case 1: {
                                                        ref$ObjectRef0 = (Ref.ObjectRef)this.L$2;
                                                        ref$ObjectRef1 = (Ref.ObjectRef)this.L$1;
                                                        v1 = (V)this.L$0;
                                                        r.throwOnFailure(object0);
                                                        goto label_26;
                                                    }
                                                    case 2: {
                                                        V v2 = (V)this.L$0;
                                                        try {
                                                            r.throwOnFailure(object0);
                                                        }
                                                        catch(CancellationException unused_ex) {
                                                        }
                                                        v0 = v2;
                                                        break;
                                                    }
                                                    default: {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                }
                                                while(W.isActive(v0)) {
                                                    ref$ObjectRef0 = new Ref.ObjectRef();
                                                    this.L$0 = v0;
                                                    this.L$1 = ref$ObjectRef0;
                                                    this.L$2 = ref$ObjectRef0;
                                                    this.label = 1;
                                                    Object object2 = TransformableNode.access$getChannel$p(TransformableNode.this).receive(this);
                                                    if(object2 == object1) {
                                                        return object1;
                                                    }
                                                    v1 = v0;
                                                    object0 = object2;
                                                    ref$ObjectRef1 = ref$ObjectRef0;
                                                label_26:
                                                    ref$ObjectRef0.element = object0;
                                                    if(ref$ObjectRef1.element instanceof Z) {
                                                        try {
                                                            androidx.compose.foundation.gestures.TransformableNode.pointerInputNode.1.1.1.1 transformableNode$pointerInputNode$1$1$1$10 = new p(TransformableNode.this, null) {
                                                                final Ref.ObjectRef $event;
                                                                private Object L$0;
                                                                Object L$1;
                                                                int label;

                                                                {
                                                                    this.$event = ref$ObjectRef0;
                                                                    TransformableNode.this = transformableNode0;
                                                                    super(2, d0);
                                                                }

                                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final d create(Object object0, d d0) {
                                                                    d d1 = new androidx.compose.foundation.gestures.TransformableNode.pointerInputNode.1.1.1.1(this.$event, TransformableNode.this, d0);
                                                                    d1.L$0 = object0;
                                                                    return d1;
                                                                }

                                                                public final Object invoke(c0 c00, d d0) {
                                                                    return ((androidx.compose.foundation.gestures.TransformableNode.pointerInputNode.1.1.1.1)this.create(c00, d0)).invokeSuspend(L.INSTANCE);
                                                                }

                                                                @Override  // U7.p
                                                                public Object invoke(Object object0, Object object1) {
                                                                    return this.invoke(((c0)object0), ((d)object1));
                                                                }

                                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Object invokeSuspend(Object object0) {
                                                                    Ref.ObjectRef ref$ObjectRef0;
                                                                    c0 c00;
                                                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                                                    switch(this.label) {
                                                                        case 0: {
                                                                            r.throwOnFailure(object0);
                                                                            c00 = (c0)this.L$0;
                                                                            goto label_10;
                                                                        }
                                                                        case 1: {
                                                                            ref$ObjectRef0 = (Ref.ObjectRef)this.L$1;
                                                                            c00 = (c0)this.L$0;
                                                                            r.throwOnFailure(object0);
                                                                            break;
                                                                        }
                                                                        default: {
                                                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                                        }
                                                                    }
                                                                    while(true) {
                                                                        ref$ObjectRef0.element = object0;
                                                                    label_10:
                                                                        Object object2 = this.$event.element;
                                                                        if(object2 instanceof a0) {
                                                                            break;
                                                                        }
                                                                        Y y0 = object2 instanceof Y ? ((Y)object2) : null;
                                                                        if(y0 != null) {
                                                                            ((androidx.compose.foundation.gestures.p)c00).transformBy-d-4ec7I(y0.getZoomChange(), y0.getPanChange-F1C5BW0(), y0.getRotationChange());
                                                                        }
                                                                        ref$ObjectRef0 = this.$event;
                                                                        this.L$0 = c00;
                                                                        this.L$1 = ref$ObjectRef0;
                                                                        this.label = 1;
                                                                        object0 = TransformableNode.access$getChannel$p(TransformableNode.this).receive(this);
                                                                        if(object0 != object1) {
                                                                            continue;
                                                                        }
                                                                        return object1;
                                                                    }
                                                                    return L.INSTANCE;
                                                                }
                                                            };
                                                            this.L$0 = v1;
                                                            this.L$1 = null;
                                                            this.L$2 = null;
                                                            this.label = 2;
                                                            if(((DefaultTransformableState)TransformableNode.access$getState$p(TransformableNode.this)).transform(MutatePriority.UserInput, transformableNode$pointerInputNode$1$1$1$10, this) == object1) {
                                                                return object1;
                                                            }
                                                        }
                                                        catch(CancellationException unused_ex) {
                                                        }
                                                    }
                                                    v0 = v1;
                                                }
                                                return L.INSTANCE;
                                            }
                                        };
                                        kotlinx.coroutines.l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, transformableNode$pointerInputNode$1$1$10, 1, null);
                                        androidx.compose.foundation.gestures.TransformableNode.pointerInputNode.1.1.2 transformableNode$pointerInputNode$1$1$20 = new p(v0, null) {
                                            final V $$this$coroutineScope;
                                            private Object L$0;
                                            int label;

                                            {
                                                TransformableNode.this = transformableNode0;
                                                this.$$this$coroutineScope = v0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                d d1 = new androidx.compose.foundation.gestures.TransformableNode.pointerInputNode.1.1.2(TransformableNode.this, this.$$this$coroutineScope, d0);
                                                d1.L$0 = object0;
                                                return d1;
                                            }

                                            public final Object invoke(c c0, d d0) {
                                                return ((androidx.compose.foundation.gestures.TransformableNode.pointerInputNode.1.1.2)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((c)object0), ((d)object1));
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        c c0 = (c)this.L$0;
                                                        try {
                                                            try {
                                                                this.label = 1;
                                                                if(TransformableKt.access$detectZoom(c0, TransformableNode.access$getLockRotationOnZoomPan$p(TransformableNode.this), TransformableNode.access$getChannel$p(TransformableNode.this), TransformableNode.access$getUpdatedCanPan$p(TransformableNode.this), this) == object1) {
                                                                    return object1;
                                                                label_8:
                                                                    r.throwOnFailure(object0);
                                                                }
                                                            }
                                                            catch(CancellationException cancellationException0) {
                                                                if(!W.isActive(this.$$this$coroutineScope)) {
                                                                    throw cancellationException0;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                        catch(Throwable throwable0) {
                                                            TransformableNode.access$getChannel$p(TransformableNode.this).trySend-JP2dKIU(a0.INSTANCE);
                                                            throw throwable0;
                                                        }
                                                    }
                                                    case 1: {
                                                        goto label_8;
                                                    }
                                                    default: {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                }
                                                TransformableNode.access$getChannel$p(TransformableNode.this).trySend-JP2dKIU(a0.INSTANCE);
                                                return L.INSTANCE;
                                            }
                                        };
                                        this.label = 1;
                                        return ForEachGestureKt.awaitEachGesture(this.$$this$SuspendingPointerInputModifierNode, transformableNode$pointerInputNode$1$1$20, this) == object1 ? object1 : L.INSTANCE;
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
                        this.label = 1;
                        return W.coroutineScope(transformableNode$pointerInputNode$1$10, this) == object1 ? object1 : L.INSTANCE;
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
        }));
    }

    public static final l access$getCanPan$p(TransformableNode transformableNode0) {
        return transformableNode0.r;
    }

    public static final k access$getChannel$p(TransformableNode transformableNode0) {
        return transformableNode0.v;
    }

    public static final boolean access$getEnabled$p(TransformableNode transformableNode0) {
        return transformableNode0.t;
    }

    public static final boolean access$getLockRotationOnZoomPan$p(TransformableNode transformableNode0) {
        return transformableNode0.s;
    }

    public static final d0 access$getState$p(TransformableNode transformableNode0) {
        return transformableNode0.q;
    }

    public static final l access$getUpdatedCanPan$p(TransformableNode transformableNode0) {
        return transformableNode0.u;
    }

    public final void update(d0 d00, l l0, boolean z, boolean z1) {
        this.r = l0;
        if(!A.areEqual(this.q, d00) || this.t != z1 || this.s != z) {
            this.q = d00;
            this.t = z1;
            this.s = z;
            ((SuspendingPointerInputModifierNodeImpl)this.w).resetPointerInputHandler();
        }
    }
}

