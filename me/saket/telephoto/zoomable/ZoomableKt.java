package me.saket.telephoto.zoomable;

import O.i;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.layout.F0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.w;
import g0.B;
import g0.J;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt;
import me.saket.telephoto.zoomable.internal.TransformableKt;
import me.saket.telephoto.zoomable.internal.TransformableStateKt;
import me.saket.telephoto.zoomable.internal.e;
import me.saket.telephoto.zoomable.internal.f;
import me.saket.telephoto.zoomable.internal.g;
import me.saket.telephoto.zoomable.internal.h;

public abstract class ZoomableKt {
    public static final w zoomable(w w0, ZoomableState zoomableState0, boolean z, l l0, l l1, boolean z1) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(zoomableState0, "state");
        return n.composed$default(w0, null, new q(zoomableState0, z, l0, l1, z1) {
            final boolean $clipToBounds;
            final boolean $enabled;
            final l $onClick;
            final l $onLongClick;
            final ZoomableState $state;

            {
                this.$state = zoomableState0;
                this.$enabled = z;
                this.$onClick = l0;
                this.$onLongClick = l1;
                this.$clipToBounds = z1;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                w w5;
                w w3;
                w w1 = w0;
                A.checkNotNullParameter(w1, "$this$composed");
                ((s)o0).startReplaceableGroup(0xB5F314A9);
                ((s)o0).startReplaceableGroup(0xCDD55BA1);
                if(this.$state.isReadyToInteract$zoomable_release()) {
                    e e0 = g.rememberHapticFeedbackPerformer(((s)o0), 0);
                    g0.e e1 = (g0.e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
                    ((s)o0).startReplaceableGroup(0x2E20B340);
                    ((s)o0).startReplaceableGroup(0xE2A708A4);
                    Object object0 = ((s)o0).rememberedValue();
                    if(object0 == o.Companion.getEmpty()) {
                        object0 = B.e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o0)), ((s)o0));
                    }
                    ((s)o0).endReplaceableGroup();
                    V v1 = ((I)object0).getCoroutineScope();
                    ((s)o0).endReplaceableGroup();
                    me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.1 zoomableKt$zoomable$1$zoomableModifier$10 = new l() {
                        {
                            super(1, object0, ZoomableState.class, "canConsumePanChange", "canConsumePanChange-k-4lQ0M$zoomable_release(J)Z", 0);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                        }

                        public final Boolean invoke-k-4lQ0M(long v) {
                            return Boolean.valueOf(((ZoomableState)this.receiver).canConsumePanChange-k-4lQ0M$zoomable_release(v));
                        }
                    };
                    me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.2 zoomableKt$zoomable$1$zoomableModifier$20 = new l(this.$state, e0, e1) {
                        final g0.e $density;
                        final e $hapticFeedbackPerformer;
                        final V $scope;
                        final ZoomableState $state;

                        {
                            this.$scope = v0;
                            this.$state = zoomableState0;
                            this.$hapticFeedbackPerformer = e0;
                            this.$density = e1;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke-TH1AsA0(((J)object0).unbox-impl());
                            return L.INSTANCE;
                        }

                        public final void invoke-TH1AsA0(long v) {
                            me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.2.1 zoomableKt$zoomable$1$zoomableModifier$2$10 = new p(this.$hapticFeedbackPerformer, v, this.$density, null) {
                                final g0.e $density;
                                final e $hapticFeedbackPerformer;
                                final ZoomableState $state;
                                final long $velocity;
                                int label;

                                {
                                    this.$state = zoomableState0;
                                    this.$hapticFeedbackPerformer = e0;
                                    this.$velocity = v;
                                    this.$density = e1;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.2.1(this.$state, this.$hapticFeedbackPerformer, this.$velocity, this.$density, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            if(this.$state.isZoomOutsideRange$zoomable_release()) {
                                                ((f)this.$hapticFeedbackPerformer).performHapticFeedback();
                                                this.label = 1;
                                                if(this.$state.smoothlySettleZoomOnGestureEnd$zoomable_release(this) == object1) {
                                                    return object1;
                                                }
                                            }
                                            else {
                                                this.label = 2;
                                                if(this.$state.fling-BMRW4eQ$zoomable_release(this.$velocity, this.$density, this) == object1) {
                                                    return object1;
                                                }
                                            }
                                            return L.INSTANCE;
                                        }
                                        case 1: 
                                        case 2: {
                                            r.throwOnFailure(object0);
                                            return L.INSTANCE;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                }
                            };
                            kotlinx.coroutines.l.launch$default(this.$scope, null, null, zoomableKt$zoomable$1$zoomableModifier$2$10, 3, null);
                        }
                    };
                    w w2 = TransformableKt.transformable$default(w.Companion, this.$state.getTransformableState$zoomable_release(), zoomableKt$zoomable$1$zoomableModifier$10, false, zoomableKt$zoomable$1$zoomableModifier$20, this.$enabled, 4, null);
                    me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.3 zoomableKt$zoomable$1$zoomableModifier$30 = new l(this.$state) {
                        final V $scope;
                        final ZoomableState $state;

                        {
                            this.$scope = v0;
                            this.$state = zoomableState0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                            return L.INSTANCE;
                        }

                        public final void invoke-k-4lQ0M(long v) {
                            me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.3.1 zoomableKt$zoomable$1$zoomableModifier$3$10 = new p(null) {
                                final ZoomableState $state;
                                int label;

                                {
                                    this.$state = zoomableState0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.3.1(this.$state, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            this.label = 1;
                                            return TransformableStateKt.stopTransformation(this.$state.getTransformableState$zoomable_release(), h.INSTANCE.getFlingAnimation(), this) == object1 ? object1 : L.INSTANCE;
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
                            kotlinx.coroutines.l.launch$default(this.$scope, null, null, zoomableKt$zoomable$1$zoomableModifier$3$10, 3, null);
                        }
                    };
                    me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.4 zoomableKt$zoomable$1$zoomableModifier$40 = new l(this.$state) {
                        final V $scope;
                        final ZoomableState $state;

                        {
                            this.$scope = v0;
                            this.$state = zoomableState0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                            return L.INSTANCE;
                        }

                        public final void invoke-k-4lQ0M(long v) {
                            me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.4.1 zoomableKt$zoomable$1$zoomableModifier$4$10 = new p(v, null) {
                                final long $centroid;
                                final ZoomableState $state;
                                int label;

                                {
                                    this.$state = zoomableState0;
                                    this.$centroid = v;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.4.1(this.$state, this.$centroid, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.4.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            this.label = 1;
                                            return this.$state.handleDoubleTapZoomTo-3MmeM6k$zoomable_release(this.$centroid, this) == object1 ? object1 : L.INSTANCE;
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
                            kotlinx.coroutines.l.launch$default(this.$scope, null, null, zoomableKt$zoomable$1$zoomableModifier$4$10, 3, null);
                        }
                    };
                    me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.5 zoomableKt$zoomable$1$zoomableModifier$50 = new U7.a(v1, e0) {
                        final e $hapticFeedbackPerformer;
                        final V $scope;
                        final ZoomableState $state;

                        {
                            this.$state = zoomableState0;
                            this.$scope = v0;
                            this.$hapticFeedbackPerformer = e0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            if(this.$state.isZoomOutsideRange$zoomable_release()) {
                                me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.5.1 zoomableKt$zoomable$1$zoomableModifier$5$10 = new p(this.$state, null) {
                                    final e $hapticFeedbackPerformer;
                                    final ZoomableState $state;
                                    int label;

                                    {
                                        this.$hapticFeedbackPerformer = e0;
                                        this.$state = zoomableState0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.5.1(this.$hapticFeedbackPerformer, this.$state, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((me.saket.telephoto.zoomable.ZoomableKt.zoomable.1.zoomableModifier.5.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                ((f)this.$hapticFeedbackPerformer).performHapticFeedback();
                                                this.label = 1;
                                                return this.$state.smoothlySettleZoomOnGestureEnd$zoomable_release(this) == object1 ? object1 : L.INSTANCE;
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
                                kotlinx.coroutines.l.launch$default(this.$scope, null, null, zoomableKt$zoomable$1$zoomableModifier$5$10, 3, null);
                            }
                        }
                    };
                    w3 = TappableAndQuickZoomableKt.tappableAndQuickZoomable(w2, zoomableKt$zoomable$1$zoomableModifier$30, this.$onClick, this.$onLongClick, zoomableKt$zoomable$1$zoomableModifier$40, zoomableKt$zoomable$1$zoomableModifier$50, this.$state.getTransformableState$zoomable_release(), this.$enabled);
                }
                else {
                    w3 = w.Companion;
                }
                ((s)o0).endReplaceableGroup();
                if(this.$clipToBounds) {
                    w1 = androidx.compose.ui.draw.f.clipToBounds(w0);
                }
                ZoomableState zoomableState0 = this.$state;
                ((s)o0).startReplaceableGroup(0x44FAF204);
                boolean z = ((s)o0).changed(zoomableState0);
                Object object1 = ((s)o0).rememberedValue();
                if(z || object1 == o.Companion.getEmpty()) {
                    object1 = new l() {
                        final ZoomableState $state;

                        {
                            this.$state = zoomableState0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke-ozmzZPI(((g0.A)object0).unbox-impl());
                            return L.INSTANCE;
                        }

                        public final void invoke-ozmzZPI(long v) {
                            this.$state.setContentLayoutSize-uvyYCjk$zoomable_release(B.toSize-ozmzZPI(v));
                        }
                    };
                    ((s)o0).updateRememberedValue(object1);
                }
                ((s)o0).endReplaceableGroup();
                w w4 = F0.onSizeChanged(w1, ((l)object1)).then(w3);
                if(this.$state.getAutoApplyTransformations()) {
                    me.saket.telephoto.zoomable.o o1 = this.$state.getContentTransformation();
                    w5 = ZoomableContentTransformationKt.applyTransformation(w.Companion, o1);
                }
                else {
                    w5 = w.Companion;
                }
                w w6 = w4.then(w5);
                ((s)o0).endReplaceableGroup();
                return w6;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }, 1, null);
    }

    public static w zoomable$default(w w0, ZoomableState zoomableState0, boolean z, l l0, l l1, boolean z1, int v, Object object0) {
        boolean z2 = (v & 2) == 0 ? z : true;
        l l2 = (v & 4) == 0 ? l0 : null;
        l l3 = (v & 8) == 0 ? l1 : null;
        return (v & 16) == 0 ? ZoomableKt.zoomable(w0, zoomableState0, z2, l2, l3, z1) : ZoomableKt.zoomable(w0, zoomableState0, z2, l2, l3, true);
    }
}

