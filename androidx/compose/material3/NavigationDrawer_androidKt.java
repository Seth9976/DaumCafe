package androidx.compose.material3;

import B.e;
import U7.p;
import U7.q;
import androidx.activity.compose.PredictiveBackHandlerKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.l;

public abstract class NavigationDrawer_androidKt {
    public static final float a;
    public static final float b;
    public static final float c;

    static {
        NavigationDrawer_androidKt.a = 12.0f;
        NavigationDrawer_androidKt.b = 24.0f;
        NavigationDrawer_androidKt.c = 48.0f;
    }

    public static final void DrawerPredictiveBackHandler(DrawerState drawerState0, q q0, o o0, int v) {
        t0 t01;
        t0 t00;
        int v3;
        boolean z8;
        o o1 = ((s)o0).startRestartGroup(1444817207);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(drawerState0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = new t0();
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            V v2 = ((I)object1).getCoroutineScope();
            boolean z = true;
            boolean z1 = ((s)o1).consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl;
            Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
            Ref.FloatRef ref$FloatRef1 = new Ref.FloatRef();
            Ref.FloatRef ref$FloatRef2 = new Ref.FloatRef();
            g0.e e0 = (g0.e)((s)o1).consume(CompositionLocalsKt.getLocalDensity());
            ref$FloatRef0.element = e0.toPx-0680j_4(NavigationDrawer_androidKt.a);
            ref$FloatRef1.element = e0.toPx-0680j_4(NavigationDrawer_androidKt.b);
            ref$FloatRef2.element = e0.toPx-0680j_4(NavigationDrawer_androidKt.c);
            boolean z2 = drawerState0.isOpen();
            boolean z3 = ((s)o1).changed(z1);
            boolean z4 = ((s)o1).changed(ref$FloatRef0.element);
            boolean z5 = ((s)o1).changed(ref$FloatRef1.element);
            boolean z6 = ((s)o1).changed(ref$FloatRef2.element);
            boolean z7 = ((s)o1).changedInstance(v2);
            Object object2 = ((s)o1).rememberedValue();
            if((z3 | z4 | z5 | z6 | z7 | ((v1 & 14) == 4 ? 1 : 0)) != 0 || object2 == n0.getEmpty()) {
                z8 = z2;
                v3 = v1 & 14;
                t00 = (t0)object0;
                object2 = new p(((t0)object0), v2, drawerState0, z1, ref$FloatRef0, ref$FloatRef1, ref$FloatRef2, null) {
                    final t0 $drawerPredictiveBackState;
                    final DrawerState $drawerState;
                    final boolean $isRtl;
                    final Ref.FloatRef $maxScaleXDistanceGrow;
                    final Ref.FloatRef $maxScaleXDistanceShrink;
                    final Ref.FloatRef $maxScaleYDistance;
                    final V $scope;
                    Object L$0;
                    int label;

                    {
                        this.$drawerPredictiveBackState = t00;
                        this.$scope = v0;
                        this.$drawerState = drawerState0;
                        this.$isRtl = z;
                        this.$maxScaleXDistanceGrow = ref$FloatRef0;
                        this.$maxScaleXDistanceShrink = ref$FloatRef1;
                        this.$maxScaleYDistance = ref$FloatRef2;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1(this.$drawerPredictiveBackState, this.$scope, this.$drawerState, this.$isRtl, this.$maxScaleXDistanceGrow, this.$maxScaleXDistanceShrink, this.$maxScaleYDistance, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((h)object0), ((d)object1));
                    }

                    public final Object invoke(h h0, d d0) {
                        return ((androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Throwable throwable0;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                h h0 = (h)this.L$0;
                                try {
                                    v1 v10 = new v1(this.$drawerPredictiveBackState, this.$isRtl, this.$maxScaleXDistanceGrow, this.$maxScaleXDistanceShrink, this.$maxScaleYDistance);
                                    this.label = 1;
                                    if(h0.collect(v10, this) != object1) {
                                        goto label_34;
                                    }
                                    return object1;
                                }
                                catch(CancellationException unused_ex) {
                                    try {
                                    label_16:
                                        this.$drawerPredictiveBackState.clear();
                                    }
                                    catch(Throwable throwable1) {
                                        goto label_24;
                                    }
                                    if(this.$drawerPredictiveBackState.getSwipeEdgeMatchesDrawer()) {
                                        androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1.2 navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$20 = new p(null) {
                                            final t0 $drawerPredictiveBackState;
                                            int label;

                                            {
                                                this.$drawerPredictiveBackState = t00;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                return new androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1.2(this.$drawerPredictiveBackState, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((d)object1));
                                            }

                                            public final Object invoke(V v0, d d0) {
                                                return ((androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        float f = this.$drawerPredictiveBackState.getScaleXDistance();
                                                        androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1.2.1 navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2$10 = new p() {
                                                            final t0 $drawerPredictiveBackState;

                                                            {
                                                                this.$drawerPredictiveBackState = t00;
                                                                super(2);
                                                            }

                                                            @Override  // U7.p
                                                            public Object invoke(Object object0, Object object1) {
                                                                this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue());
                                                                return L.INSTANCE;
                                                            }

                                                            public final void invoke(float f, float f1) {
                                                                this.$drawerPredictiveBackState.setScaleXDistance(f);
                                                            }
                                                        };
                                                        this.label = 1;
                                                        if(SuspendAnimationKt.animate$default(f, 0.0f, 0.0f, null, navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2$10, this, 12, null) == object1) {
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
                                                this.$drawerPredictiveBackState.clear();
                                                return L.INSTANCE;
                                            }
                                        };
                                        l.launch$default(this.$scope, null, null, navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$20, 3, null);
                                    }
                                    this.label = 3;
                                    if(this.$drawerState.close(this) == object1) {
                                        return object1;
                                    }
                                    break;
                                }
                                catch(Throwable throwable1) {
                                label_24:
                                    if(this.$drawerPredictiveBackState.getSwipeEdgeMatchesDrawer()) {
                                        androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1.2 navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$21 = new p(null) {
                                            final t0 $drawerPredictiveBackState;
                                            int label;

                                            {
                                                this.$drawerPredictiveBackState = t00;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                return new androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1.2(this.$drawerPredictiveBackState, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((d)object1));
                                            }

                                            public final Object invoke(V v0, d d0) {
                                                return ((androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        float f = this.$drawerPredictiveBackState.getScaleXDistance();
                                                        androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1.2.1 navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2$10 = new p() {
                                                            final t0 $drawerPredictiveBackState;

                                                            {
                                                                this.$drawerPredictiveBackState = t00;
                                                                super(2);
                                                            }

                                                            @Override  // U7.p
                                                            public Object invoke(Object object0, Object object1) {
                                                                this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue());
                                                                return L.INSTANCE;
                                                            }

                                                            public final void invoke(float f, float f1) {
                                                                this.$drawerPredictiveBackState.setScaleXDistance(f);
                                                            }
                                                        };
                                                        this.label = 1;
                                                        if(SuspendAnimationKt.animate$default(f, 0.0f, 0.0f, null, navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2$10, this, 12, null) == object1) {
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
                                                this.$drawerPredictiveBackState.clear();
                                                return L.INSTANCE;
                                            }
                                        };
                                        l.launch$default(this.$scope, null, null, navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$21, 3, null);
                                    }
                                    this.L$0 = throwable1;
                                    this.label = 4;
                                    if(this.$drawerState.close(this) == object1) {
                                        return object1;
                                    }
                                    throwable0 = throwable1;
                                }
                                throw throwable0;
                            label_34:
                                if(this.$drawerPredictiveBackState.getSwipeEdgeMatchesDrawer()) {
                                    androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1.2 navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$22 = new p(null) {
                                        final t0 $drawerPredictiveBackState;
                                        int label;

                                        {
                                            this.$drawerPredictiveBackState = t00;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            return new androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1.2(this.$drawerPredictiveBackState, d0);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((V)object0), ((d)object1));
                                        }

                                        public final Object invoke(V v0, d d0) {
                                            return ((androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    float f = this.$drawerPredictiveBackState.getScaleXDistance();
                                                    androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.2.1.2.1 navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2$10 = new p() {
                                                        final t0 $drawerPredictiveBackState;

                                                        {
                                                            this.$drawerPredictiveBackState = t00;
                                                            super(2);
                                                        }

                                                        @Override  // U7.p
                                                        public Object invoke(Object object0, Object object1) {
                                                            this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue());
                                                            return L.INSTANCE;
                                                        }

                                                        public final void invoke(float f, float f1) {
                                                            this.$drawerPredictiveBackState.setScaleXDistance(f);
                                                        }
                                                    };
                                                    this.label = 1;
                                                    if(SuspendAnimationKt.animate$default(f, 0.0f, 0.0f, null, navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2$10, this, 12, null) == object1) {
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
                                            this.$drawerPredictiveBackState.clear();
                                            return L.INSTANCE;
                                        }
                                    };
                                    l.launch$default(this.$scope, null, null, navigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$22, 3, null);
                                }
                                this.label = 2;
                                if(this.$drawerState.close(this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                try {
                                    r.throwOnFailure(object0);
                                    goto label_34;
                                }
                                catch(CancellationException unused_ex) {
                                    goto label_16;
                                }
                                catch(Throwable throwable1) {
                                    goto label_24;
                                }
                            }
                            case 2: 
                            case 3: {
                                r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            case 4: {
                                throwable0 = (Throwable)this.L$0;
                                r.throwOnFailure(object0);
                                throw throwable0;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        return L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            else {
                z8 = z2;
                v3 = v1 & 14;
                t00 = (t0)object0;
            }
            PredictiveBackHandlerKt.PredictiveBackHandler(z8, ((p)object2), ((s)o1), 0, 0);
            Boolean boolean0 = Boolean.valueOf(drawerState0.isClosed());
            if(v3 != 4) {
                z = false;
            }
            Object object3 = ((s)o1).rememberedValue();
            if(z || object3 == n0.getEmpty()) {
                t01 = t00;
                object3 = new p(drawerState0, t01, null) {
                    final t0 $drawerPredictiveBackState;
                    final DrawerState $drawerState;
                    int label;

                    {
                        this.$drawerState = drawerState0;
                        this.$drawerPredictiveBackState = t00;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.3.1(this.$drawerState, this.$drawerPredictiveBackState, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.material3.NavigationDrawer_androidKt.DrawerPredictiveBackHandler.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        if(this.$drawerState.isClosed()) {
                            this.$drawerPredictiveBackState.clear();
                        }
                        return L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object3);
            }
            else {
                t01 = t00;
            }
            EffectsKt.LaunchedEffect(boolean0, ((p)object3), ((s)o1), 0);
            q0.invoke(t01, ((s)o1), ((int)(v1 & 0x70 | 6)));
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(drawerState0, q0, v) {
                final int $$changed;
                final q $content;
                final DrawerState $drawerState;

                {
                    this.$drawerState = drawerState0;
                    this.$content = q0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    NavigationDrawer_androidKt.DrawerPredictiveBackHandler(this.$drawerState, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final float getPredictiveBackDrawerMaxScaleXDistanceGrow() {
        return NavigationDrawer_androidKt.a;
    }

    public static final float getPredictiveBackDrawerMaxScaleXDistanceShrink() {
        return NavigationDrawer_androidKt.b;
    }

    public static final float getPredictiveBackDrawerMaxScaleYDistance() {
        return NavigationDrawer_androidKt.c;
    }
}

