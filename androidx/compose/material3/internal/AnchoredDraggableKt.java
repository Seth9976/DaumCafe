package androidx.compose.material3.internal;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.o;
import kotlin.L;
import kotlin.collections.G0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public abstract class AnchoredDraggableKt {
    public static final v DraggableAnchors(l l0) {
        w w0 = new w();
        l0.invoke(w0);
        return new E(w0.getAnchors$material3_release());
    }

    public static final E access$emptyDraggableAnchors() {
        return new E(G0.emptyMap());
    }

    public static final Object access$restartable(a a0, p p0, d d0) {
        AnchoredDraggableKt.restartable.1 anchoredDraggableKt$restartable$10;
        if(d0 instanceof AnchoredDraggableKt.restartable.1) {
            anchoredDraggableKt$restartable$10 = (AnchoredDraggableKt.restartable.1)d0;
            int v = anchoredDraggableKt$restartable$10.label;
            if((v & 0x80000000) == 0) {
                anchoredDraggableKt$restartable$10 = new AnchoredDraggableKt.restartable.1(d0);
            }
            else {
                anchoredDraggableKt$restartable$10.label = v ^ 0x80000000;
            }
        }
        else {
            anchoredDraggableKt$restartable$10 = new AnchoredDraggableKt.restartable.1(d0);
        }
        Object object0 = anchoredDraggableKt$restartable$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(anchoredDraggableKt$restartable$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    AnchoredDraggableKt.restartable.2 anchoredDraggableKt$restartable$20 = new AnchoredDraggableKt.restartable.2(a0, p0, null);
                    anchoredDraggableKt$restartable$10.label = 1;
                    return W.coroutineScope(anchoredDraggableKt$restartable$20, anchoredDraggableKt$restartable$10) != object1 ? L.INSTANCE : object1;
                }
                catch(AnchoredDragFinishedSignal unused_ex) {
                    return L.INSTANCE;
                }
            }
            case 1: {
                try {
                    r.throwOnFailure(object0);
                }
                catch(AnchoredDragFinishedSignal unused_ex) {
                }
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final androidx.compose.ui.w anchoredDraggable(androidx.compose.ui.w w0, AnchoredDraggableState anchoredDraggableState0, Orientation orientation0, boolean z, boolean z1, o o0) {
        return DraggableKt.draggable$default(w0, anchoredDraggableState0.getDraggableState$material3_release(), orientation0, z, o0, anchoredDraggableState0.isAnimationRunning(), null, new q(anchoredDraggableState0, null) {
            final AnchoredDraggableState $state;
            float F$0;
            private Object L$0;
            int label;

            {
                this.$state = anchoredDraggableState0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((Number)object1).floatValue(), ((d)object2));
            }

            public final Object invoke(V v0, float f, d d0) {
                androidx.compose.material3.internal.AnchoredDraggableKt.anchoredDraggable.1 anchoredDraggableKt$anchoredDraggable$10 = new androidx.compose.material3.internal.AnchoredDraggableKt.anchoredDraggable.1(this.$state, d0);
                anchoredDraggableKt$anchoredDraggable$10.L$0 = v0;
                anchoredDraggableKt$anchoredDraggable$10.F$0 = f;
                return anchoredDraggableKt$anchoredDraggable$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                kotlinx.coroutines.l.launch$default(((V)this.L$0), null, null, new p(this.F$0, null) {
                    final AnchoredDraggableState $state;
                    final float $velocity;
                    int label;

                    {
                        this.$state = anchoredDraggableState0;
                        this.$velocity = f;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.material3.internal.AnchoredDraggableKt.anchoredDraggable.1.1(this.$state, this.$velocity, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.material3.internal.AnchoredDraggableKt.anchoredDraggable.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return this.$state.settle(this.$velocity, this) == object1 ? object1 : L.INSTANCE;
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
                }, 3, null);
                return L.INSTANCE;
            }
        }, z1, 0x20, null);
    }

    public static androidx.compose.ui.w anchoredDraggable$default(androidx.compose.ui.w w0, AnchoredDraggableState anchoredDraggableState0, Orientation orientation0, boolean z, boolean z1, o o0, int v, Object object0) {
        if((v & 4) != 0) {
            z = true;
        }
        if((v & 8) != 0) {
            z1 = false;
        }
        if((v & 16) != 0) {
            o0 = null;
        }
        return AnchoredDraggableKt.anchoredDraggable(w0, anchoredDraggableState0, orientation0, z, z1, o0);
    }

    public static final Object animateTo(AnchoredDraggableState anchoredDraggableState0, Object object0, float f, d d0) {
        Object object1 = AnchoredDraggableState.anchoredDrag$default(anchoredDraggableState0, object0, null, new U7.r(anchoredDraggableState0, f, null) {
            final AnchoredDraggableState $this_animateTo;
            final float $velocity;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                this.$this_animateTo = anchoredDraggableState0;
                this.$velocity = f;
                super(4, d0);
            }

            public final Object invoke(f f0, v v0, Object object0, d d0) {
                androidx.compose.material3.internal.AnchoredDraggableKt.animateTo.2 anchoredDraggableKt$animateTo$20 = new androidx.compose.material3.internal.AnchoredDraggableKt.animateTo.2(this.$this_animateTo, this.$velocity, d0);
                anchoredDraggableKt$animateTo$20.L$0 = f0;
                anchoredDraggableKt$animateTo$20.L$1 = v0;
                anchoredDraggableKt$animateTo$20.L$2 = object0;
                return anchoredDraggableKt$animateTo$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                return this.invoke(((f)object0), ((v)object1), object2, ((d)object3));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        f f0 = (f)this.L$0;
                        float f1 = ((E)(((v)this.L$1))).positionOf(this.L$2);
                        if(!Float.isNaN(f1)) {
                            Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
                            float f2 = Float.isNaN(this.$this_animateTo.getOffset()) ? 0.0f : this.$this_animateTo.getOffset();
                            ref$FloatRef0.element = f2;
                            androidx.compose.material3.internal.AnchoredDraggableKt.animateTo.2.1 anchoredDraggableKt$animateTo$2$10 = new p(ref$FloatRef0) {
                                final f $$this$anchoredDrag;
                                final Ref.FloatRef $prev;

                                {
                                    this.$$this$anchoredDrag = f0;
                                    this.$prev = ref$FloatRef0;
                                    super(2);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue());
                                    return L.INSTANCE;
                                }

                                public final void invoke(float f, float f1) {
                                    ((h)this.$$this$anchoredDrag).dragTo(f, f1);
                                    this.$prev.element = f;
                                }
                            };
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 1;
                            if(SuspendAnimationKt.animate(f2, f1, this.$velocity, this.$this_animateTo.getAnimationSpec(), anchoredDraggableKt$animateTo$2$10, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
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
        }, d0, 2, null);
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    public static Object animateTo$default(AnchoredDraggableState anchoredDraggableState0, Object object0, float f, d d0, int v, Object object1) {
        if((v & 2) != 0) {
            f = anchoredDraggableState0.getLastVelocity();
        }
        return AnchoredDraggableKt.animateTo(anchoredDraggableState0, object0, f, d0);
    }

    public static final androidx.compose.ui.w draggableAnchors(androidx.compose.ui.w w0, AnchoredDraggableState anchoredDraggableState0, Orientation orientation0, p p0) {
        return w0.then(new DraggableAnchorsElement(anchoredDraggableState0, p0, orientation0));
    }

    public static final Object snapTo(AnchoredDraggableState anchoredDraggableState0, Object object0, d d0) {
        Object object1 = AnchoredDraggableState.anchoredDrag$default(anchoredDraggableState0, object0, null, new U7.r(null) {
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                super(4, d0);
            }

            public final Object invoke(f f0, v v0, Object object0, d d0) {
                androidx.compose.material3.internal.AnchoredDraggableKt.snapTo.2 anchoredDraggableKt$snapTo$20 = new androidx.compose.material3.internal.AnchoredDraggableKt.snapTo.2(d0);
                anchoredDraggableKt$snapTo$20.L$0 = f0;
                anchoredDraggableKt$snapTo$20.L$1 = v0;
                anchoredDraggableKt$snapTo$20.L$2 = object0;
                return anchoredDraggableKt$snapTo$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                return this.invoke(((f)object0), ((v)object1), object2, ((d)object3));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                f f0 = (f)this.L$0;
                float f1 = ((E)(((v)this.L$1))).positionOf(this.L$2);
                if(!Float.isNaN(f1)) {
                    f.dragTo$default(f0, f1, 0.0f, 2, null);
                }
                return L.INSTANCE;
            }
        }, d0, 2, null);
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }
}

