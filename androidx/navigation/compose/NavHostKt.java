package androidx.navigation.compose;

import U7.l;
import U7.p;
import android.annotation.SuppressLint;
import androidx.activity.compose.PredictiveBackHandlerKt;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.E0;
import androidx.compose.animation.core.SeekableTransitionState;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.g0;
import androidx.compose.animation.q;
import androidx.compose.animation.x;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.SaveableStateHolderKt;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.z0;
import androidx.compose.ui.g;
import androidx.compose.ui.w;
import androidx.lifecycle.F;
import androidx.lifecycle.P0;
import androidx.lifecycle.viewmodel.compose.a;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.Navigator;
import androidx.navigation.Q;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.G0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;

public abstract class NavHostKt {
    @f
    public static final void NavHost(Q q0, NavGraph navGraph0, w w0, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xC6F51DC0);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(navGraph0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w1 = (v1 & 4) == 0 ? w0 : w.Companion;
            NavHostKt.NavHost(q0, navGraph0, w1, null, null, null, null, null, null, o1, v2 & 0x3FE, 504);
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(q0, navGraph0, w1, v, v1) {
                final int $$changed;
                final int $$default;
                final NavGraph $graph;
                final w $modifier;
                final Q $navController;

                {
                    this.$navController = q0;
                    this.$graph = navGraph0;
                    this.$modifier = w0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    NavHostKt.NavHost(this.$navController, this.$graph, this.$modifier, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @SuppressLint({"StateFlowValueCalledInComposition"})
    public static final void NavHost(Q q0, NavGraph navGraph0, w w0, g g0, l l0, l l1, l l2, l l3, l l4, o o0, int v, int v1) {
        m m0;
        Map map0;
        l l20;
        l l19;
        l l18;
        l l17;
        g g4;
        l l14;
        l l13;
        l l12;
        g g2;
        w w2;
        l l11;
        l l10;
        l l16;
        int v4;
        l l15;
        int v3;
        l l9;
        l l8;
        g g1;
        w w1;
        l l7;
        l l6;
        l l5;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x8AE59928);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(navGraph0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(g0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x20000 : 0x10000);
        }
        if((v & 0x180000) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o1).changedInstance(l2) ? 0x80000 : 0x100000);
        }
        if((v & 0xC00000) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o1).changedInstance(l3) ? 0x400000 : 0x800000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o1).changedInstance(l4) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) == 0x2492492 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            l5 = l1;
            l6 = l2;
            l7 = l4;
            w1 = w0;
            g1 = g0;
            l8 = l0;
            l9 = l3;
        }
        else {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v1 & 4) == 0 ? w0 : w.Companion;
                g2 = (v1 & 8) == 0 ? g0 : g.Companion.getTopStart();
                l12 = (v1 & 16) == 0 ? l0 : androidx.navigation.compose.NavHostKt.NavHost.23.INSTANCE;
                l13 = (v1 & 0x20) == 0 ? l1 : androidx.navigation.compose.NavHostKt.NavHost.24.INSTANCE;
                if((v1 & 0x40) == 0) {
                    v3 = v2;
                    l15 = l2;
                }
                else {
                    v3 = v2 & 0xFFC7FFFF;
                    l15 = l12;
                }
                if((v1 & 0x80) == 0) {
                    v4 = v3;
                    l16 = l3;
                }
                else {
                    v4 = v3 & 0xFE3FFFFF;
                    l16 = l13;
                }
                l11 = (v1 & 0x100) == 0 ? l4 : null;
                l10 = l15;
                v2 = v4;
                l14 = l16;
            }
            else {
                s0.skipToGroupEnd();
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                l10 = l2;
                l11 = l4;
                w2 = w0;
                g2 = g0;
                l12 = l0;
                l13 = l1;
                l14 = l3;
            }
            s0.endDefaults();
            F f0 = (F)s0.consume(androidx.lifecycle.compose.p.getLocalLifecycleOwner());
            P0 p00 = a.INSTANCE.getCurrent(s0, a.$stable);
            if(p00 == null) {
                throw new IllegalStateException("NavHost requires a ViewModelStoreOwner to be provided via LocalViewModelStoreOwner");
            }
            q0.setViewModelStore(p00.getViewModelStore());
            q0.setGraph(navGraph0);
            Navigator navigator0 = q0.getNavigatorProvider().getNavigator("composable");
            androidx.navigation.compose.g g3 = navigator0 instanceof androidx.navigation.compose.g ? ((androidx.navigation.compose.g)navigator0) : null;
            if(g3 == null) {
                u1 u10 = s0.endRestartGroup();
                if(u10 != null) {
                    ((RecomposeScopeImpl)u10).updateScope(new p(q0, navGraph0, w2, g2, l12, l13, l10, l14, l11, v, v1) {
                        final int $$changed;
                        final int $$default;
                        final g $contentAlignment;
                        final l $enterTransition;
                        final l $exitTransition;
                        final NavGraph $graph;
                        final w $modifier;
                        final Q $navController;
                        final l $popEnterTransition;
                        final l $popExitTransition;
                        final l $sizeTransform;

                        {
                            this.$navController = q0;
                            this.$graph = navGraph0;
                            this.$modifier = w0;
                            this.$contentAlignment = g0;
                            this.$enterTransition = l0;
                            this.$exitTransition = l1;
                            this.$popEnterTransition = l2;
                            this.$popExitTransition = l3;
                            this.$sizeTransform = l4;
                            this.$$changed = v;
                            this.$$default = v1;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            NavHostKt.NavHost(this.$navController, this.$graph, this.$modifier, this.$contentAlignment, this.$enterTransition, this.$exitTransition, this.$popEnterTransition, this.$popExitTransition, this.$sizeTransform, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                        }
                    });
                }
                return;
            }
            a2 a20 = N1.collectAsState(g3.getBackStack(), null, s0, 0, 1);
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = U0.mutableFloatStateOf(0.0f);
                s0.updateRememberedValue(object0);
            }
            Object object1 = s0.rememberedValue();
            if(object1 == n0.getEmpty()) {
                g4 = g2;
                object1 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                s0.updateRememberedValue(object1);
            }
            else {
                g4 = g2;
            }
            boolean z = ((List)a20.getValue()).size() > 1;
            boolean z1 = s0.changed(a20);
            boolean z2 = s0.changed(g3);
            Object object2 = s0.rememberedValue();
            if((z1 | z2) != 0 || object2 == n0.getEmpty()) {
                object2 = new p(g3, a20, ((z0)object0), ((D0)object1), null) {
                    final androidx.navigation.compose.g $composeNavigator;
                    final a2 $currentBackStack$delegate;
                    final D0 $inPredictiveBack$delegate;
                    final z0 $progress$delegate;
                    Object L$0;
                    int label;

                    {
                        this.$composeNavigator = g0;
                        this.$currentBackStack$delegate = a20;
                        this.$progress$delegate = z00;
                        this.$inPredictiveBack$delegate = d00;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.navigation.compose.NavHostKt.NavHost.25.1(this.$composeNavigator, this.$currentBackStack$delegate, this.$progress$delegate, this.$inPredictiveBack$delegate, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((h)object0), ((d)object1));
                    }

                    public final Object invoke(h h0, d d0) {
                        return ((androidx.navigation.compose.NavHostKt.NavHost.25.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        androidx.navigation.s s2;
                        androidx.navigation.s s0;
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                h h0 = (h)this.L$0;
                                if(NavHostKt.access$NavHost$lambda$6(this.$currentBackStack$delegate).size() > 1) {
                                    NavHostKt.access$NavHost$lambda$9(this.$progress$delegate, 0.0f);
                                    s0 = (androidx.navigation.s)s0.lastOrNull(NavHostKt.access$NavHost$lambda$6(this.$currentBackStack$delegate));
                                    A.checkNotNull(s0);
                                    this.$composeNavigator.prepareForTransition(s0);
                                    androidx.navigation.s s1 = (androidx.navigation.s)NavHostKt.access$NavHost$lambda$6(this.$currentBackStack$delegate).get(NavHostKt.access$NavHost$lambda$6(this.$currentBackStack$delegate).size() - 2);
                                    this.$composeNavigator.prepareForTransition(s1);
                                }
                                else {
                                    s0 = null;
                                }
                                try {
                                    androidx.navigation.compose.n n0 = new androidx.navigation.compose.n(this.$currentBackStack$delegate, this.$inPredictiveBack$delegate, this.$progress$delegate);
                                    this.L$0 = s0;
                                    this.label = 1;
                                    if(h0.collect(n0, this) == object1) {
                                        return object1;
                                    }
                                    s2 = s0;
                                    goto label_23;
                                }
                                catch(CancellationException unused_ex) {
                                    break;
                                }
                            }
                            case 1: {
                                s2 = (androidx.navigation.s)this.L$0;
                                try {
                                    r.throwOnFailure(object0);
                                label_23:
                                    if(NavHostKt.access$NavHost$lambda$6(this.$currentBackStack$delegate).size() > 1) {
                                        NavHostKt.access$NavHost$lambda$12(this.$inPredictiveBack$delegate, false);
                                        A.checkNotNull(s2);
                                        this.$composeNavigator.popBackStack(s2, false);
                                        return L.INSTANCE;
                                    }
                                    return L.INSTANCE;
                                }
                                catch(CancellationException unused_ex) {
                                    break;
                                }
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        if(NavHostKt.access$NavHost$lambda$6(this.$currentBackStack$delegate).size() > 1) {
                            NavHostKt.access$NavHost$lambda$12(this.$inPredictiveBack$delegate, false);
                        }
                        return L.INSTANCE;
                    }
                };
                s0.updateRememberedValue(object2);
            }
            PredictiveBackHandlerKt.PredictiveBackHandler(z, ((p)object2), s0, 0, 0);
            boolean z3 = s0.changedInstance(q0);
            boolean z4 = s0.changedInstance(f0);
            Object object3 = s0.rememberedValue();
            if((z3 | z4) != 0 || object3 == n0.getEmpty()) {
                object3 = new l(q0, f0) {
                    final F $lifecycleOwner;
                    final Q $navController;

                    {
                        this.$navController = q0;
                        this.$lifecycleOwner = f0;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        this.$navController.setLifecycleOwner(this.$lifecycleOwner);
                        return new androidx.navigation.compose.o();
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                s0.updateRememberedValue(object3);
            }
            EffectsKt.DisposableEffect(f0, ((l)object3), s0, 0);
            androidx.compose.runtime.saveable.a a0 = SaveableStateHolderKt.rememberSaveableStateHolder(s0, 0);
            a2 a21 = N1.collectAsState(q0.getVisibleEntries(), null, s0, 0, 1);
            Object object4 = s0.rememberedValue();
            if(object4 == n0.getEmpty()) {
                object4 = N1.derivedStateOf(new U7.a(a21) {
                    final a2 $allVisibleEntries$delegate;

                    {
                        this.$allVisibleEntries$delegate = a20;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }

                    public final List invoke() {
                        Iterable iterable0 = NavHostKt.access$NavHost$lambda$15(this.$allVisibleEntries$delegate);
                        List list0 = new ArrayList();
                        for(Object object0: iterable0) {
                            if(A.areEqual(((androidx.navigation.s)object0).getDestination().getNavigatorName(), "composable")) {
                                list0.add(object0);
                            }
                        }
                        return list0;
                    }
                });
                s0.updateRememberedValue(object4);
            }
            androidx.navigation.s s1 = (androidx.navigation.s)s0.lastOrNull(((List)((a2)object4).getValue()));
            Object object5 = s0.rememberedValue();
            if(object5 == n0.getEmpty()) {
                object5 = new LinkedHashMap();
                s0.updateRememberedValue(object5);
            }
            s0.startReplaceGroup(0x26F18F80);
            if(s1 == null) {
                l20 = l12;
                l5 = l13;
                l17 = l10;
                l19 = l14;
                l18 = l11;
                m0 = null;
            }
            else {
                boolean z5 = s0.changed(g3);
                boolean z6 = (v2 & 0x380000 ^ 0x180000) > 0x100000 && s0.changed(l10) || (v2 & 0x180000) == 0x100000;
                Object object6 = s0.rememberedValue();
                if((z6 | z5 | ((0xE000 & v2) == 0x4000 ? 1 : 0)) != 0 || object6 == n0.getEmpty()) {
                    object6 = new l(g3, l10, l12, ((D0)object1)) {
                        final androidx.navigation.compose.g $composeNavigator;
                        final l $enterTransition;
                        final D0 $inPredictiveBack$delegate;
                        final l $popEnterTransition;

                        {
                            this.$composeNavigator = g0;
                            this.$popEnterTransition = l0;
                            this.$enterTransition = l1;
                            this.$inPredictiveBack$delegate = d00;
                            super(1);
                        }

                        public final x invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                            NavDestination navDestination0 = ((androidx.navigation.s)((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0).getTargetState()).getDestination();
                            A.checkNotNull(navDestination0, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                            if(!((Boolean)this.$composeNavigator.isPop$navigation_compose_release().getValue()).booleanValue() && !NavHostKt.access$NavHost$lambda$11(this.$inPredictiveBack$delegate)) {
                                for(Object object0: NavDestination.Companion.getHierarchy(((ComposeNavigator.Destination)navDestination0))) {
                                    x x0 = NavHostKt.access$createEnterTransition(((NavDestination)object0), ((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0));
                                    if(x0 != null) {
                                        return x0 == null ? ((x)this.$enterTransition.invoke(((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0))) : x0;
                                    }
                                    if(false) {
                                        break;
                                    }
                                }
                                return (x)this.$enterTransition.invoke(((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0));
                            }
                            for(Object object1: NavDestination.Companion.getHierarchy(((ComposeNavigator.Destination)navDestination0))) {
                                x x1 = NavHostKt.access$createPopEnterTransition(((NavDestination)object1), ((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0));
                                if(x1 != null) {
                                    return x1 == null ? ((x)this.$popEnterTransition.invoke(((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0))) : x1;
                                }
                                if(false) {
                                    break;
                                }
                            }
                            return (x)this.$popEnterTransition.invoke(((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0));
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((AnimatedContentTransitionScope)object0));
                        }
                    };
                    s0.updateRememberedValue(object6);
                }
                boolean z7 = s0.changed(g3);
                l17 = l10;
                boolean z8 = (0x1C00000 & v2 ^ 0xC00000) > 0x800000 && s0.changed(l14) || (v2 & 0xC00000) == 0x800000;
                Object object7 = s0.rememberedValue();
                if((z8 | z7 | ((0x70000 & v2) == 0x20000 ? 1 : 0)) != 0 || object7 == n0.getEmpty()) {
                    object7 = new l(g3, l14, l13, ((D0)object1)) {
                        final androidx.navigation.compose.g $composeNavigator;
                        final l $exitTransition;
                        final D0 $inPredictiveBack$delegate;
                        final l $popExitTransition;

                        {
                            this.$composeNavigator = g0;
                            this.$popExitTransition = l0;
                            this.$exitTransition = l1;
                            this.$inPredictiveBack$delegate = d00;
                            super(1);
                        }

                        public final androidx.compose.animation.A invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                            NavDestination navDestination0 = ((androidx.navigation.s)((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0).getInitialState()).getDestination();
                            A.checkNotNull(navDestination0, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                            if(!((Boolean)this.$composeNavigator.isPop$navigation_compose_release().getValue()).booleanValue() && !NavHostKt.access$NavHost$lambda$11(this.$inPredictiveBack$delegate)) {
                                for(Object object0: NavDestination.Companion.getHierarchy(((ComposeNavigator.Destination)navDestination0))) {
                                    androidx.compose.animation.A a0 = NavHostKt.access$createExitTransition(((NavDestination)object0), ((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0));
                                    if(a0 != null) {
                                        return a0 == null ? ((androidx.compose.animation.A)this.$exitTransition.invoke(((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0))) : a0;
                                    }
                                    if(false) {
                                        break;
                                    }
                                }
                                return (androidx.compose.animation.A)this.$exitTransition.invoke(((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0));
                            }
                            for(Object object1: NavDestination.Companion.getHierarchy(((ComposeNavigator.Destination)navDestination0))) {
                                androidx.compose.animation.A a1 = NavHostKt.access$createPopExitTransition(((NavDestination)object1), ((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0));
                                if(a1 != null) {
                                    return a1 == null ? ((androidx.compose.animation.A)this.$popExitTransition.invoke(((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0))) : a1;
                                }
                                if(false) {
                                    break;
                                }
                            }
                            return (androidx.compose.animation.A)this.$popExitTransition.invoke(((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0));
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((AnimatedContentTransitionScope)object0));
                        }
                    };
                    s0.updateRememberedValue(object7);
                }
                Object object8 = s0.rememberedValue();
                if((0xE000000 & v2) == 0x4000000 || object8 == n0.getEmpty()) {
                    object8 = new l(l11) {
                        final l $sizeTransform;

                        {
                            this.$sizeTransform = l0;
                            super(1);
                        }

                        public final g0 invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                            g0 g00 = null;
                            NavDestination navDestination0 = ((androidx.navigation.s)((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0).getTargetState()).getDestination();
                            A.checkNotNull(navDestination0, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                            for(Object object0: NavDestination.Companion.getHierarchy(((ComposeNavigator.Destination)navDestination0))) {
                                g0 g01 = NavHostKt.access$createSizeTransform(((NavDestination)object0), ((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0));
                                if(g01 != null) {
                                    g00 = g01;
                                    break;
                                }
                            }
                            if(g00 == null) {
                                return this.$sizeTransform == null ? null : ((g0)this.$sizeTransform.invoke(((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0)));
                            }
                            return g00;
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((AnimatedContentTransitionScope)object0));
                        }
                    };
                    s0.updateRememberedValue(object8);
                }
                boolean z9 = s0.changed(g3);
                l18 = l11;
                Object object9 = s0.rememberedValue();
                if(z9) {
                    l19 = l14;
                    object9 = new l(((a2)object4), g3) {
                        final androidx.navigation.compose.g $composeNavigator;
                        final a2 $visibleEntries$delegate;

                        {
                            this.$visibleEntries$delegate = a20;
                            this.$composeNavigator = g0;
                            super(1);
                        }

                        public final Y invoke(a0 a00) {
                            return new androidx.navigation.compose.p(this.$visibleEntries$delegate, this.$composeNavigator);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((a0)object0));
                        }
                    };
                    s0.updateRememberedValue(object9);
                }
                else {
                    l19 = l14;
                    if(object9 == n0.getEmpty()) {
                        object9 = new l(((a2)object4), g3) {
                            final androidx.navigation.compose.g $composeNavigator;
                            final a2 $visibleEntries$delegate;

                            {
                                this.$visibleEntries$delegate = a20;
                                this.$composeNavigator = g0;
                                super(1);
                            }

                            public final Y invoke(a0 a00) {
                                return new androidx.navigation.compose.p(this.$visibleEntries$delegate, this.$composeNavigator);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((a0)object0));
                            }
                        };
                        s0.updateRememberedValue(object9);
                    }
                }
                EffectsKt.DisposableEffect(Boolean.TRUE, ((l)object9), s0, 6);
                Object object10 = s0.rememberedValue();
                if(object10 == n0.getEmpty()) {
                    object10 = new SeekableTransitionState(s1);
                    s0.updateRememberedValue(object10);
                }
                l5 = l13;
                Transition transition0 = TransitionKt.rememberTransition(((SeekableTransitionState)object10), "entry", s0, SeekableTransitionState.$stable | 0x30, 0);
                if(((Boolean)((D0)object1).getValue()).booleanValue()) {
                    s0.startReplaceGroup(-1218260648);
                    Float float0 = ((z0)object0).getFloatValue();
                    boolean z10 = s0.changed(a20);
                    boolean z11 = s0.changedInstance(((SeekableTransitionState)object10));
                    l20 = l12;
                    Object object11 = s0.rememberedValue();
                    if((z10 | z11) != 0 || object11 == n0.getEmpty()) {
                        object11 = new p(((SeekableTransitionState)object10), a20, ((z0)object0), null) {
                            final a2 $currentBackStack$delegate;
                            final z0 $progress$delegate;
                            final SeekableTransitionState $transitionState;
                            int label;

                            {
                                this.$transitionState = seekableTransitionState0;
                                this.$currentBackStack$delegate = a20;
                                this.$progress$delegate = z00;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.navigation.compose.NavHostKt.NavHost.28.1(this.$transitionState, this.$currentBackStack$delegate, this.$progress$delegate, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.navigation.compose.NavHostKt.NavHost.28.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        androidx.navigation.s s0 = (androidx.navigation.s)NavHostKt.access$NavHost$lambda$6(this.$currentBackStack$delegate).get(NavHostKt.access$NavHost$lambda$6(this.$currentBackStack$delegate).size() - 2);
                                        float f = NavHostKt.access$NavHost$lambda$8(this.$progress$delegate);
                                        this.label = 1;
                                        return this.$transitionState.seekTo(f, s0, this) == object1 ? object1 : L.INSTANCE;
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
                        s0.updateRememberedValue(object11);
                    }
                    EffectsKt.LaunchedEffect(float0, ((p)object11), s0, 0);
                    s0.endReplaceGroup();
                    map0 = (Map)object5;
                    m0 = null;
                }
                else {
                    l20 = l12;
                    s0.startReplaceGroup(-1218005611);
                    boolean z12 = s0.changedInstance(((SeekableTransitionState)object10));
                    boolean z13 = s0.changedInstance(s1);
                    boolean z14 = s0.changed(transition0);
                    Object object12 = s0.rememberedValue();
                    if((z12 | z13 | z14) != 0 || object12 == n0.getEmpty()) {
                        m0 = null;
                        object12 = new p(((SeekableTransitionState)object10), s1, transition0, null) {
                            final androidx.navigation.s $backStackEntry;
                            final Transition $transition;
                            final SeekableTransitionState $transitionState;
                            private Object L$0;
                            int label;

                            {
                                this.$transitionState = seekableTransitionState0;
                                this.$backStackEntry = s0;
                                this.$transition = transition0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.navigation.compose.NavHostKt.NavHost.29.1(this.$transitionState, this.$backStackEntry, this.$transition, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.navigation.compose.NavHostKt.NavHost.29.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        V v0 = (V)this.L$0;
                                        if(A.areEqual(this.$transitionState.getCurrentState(), this.$backStackEntry)) {
                                            long v1 = this.$transition.getTotalDurationNanos();
                                            float f = this.$transitionState.getFraction();
                                            E0 e00 = androidx.compose.animation.core.f.tween$default(((int)(this.$transitionState.getFraction() * ((float)(v1 / 1000000L)))), 0, null, 6, null);
                                            androidx.navigation.compose.NavHostKt.NavHost.29.1.1 navHostKt$NavHost$29$1$10 = new p(this.$transitionState, this.$backStackEntry) {
                                                final V $$this$LaunchedEffect;
                                                final androidx.navigation.s $backStackEntry;
                                                final SeekableTransitionState $transitionState;

                                                {
                                                    this.$$this$LaunchedEffect = v0;
                                                    this.$transitionState = seekableTransitionState0;
                                                    this.$backStackEntry = s0;
                                                    super(2);
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue());
                                                    return L.INSTANCE;
                                                }

                                                public final void invoke(float f, float f1) {
                                                    androidx.navigation.compose.NavHostKt.NavHost.29.1.1.1 navHostKt$NavHost$29$1$1$10 = new p(this.$transitionState, this.$backStackEntry, null) {
                                                        final androidx.navigation.s $backStackEntry;
                                                        final SeekableTransitionState $transitionState;
                                                        final float $value;
                                                        int label;

                                                        {
                                                            this.$value = f;
                                                            this.$transitionState = seekableTransitionState0;
                                                            this.$backStackEntry = s0;
                                                            super(2, d0);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final d create(Object object0, d d0) {
                                                            return new androidx.navigation.compose.NavHostKt.NavHost.29.1.1.1(this.$value, this.$transitionState, this.$backStackEntry, d0);
                                                        }

                                                        @Override  // U7.p
                                                        public Object invoke(Object object0, Object object1) {
                                                            return this.invoke(((V)object0), ((d)object1));
                                                        }

                                                        public final Object invoke(V v0, d d0) {
                                                            return ((androidx.navigation.compose.NavHostKt.NavHost.29.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Object invokeSuspend(Object object0) {
                                                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                            switch(this.label) {
                                                                case 0: {
                                                                    r.throwOnFailure(object0);
                                                                    float f = this.$value;
                                                                    if(f > 0.0f) {
                                                                        this.label = 1;
                                                                        if(SeekableTransitionState.seekTo$default(this.$transitionState, f, null, this, 2, null) == object1) {
                                                                            return object1;
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                                case 1: {
                                                                    r.throwOnFailure(object0);
                                                                    break;
                                                                }
                                                                case 2: {
                                                                    r.throwOnFailure(object0);
                                                                    return L.INSTANCE;
                                                                }
                                                                default: {
                                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                                }
                                                            }
                                                            if(this.$value == 0.0f) {
                                                                this.label = 2;
                                                                if(this.$transitionState.snapTo(this.$backStackEntry, this) == object1) {
                                                                    return object1;
                                                                }
                                                            }
                                                            return L.INSTANCE;
                                                        }
                                                    };
                                                    kotlinx.coroutines.l.launch$default(this.$$this$LaunchedEffect, null, null, navHostKt$NavHost$29$1$1$10, 3, null);
                                                }
                                            };
                                            this.label = 2;
                                            if(SuspendAnimationKt.animate$default(f, 0.0f, 0.0f, e00, navHostKt$NavHost$29$1$10, this, 4, null) == object1) {
                                                return object1;
                                            }
                                        }
                                        else {
                                            this.label = 1;
                                            if(SeekableTransitionState.animateTo$default(this.$transitionState, this.$backStackEntry, null, this, 2, null) == object1) {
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
                        s0.updateRememberedValue(object12);
                    }
                    else {
                        m0 = null;
                    }
                    EffectsKt.LaunchedEffect(s1, ((p)object12), s0, 0);
                    s0.endReplaceGroup();
                    map0 = (Map)object5;
                }
                boolean z15 = s0.changedInstance(map0);
                boolean z16 = s0.changed(g3);
                boolean z17 = s0.changed(((l)object6));
                boolean z18 = s0.changed(((l)object7));
                boolean z19 = s0.changed(((l)object8));
                Object object13 = s0.rememberedValue();
                if((z15 | z16 | z17 | z18 | z19) != 0 || object13 == n0.getEmpty()) {
                    object13 = new l(map0, g3, ((l)object6), ((l)object7), ((l)object8), ((a2)object4), ((D0)object1)) {
                        final androidx.navigation.compose.g $composeNavigator;
                        final l $finalEnter;
                        final l $finalExit;
                        final l $finalSizeTransform;
                        final D0 $inPredictiveBack$delegate;
                        final a2 $visibleEntries$delegate;
                        final Map $zIndices;

                        {
                            this.$zIndices = map0;
                            this.$composeNavigator = g0;
                            this.$finalEnter = l0;
                            this.$finalExit = l1;
                            this.$finalSizeTransform = l2;
                            this.$visibleEntries$delegate = a20;
                            this.$inPredictiveBack$delegate = d00;
                            super(1);
                        }

                        public final q invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                            float f;
                            if(NavHostKt.access$NavHost$lambda$17(this.$visibleEntries$delegate).contains(((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0).getInitialState())) {
                                String s = ((androidx.navigation.s)((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0).getInitialState()).getId();
                                Float float0 = (Float)this.$zIndices.get(s);
                                if(float0 == null) {
                                    String s1 = ((androidx.navigation.s)((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0).getInitialState()).getId();
                                    this.$zIndices.put(s1, 0.0f);
                                    f = 0.0f;
                                }
                                else {
                                    f = (float)float0;
                                }
                                if(!A.areEqual(((androidx.navigation.s)((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0).getTargetState()).getId(), ((androidx.navigation.s)((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0).getInitialState()).getId())) {
                                    f = ((Boolean)this.$composeNavigator.isPop$navigation_compose_release().getValue()).booleanValue() || NavHostKt.access$NavHost$lambda$11(this.$inPredictiveBack$delegate) ? f - 1.0f : f + 1.0f;
                                }
                                String s2 = ((androidx.navigation.s)((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0).getTargetState()).getId();
                                this.$zIndices.put(s2, f);
                                return new q(((x)this.$finalEnter.invoke(((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0))), ((androidx.compose.animation.A)this.$finalExit.invoke(((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0))), f, ((g0)this.$finalSizeTransform.invoke(((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0))));
                            }
                            return AnimatedContentKt.togetherWith(x.Companion.getNone(), androidx.compose.animation.A.Companion.getNone());
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((AnimatedContentTransitionScope)object0));
                        }
                    };
                    s0.updateRememberedValue(object13);
                }
                androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(820763100, true, new U7.r(((SeekableTransitionState)object10), s1, a0, ((D0)object1), ((a2)object4)) {
                    final androidx.navigation.s $backStackEntry;
                    final D0 $inPredictiveBack$delegate;
                    final androidx.compose.runtime.saveable.a $saveableStateHolder;
                    final SeekableTransitionState $transitionState;
                    final a2 $visibleEntries$delegate;

                    {
                        this.$transitionState = seekableTransitionState0;
                        this.$backStackEntry = s0;
                        this.$saveableStateHolder = a0;
                        this.$inPredictiveBack$delegate = d00;
                        this.$visibleEntries$delegate = a20;
                        super(4);
                    }

                    @Override  // U7.r
                    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                        this.invoke(((androidx.compose.animation.d)object0), ((androidx.navigation.s)object1), ((o)object2), ((Number)object3).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.d d0, androidx.navigation.s s0, o o0, int v) {
                        boolean z = A.areEqual(this.$transitionState.getCurrentState(), this.$backStackEntry);
                        if(!NavHostKt.access$NavHost$lambda$11(this.$inPredictiveBack$delegate) && !z) {
                            Object object0 = null;
                            List list0 = NavHostKt.access$NavHost$lambda$17(this.$visibleEntries$delegate);
                            ListIterator listIterator0 = list0.listIterator(list0.size());
                            while(listIterator0.hasPrevious()) {
                                Object object1 = listIterator0.previous();
                                if(A.areEqual(s0, ((androidx.navigation.s)object1))) {
                                    object0 = object1;
                                    break;
                                }
                            }
                            s0 = (androidx.navigation.s)object0;
                        }
                        if(s0 != null) {
                            androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(0xB4B00A4D, true, new p(d0) {
                                final androidx.navigation.s $currentEntry;
                                final androidx.compose.animation.d $this_AnimatedContent;

                                {
                                    this.$currentEntry = s0;
                                    this.$this_AnimatedContent = d0;
                                    super(2);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    this.invoke(((o)object0), ((Number)object1).intValue());
                                    return L.INSTANCE;
                                }

                                public final void invoke(o o0, int v) {
                                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                        ((s)o0).skipToGroupEnd();
                                        return;
                                    }
                                    NavDestination navDestination0 = this.$currentEntry.getDestination();
                                    A.checkNotNull(navDestination0, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                                    ((ComposeNavigator.Destination)navDestination0).getContent$navigation_compose_release().invoke(this.$this_AnimatedContent, this.$currentEntry, o0, 0);
                                }
                            }, o0, 54);
                            NavBackStackEntryProviderKt.LocalOwnersProvider(s0, this.$saveableStateHolder, a0, o0, 0x180);
                        }
                    }
                }, s0, 54);
                AnimatedContentKt.AnimatedContent(transition0, w2, ((l)object13), g4, androidx.navigation.compose.NavHostKt.NavHost.31.INSTANCE, a1, s0, v2 >> 3 & 0x70 | 0x36000 | v2 & 0x1C00, 0);
                Object object14 = transition0.getCurrentState();
                Object object15 = transition0.getTargetState();
                boolean z20 = s0.changed(transition0);
                boolean z21 = s0.changedInstance(q0);
                boolean z22 = s0.changed(g3);
                boolean z23 = s0.changedInstance(map0);
                Object object16 = s0.rememberedValue();
                if((z20 | z21 | z22 | z23) != 0 || object16 == n0.getEmpty()) {
                    object16 = new p(transition0, q0, map0, ((a2)object4), g3, null) {
                        final androidx.navigation.compose.g $composeNavigator;
                        final Q $navController;
                        final Transition $transition;
                        final a2 $visibleEntries$delegate;
                        final Map $zIndices;
                        int label;

                        {
                            this.$transition = transition0;
                            this.$navController = q0;
                            this.$zIndices = map0;
                            this.$visibleEntries$delegate = a20;
                            this.$composeNavigator = g0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new androidx.navigation.compose.NavHostKt.NavHost.33.1(this.$transition, this.$navController, this.$zIndices, this.$visibleEntries$delegate, this.$composeNavigator, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((androidx.navigation.compose.NavHostKt.NavHost.33.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            r.throwOnFailure(object0);
                            if(A.areEqual(this.$transition.getCurrentState(), this.$transition.getTargetState()) && (this.$navController.getCurrentBackStackEntry() == null || A.areEqual(this.$transition.getTargetState(), this.$navController.getCurrentBackStackEntry()))) {
                                Iterable iterable0 = NavHostKt.access$NavHost$lambda$17(this.$visibleEntries$delegate);
                                androidx.navigation.compose.g g0 = this.$composeNavigator;
                                for(Object object1: iterable0) {
                                    g0.onTransitionComplete(((androidx.navigation.s)object1));
                                }
                                Transition transition0 = this.$transition;
                                LinkedHashMap linkedHashMap0 = new LinkedHashMap();
                                for(Object object2: this.$zIndices.entrySet()) {
                                    Map.Entry map$Entry0 = (Map.Entry)object2;
                                    if(!A.areEqual(map$Entry0.getKey(), ((androidx.navigation.s)transition0.getTargetState()).getId())) {
                                        linkedHashMap0.put(map$Entry0.getKey(), map$Entry0.getValue());
                                    }
                                }
                                Map map0 = this.$zIndices;
                                for(Object object3: linkedHashMap0.entrySet()) {
                                    map0.remove(((Map.Entry)object3).getKey());
                                }
                            }
                            return L.INSTANCE;
                        }
                    };
                    s0.updateRememberedValue(object16);
                }
                EffectsKt.LaunchedEffect(object14, object15, ((p)object16), s0, 0);
            }
            s0.endReplaceGroup();
            Navigator navigator1 = q0.getNavigatorProvider().getNavigator("dialog");
            if(navigator1 instanceof m) {
                m0 = (m)navigator1;
            }
            if(m0 == null) {
                u1 u11 = s0.endRestartGroup();
                if(u11 != null) {
                    ((RecomposeScopeImpl)u11).updateScope(new p(q0, navGraph0, w2, g4, l20, l5, l17, l19, l18, v, v1) {
                        final int $$changed;
                        final int $$default;
                        final g $contentAlignment;
                        final l $enterTransition;
                        final l $exitTransition;
                        final NavGraph $graph;
                        final w $modifier;
                        final Q $navController;
                        final l $popEnterTransition;
                        final l $popExitTransition;
                        final l $sizeTransform;

                        {
                            this.$navController = q0;
                            this.$graph = navGraph0;
                            this.$modifier = w0;
                            this.$contentAlignment = g0;
                            this.$enterTransition = l0;
                            this.$exitTransition = l1;
                            this.$popEnterTransition = l2;
                            this.$popExitTransition = l3;
                            this.$sizeTransform = l4;
                            this.$$changed = v;
                            this.$$default = v1;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            NavHostKt.NavHost(this.$navController, this.$graph, this.$modifier, this.$contentAlignment, this.$enterTransition, this.$exitTransition, this.$popEnterTransition, this.$popExitTransition, this.$sizeTransform, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                        }
                    });
                }
                return;
            }
            DialogHostKt.DialogHost(m0, s0, 0);
            l6 = l17;
            l9 = l19;
            g1 = g4;
            l7 = l18;
            l8 = l20;
            w1 = w2;
        }
        u1 u12 = ((s)o1).endRestartGroup();
        if(u12 != null) {
            ((RecomposeScopeImpl)u12).updateScope(new p(q0, navGraph0, w1, g1, l8, l5, l6, l9, l7, v, v1) {
                final int $$changed;
                final int $$default;
                final g $contentAlignment;
                final l $enterTransition;
                final l $exitTransition;
                final NavGraph $graph;
                final w $modifier;
                final Q $navController;
                final l $popEnterTransition;
                final l $popExitTransition;
                final l $sizeTransform;

                {
                    this.$navController = q0;
                    this.$graph = navGraph0;
                    this.$modifier = w0;
                    this.$contentAlignment = g0;
                    this.$enterTransition = l0;
                    this.$exitTransition = l1;
                    this.$popEnterTransition = l2;
                    this.$popExitTransition = l3;
                    this.$sizeTransform = l4;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    NavHostKt.NavHost(this.$navController, this.$graph, this.$modifier, this.$contentAlignment, this.$enterTransition, this.$exitTransition, this.$popEnterTransition, this.$popExitTransition, this.$sizeTransform, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.compose.NavHostKt.NavHost.23 extends Lambda implements l {
            public static final androidx.navigation.compose.NavHostKt.NavHost.23 INSTANCE;

            static {
                androidx.navigation.compose.NavHostKt.NavHost.23.INSTANCE = new androidx.navigation.compose.NavHostKt.NavHost.23();
            }

            public androidx.navigation.compose.NavHostKt.NavHost.23() {
                super(1);
            }

            public final x invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                return EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.f.tween$default(700, 0, null, 6, null), 0.0f, 2, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AnimatedContentTransitionScope)object0));
            }
        }


        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.compose.NavHostKt.NavHost.24 extends Lambda implements l {
            public static final androidx.navigation.compose.NavHostKt.NavHost.24 INSTANCE;

            static {
                androidx.navigation.compose.NavHostKt.NavHost.24.INSTANCE = new androidx.navigation.compose.NavHostKt.NavHost.24();
            }

            public androidx.navigation.compose.NavHostKt.NavHost.24() {
                super(1);
            }

            public final androidx.compose.animation.A invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                return EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.f.tween$default(700, 0, null, 6, null), 0.0f, 2, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AnimatedContentTransitionScope)object0));
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/navigation/s;", "it", "", "invoke", "(Landroidx/navigation/s;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.navigation.compose.NavHostKt.NavHost.31 extends Lambda implements l {
            public static final androidx.navigation.compose.NavHostKt.NavHost.31 INSTANCE;

            static {
                androidx.navigation.compose.NavHostKt.NavHost.31.INSTANCE = new androidx.navigation.compose.NavHostKt.NavHost.31();
            }

            public androidx.navigation.compose.NavHostKt.NavHost.31() {
                super(1);
            }

            public final Object invoke(androidx.navigation.s s0) {
                return s0.getId();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((androidx.navigation.s)object0));
            }
        }

    }

    @SuppressLint({"StateFlowValueCalledInComposition"})
    @f
    public static final void NavHost(Q q0, NavGraph navGraph0, w w0, g g0, l l0, l l1, l l2, l l3, o o0, int v, int v1) {
        l l8;
        l l7;
        g g2;
        l l6;
        l l11;
        g g3;
        l l10;
        l l9;
        l l12;
        l l5;
        l l4;
        g g1;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x93A097D5);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(navGraph0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            w1 = w0;
        }
        else if((v & 0x180) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            g1 = g0;
        }
        else if((v & 0xC00) == 0) {
            g1 = g0;
            v2 |= (((s)o1).changed(g1) ? 0x800 : 0x400);
        }
        else {
            g1 = g0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            l4 = l0;
        }
        else if((v & 0x6000) == 0) {
            l4 = l0;
            v2 |= (((s)o1).changedInstance(l4) ? 0x4000 : 0x2000);
        }
        else {
            l4 = l0;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            l5 = l1;
        }
        else if((0x30000 & v) == 0) {
            l5 = l1;
            v2 |= (((s)o1).changedInstance(l5) ? 0x20000 : 0x10000);
        }
        else {
            l5 = l1;
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o1).changedInstance(l2) ? 0x80000 : 0x100000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o1).changedInstance(l3) ? 0x400000 : 0x800000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 4) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 8) != 0) {
                    g1 = g.Companion.getTopStart();
                }
                if((v1 & 16) != 0) {
                    l4 = androidx.navigation.compose.NavHostKt.NavHost.20.INSTANCE;
                }
                if((v1 & 0x20) != 0) {
                    l5 = androidx.navigation.compose.NavHostKt.NavHost.21.INSTANCE;
                }
                if((v1 & 0x40) == 0) {
                    l12 = l2;
                }
                else {
                    v2 &= 0xFFC7FFFF;
                    l12 = l4;
                }
                if((v1 & 0x80) == 0) {
                    l10 = l3;
                    l9 = l12;
                    g3 = g1;
                    l11 = l5;
                }
                else {
                    v2 &= 0xFE3FFFFF;
                    l9 = l12;
                    g3 = g1;
                    l11 = l5;
                    l10 = l11;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                l9 = l2;
                l10 = l3;
                g3 = g1;
                l11 = l5;
            }
            ((s)o1).endDefaults();
            NavHostKt.NavHost(q0, navGraph0, w1, g3, l4, l11, l9, l10, null, ((s)o1), v2 & 0x1FFFFFE, 0x100);
            l8 = l10;
            l6 = l9;
            l7 = l11;
            g2 = g3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            l6 = l2;
            g2 = g1;
            l7 = l5;
            l8 = l3;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(q0, navGraph0, w1, g2, l4, l7, l6, l8, v, v1) {
                final int $$changed;
                final int $$default;
                final g $contentAlignment;
                final l $enterTransition;
                final l $exitTransition;
                final NavGraph $graph;
                final w $modifier;
                final Q $navController;
                final l $popEnterTransition;
                final l $popExitTransition;

                {
                    this.$navController = q0;
                    this.$graph = navGraph0;
                    this.$modifier = w0;
                    this.$contentAlignment = g0;
                    this.$enterTransition = l0;
                    this.$exitTransition = l1;
                    this.$popEnterTransition = l2;
                    this.$popExitTransition = l3;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    NavHostKt.NavHost(this.$navController, this.$graph, this.$modifier, this.$contentAlignment, this.$enterTransition, this.$exitTransition, this.$popEnterTransition, this.$popExitTransition, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.compose.NavHostKt.NavHost.20 extends Lambda implements l {
            public static final androidx.navigation.compose.NavHostKt.NavHost.20 INSTANCE;

            static {
                androidx.navigation.compose.NavHostKt.NavHost.20.INSTANCE = new androidx.navigation.compose.NavHostKt.NavHost.20();
            }

            public androidx.navigation.compose.NavHostKt.NavHost.20() {
                super(1);
            }

            public final x invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                return EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.f.tween$default(700, 0, null, 6, null), 0.0f, 2, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AnimatedContentTransitionScope)object0));
            }
        }


        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.compose.NavHostKt.NavHost.21 extends Lambda implements l {
            public static final androidx.navigation.compose.NavHostKt.NavHost.21 INSTANCE;

            static {
                androidx.navigation.compose.NavHostKt.NavHost.21.INSTANCE = new androidx.navigation.compose.NavHostKt.NavHost.21();
            }

            public androidx.navigation.compose.NavHostKt.NavHost.21() {
                super(1);
            }

            public final androidx.compose.animation.A invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                return EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.f.tween$default(700, 0, null, 6, null), 0.0f, 2, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AnimatedContentTransitionScope)object0));
            }
        }

    }

    public static final void NavHost(Q q0, Object object0, w w0, g g0, kotlin.reflect.d d0, Map map0, l l0, l l1, l l2, l l3, l l4, l l5, o o0, int v, int v1, int v2) {
        l l10;
        l l9;
        l l8;
        l l7;
        l l6;
        Map map1;
        kotlin.reflect.d d1;
        g g1;
        w w1;
        l l15;
        int v5;
        l l14;
        l l13;
        l l12;
        l l11;
        Map map2;
        kotlin.reflect.d d2;
        g g2;
        w w2;
        l l17;
        int v6;
        int v4;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-1476019057);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(object0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o1).changed(g0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(d0) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o1).changedInstance(map0) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v3 |= (((s)o1).changedInstance(l1) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v3 |= ((v2 & 0x100) != 0 || !((s)o1).changedInstance(l2) ? 0x2000000 : 0x4000000);
        }
        if((0x30000000 & v) == 0) {
            v3 |= ((v2 & 0x200) != 0 || !((s)o1).changedInstance(l3) ? 0x10000000 : 0x20000000);
        }
        if((v2 & 0x400) == 0) {
            v4 = (v1 & 6) == 0 ? v1 | (((s)o1).changedInstance(l4) ? 4 : 2) : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v2 & 0x800) != 0) {
            v4 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v4 |= (((s)o1).changedInstance(l5) ? 0x20 : 16);
        }
        if((v3 & 306783379) != 306783378 || (v4 & 19) != 18 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v2 & 4) == 0 ? w0 : w.Companion;
                g2 = (v2 & 8) == 0 ? g0 : g.Companion.getTopStart();
                d2 = (v2 & 16) == 0 ? d0 : null;
                map2 = (v2 & 0x20) == 0 ? map0 : G0.emptyMap();
                l11 = (v2 & 0x40) == 0 ? l0 : androidx.navigation.compose.NavHostKt.NavHost.15.INSTANCE;
                l l16 = (v2 & 0x80) == 0 ? l1 : androidx.navigation.compose.NavHostKt.NavHost.16.INSTANCE;
                if((v2 & 0x100) == 0) {
                    v6 = v3;
                    l15 = l2;
                }
                else {
                    v6 = v3 & 0xF1FFFFFF;
                    l15 = l11;
                }
                if((v2 & 0x200) == 0) {
                    l17 = l3;
                }
                else {
                    v6 &= 0x8FFFFFFF;
                    l17 = l16;
                }
                if((v2 & 0x400) == 0) {
                    l13 = l17;
                    v5 = v6;
                    l12 = l16;
                    l14 = l4;
                }
                else {
                    l13 = l17;
                    v5 = v6;
                    l14 = null;
                    l12 = l16;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x100) != 0) {
                    v3 &= 0xF1FFFFFF;
                }
                if((v2 & 0x200) != 0) {
                    v3 &= 0x8FFFFFFF;
                }
                w2 = w0;
                g2 = g0;
                d2 = d0;
                map2 = map0;
                l11 = l0;
                l12 = l1;
                l13 = l3;
                l14 = l4;
                v5 = v3;
                l15 = l2;
            }
            ((s)o1).endDefaults();
            boolean z = ((s)o1).changed(d2);
            boolean z1 = ((s)o1).changed(object0);
            Object object1 = ((s)o1).rememberedValue();
            if((z | z1 | ((v4 & 0x70) == 0x20 ? 1 : 0)) != 0 || object1 == o.Companion.getEmpty()) {
                NavGraphBuilder navGraphBuilder0 = new NavGraphBuilder(q0.getNavigatorProvider(), object0, d2, map2);
                l5.invoke(navGraphBuilder0);
                object1 = navGraphBuilder0.build();
                ((s)o1).updateRememberedValue(object1);
            }
            NavHostKt.NavHost(q0, ((NavGraph)object1), w2, g2, l11, l12, l15, l13, l14, ((s)o1), v5 & 8078 | 0xE000 & v5 >> 6 | 0x70000 & v5 >> 6 | 0x380000 & v5 >> 6 | v5 >> 6 & 0x1C00000 | v4 << 24 & 0xE000000, 0);
            l10 = l14;
            l7 = l12;
            map1 = map2;
            d1 = d2;
            l8 = l15;
            w1 = w2;
            l6 = l11;
            l9 = l13;
            g1 = g2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            g1 = g0;
            d1 = d0;
            map1 = map0;
            l6 = l0;
            l7 = l1;
            l8 = l2;
            l9 = l3;
            l10 = l4;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(q0, object0, w1, g1, d1, map1, l6, l7, l8, l9, l10, l5, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final l $builder;
                final g $contentAlignment;
                final l $enterTransition;
                final l $exitTransition;
                final w $modifier;
                final Q $navController;
                final l $popEnterTransition;
                final l $popExitTransition;
                final kotlin.reflect.d $route;
                final l $sizeTransform;
                final Object $startDestination;
                final Map $typeMap;

                {
                    this.$navController = q0;
                    this.$startDestination = object0;
                    this.$modifier = w0;
                    this.$contentAlignment = g0;
                    this.$route = d0;
                    this.$typeMap = map0;
                    this.$enterTransition = l0;
                    this.$exitTransition = l1;
                    this.$popEnterTransition = l2;
                    this.$popExitTransition = l3;
                    this.$sizeTransform = l4;
                    this.$builder = l5;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    NavHostKt.NavHost(this.$navController, this.$startDestination, this.$modifier, this.$contentAlignment, this.$route, this.$typeMap, this.$enterTransition, this.$exitTransition, this.$popEnterTransition, this.$popExitTransition, this.$sizeTransform, this.$builder, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.compose.NavHostKt.NavHost.15 extends Lambda implements l {
            public static final androidx.navigation.compose.NavHostKt.NavHost.15 INSTANCE;

            static {
                androidx.navigation.compose.NavHostKt.NavHost.15.INSTANCE = new androidx.navigation.compose.NavHostKt.NavHost.15();
            }

            public androidx.navigation.compose.NavHostKt.NavHost.15() {
                super(1);
            }

            public final x invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                return EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.f.tween$default(700, 0, null, 6, null), 0.0f, 2, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AnimatedContentTransitionScope)object0));
            }
        }


        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.compose.NavHostKt.NavHost.16 extends Lambda implements l {
            public static final androidx.navigation.compose.NavHostKt.NavHost.16 INSTANCE;

            static {
                androidx.navigation.compose.NavHostKt.NavHost.16.INSTANCE = new androidx.navigation.compose.NavHostKt.NavHost.16();
            }

            public androidx.navigation.compose.NavHostKt.NavHost.16() {
                super(1);
            }

            public final androidx.compose.animation.A invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                return EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.f.tween$default(700, 0, null, 6, null), 0.0f, 2, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AnimatedContentTransitionScope)object0));
            }
        }

    }

    public static final void NavHost(Q q0, String s, w w0, g g0, String s1, l l0, l l1, l l2, l l3, l l4, l l5, o o0, int v, int v1, int v2) {
        g g1;
        l l10;
        l l9;
        l l8;
        l l7;
        l l6;
        String s2;
        w w1;
        l l15;
        int v5;
        g g2;
        l l14;
        l l13;
        l l12;
        l l11;
        String s3;
        w w2;
        int v6;
        int v4;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x6DAFFDB6);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o1).changed(g0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o1).changed(s1) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v3 |= (((s)o1).changedInstance(l1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v3 |= ((v2 & 0x80) != 0 || !((s)o1).changedInstance(l2) ? 0x400000 : 0x800000);
        }
        if((0x6000000 & v) == 0) {
            v3 |= ((v2 & 0x100) != 0 || !((s)o1).changedInstance(l3) ? 0x2000000 : 0x4000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v3 |= (((s)o1).changedInstance(l4) ? 0x20000000 : 0x10000000);
        }
        if((v2 & 0x400) == 0) {
            v4 = (v1 & 6) == 0 ? v1 | (((s)o1).changedInstance(l5) ? 4 : 2) : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 306783379) != 306783378 || (v4 & 3) != 2 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v2 & 4) == 0 ? w0 : w.Companion;
                g2 = (v2 & 8) == 0 ? g0 : g.Companion.getTopStart();
                s3 = (v2 & 16) == 0 ? s1 : null;
                l11 = (v2 & 0x20) == 0 ? l0 : androidx.navigation.compose.NavHostKt.NavHost.7.INSTANCE;
                l12 = (v2 & 0x40) == 0 ? l1 : androidx.navigation.compose.NavHostKt.NavHost.8.INSTANCE;
                if((v2 & 0x80) == 0) {
                    v6 = v3;
                    l15 = l2;
                }
                else {
                    v6 = v3 & 0xFE3FFFFF;
                    l15 = l11;
                }
                if((v2 & 0x100) == 0) {
                    v5 = v6;
                    l13 = l3;
                }
                else {
                    v5 = v6 & 0xF1FFFFFF;
                    l13 = l12;
                }
                l14 = (v2 & 0x200) == 0 ? l4 : null;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x80) != 0) {
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) != 0) {
                    v3 &= 0xF1FFFFFF;
                }
                w2 = w0;
                s3 = s1;
                l11 = l0;
                l12 = l1;
                l13 = l3;
                l14 = l4;
                g2 = g0;
                v5 = v3;
                l15 = l2;
            }
            ((s)o1).endDefaults();
            Object object0 = ((s)o1).rememberedValue();
            if((((v5 & 0x70) == 0x20 ? 1 : 0) | ((0xE000 & v5) == 0x4000 ? 1 : 0) | ((v4 & 14) == 4 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                NavGraphBuilder navGraphBuilder0 = new NavGraphBuilder(q0.getNavigatorProvider(), s, s3);
                l5.invoke(navGraphBuilder0);
                object0 = navGraphBuilder0.build();
                ((s)o1).updateRememberedValue(object0);
            }
            NavHostKt.NavHost(q0, ((NavGraph)object0), w2, g2, l11, l12, l15, l13, l14, ((s)o1), v5 & 8078 | 0xE000 & v5 >> 3 | 0x70000 & v5 >> 3 | 0x380000 & v5 >> 3 | 0x1C00000 & v5 >> 3 | v5 >> 3 & 0xE000000, 0);
            l6 = l11;
            s2 = s3;
            l8 = l15;
            l10 = l14;
            w1 = w2;
            g1 = g2;
            l9 = l13;
            l7 = l12;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            s2 = s1;
            l6 = l0;
            l7 = l1;
            l8 = l2;
            l9 = l3;
            l10 = l4;
            g1 = g0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(q0, s, w1, g1, s2, l6, l7, l8, l9, l10, l5, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final l $builder;
                final g $contentAlignment;
                final l $enterTransition;
                final l $exitTransition;
                final w $modifier;
                final Q $navController;
                final l $popEnterTransition;
                final l $popExitTransition;
                final String $route;
                final l $sizeTransform;
                final String $startDestination;

                {
                    this.$navController = q0;
                    this.$startDestination = s;
                    this.$modifier = w0;
                    this.$contentAlignment = g0;
                    this.$route = s1;
                    this.$enterTransition = l0;
                    this.$exitTransition = l1;
                    this.$popEnterTransition = l2;
                    this.$popExitTransition = l3;
                    this.$sizeTransform = l4;
                    this.$builder = l5;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    NavHostKt.NavHost(this.$navController, this.$startDestination, this.$modifier, this.$contentAlignment, this.$route, this.$enterTransition, this.$exitTransition, this.$popEnterTransition, this.$popExitTransition, this.$sizeTransform, this.$builder, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.compose.NavHostKt.NavHost.7 extends Lambda implements l {
            public static final androidx.navigation.compose.NavHostKt.NavHost.7 INSTANCE;

            static {
                androidx.navigation.compose.NavHostKt.NavHost.7.INSTANCE = new androidx.navigation.compose.NavHostKt.NavHost.7();
            }

            public androidx.navigation.compose.NavHostKt.NavHost.7() {
                super(1);
            }

            public final x invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                return EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.f.tween$default(700, 0, null, 6, null), 0.0f, 2, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AnimatedContentTransitionScope)object0));
            }
        }


        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.compose.NavHostKt.NavHost.8 extends Lambda implements l {
            public static final androidx.navigation.compose.NavHostKt.NavHost.8 INSTANCE;

            static {
                androidx.navigation.compose.NavHostKt.NavHost.8.INSTANCE = new androidx.navigation.compose.NavHostKt.NavHost.8();
            }

            public androidx.navigation.compose.NavHostKt.NavHost.8() {
                super(1);
            }

            public final androidx.compose.animation.A invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                return EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.f.tween$default(700, 0, null, 6, null), 0.0f, 2, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AnimatedContentTransitionScope)object0));
            }
        }

    }

    @f
    public static final void NavHost(Q q0, String s, w w0, g g0, String s1, l l0, l l1, l l2, l l3, l l4, o o0, int v, int v1) {
        l l8;
        l l7;
        g g1;
        w w1;
        String s3;
        l l6;
        l l5;
        l l11;
        int v3;
        l l10;
        g g2;
        w w2;
        l l9;
        int v4;
        String s2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(410432995);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(g0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            s2 = s1;
        }
        else if((v & 0x6000) == 0) {
            s2 = s1;
            v2 |= (((s)o1).changed(s2) ? 0x4000 : 0x2000);
        }
        else {
            s2 = s1;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o1).changedInstance(l2) ? 0x400000 : 0x800000);
        }
        if((0x6000000 & v) == 0) {
            v2 |= ((v1 & 0x100) != 0 || !((s)o1).changedInstance(l3) ? 0x2000000 : 0x4000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o1).changedInstance(l4) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 4) == 0 ? w0 : w.Companion;
                g2 = (v1 & 8) == 0 ? g0 : g.Companion.getTopStart();
                if((v1 & 16) != 0) {
                    s2 = null;
                }
                l9 = (v1 & 0x20) == 0 ? l0 : androidx.navigation.compose.NavHostKt.NavHost.3.INSTANCE;
                l10 = (v1 & 0x40) == 0 ? l1 : androidx.navigation.compose.NavHostKt.NavHost.4.INSTANCE;
                if((v1 & 0x80) == 0) {
                    v4 = v2;
                    l11 = l2;
                }
                else {
                    v4 = v2 & 0xFE3FFFFF;
                    l11 = l9;
                }
                if((v1 & 0x100) == 0) {
                    v3 = v4;
                    l6 = l3;
                }
                else {
                    v3 = v4 & 0xF1FFFFFF;
                    l6 = l10;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                if((v1 & 0x100) != 0) {
                    v2 &= 0xF1FFFFFF;
                }
                l9 = l0;
                l6 = l3;
                w2 = w0;
                g2 = g0;
                l10 = l1;
                v3 = v2;
                l11 = l2;
            }
            ((s)o1).endDefaults();
            Object object0 = ((s)o1).rememberedValue();
            if((((v3 & 0x70) == 0x20 ? 1 : 0) | ((v3 & 0xE000) == 0x4000 ? 1 : 0) | ((0x70000000 & v3) == 0x20000000 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                NavGraphBuilder navGraphBuilder0 = new NavGraphBuilder(q0.getNavigatorProvider(), s, s2);
                l4.invoke(navGraphBuilder0);
                object0 = navGraphBuilder0.build();
                ((s)o1).updateRememberedValue(object0);
            }
            NavHostKt.NavHost(q0, ((NavGraph)object0), w2, g2, l9, l10, l11, l6, null, ((s)o1), v3 & 8078 | 0xE000 & v3 >> 3 | 0x70000 & v3 >> 3 | 0x380000 & v3 >> 3 | v3 >> 3 & 0x1C00000, 0x100);
            l8 = l11;
            w1 = w2;
            g1 = g2;
            s3 = s2;
            l7 = l9;
            l5 = l10;
        }
        else {
            ((s)o1).skipToGroupEnd();
            l5 = l1;
            l6 = l3;
            s3 = s2;
            w1 = w0;
            g1 = g0;
            l7 = l0;
            l8 = l2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(q0, s, w1, g1, s3, l7, l5, l8, l6, l4, v, v1) {
                final int $$changed;
                final int $$default;
                final l $builder;
                final g $contentAlignment;
                final l $enterTransition;
                final l $exitTransition;
                final w $modifier;
                final Q $navController;
                final l $popEnterTransition;
                final l $popExitTransition;
                final String $route;
                final String $startDestination;

                {
                    this.$navController = q0;
                    this.$startDestination = s;
                    this.$modifier = w0;
                    this.$contentAlignment = g0;
                    this.$route = s1;
                    this.$enterTransition = l0;
                    this.$exitTransition = l1;
                    this.$popEnterTransition = l2;
                    this.$popExitTransition = l3;
                    this.$builder = l4;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    NavHostKt.NavHost(this.$navController, this.$startDestination, this.$modifier, this.$contentAlignment, this.$route, this.$enterTransition, this.$exitTransition, this.$popEnterTransition, this.$popExitTransition, this.$builder, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.compose.NavHostKt.NavHost.3 extends Lambda implements l {
            public static final androidx.navigation.compose.NavHostKt.NavHost.3 INSTANCE;

            static {
                androidx.navigation.compose.NavHostKt.NavHost.3.INSTANCE = new androidx.navigation.compose.NavHostKt.NavHost.3();
            }

            public androidx.navigation.compose.NavHostKt.NavHost.3() {
                super(1);
            }

            public final x invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                return EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.f.tween$default(700, 0, null, 6, null), 0.0f, 2, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AnimatedContentTransitionScope)object0));
            }
        }


        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.compose.NavHostKt.NavHost.4 extends Lambda implements l {
            public static final androidx.navigation.compose.NavHostKt.NavHost.4 INSTANCE;

            static {
                androidx.navigation.compose.NavHostKt.NavHost.4.INSTANCE = new androidx.navigation.compose.NavHostKt.NavHost.4();
            }

            public androidx.navigation.compose.NavHostKt.NavHost.4() {
                super(1);
            }

            public final androidx.compose.animation.A invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                return EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.f.tween$default(700, 0, null, 6, null), 0.0f, 2, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AnimatedContentTransitionScope)object0));
            }
        }

    }

    @f
    public static final void NavHost(Q q0, String s, w w0, String s1, l l0, o o0, int v, int v1) {
        w w1;
        String s2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x8741DC0);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            s2 = s1;
        }
        else if((v & 0xC00) == 0) {
            s2 = s1;
            v2 |= (((s)o1).changed(s2) ? 0x800 : 0x400);
        }
        else {
            s2 = s1;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 4) == 0 ? w0 : w.Companion;
            String s3 = (v1 & 8) == 0 ? s2 : null;
            Object object0 = ((s)o1).rememberedValue();
            if((((v2 & 0x1C00) == 0x800 ? 1 : 0) | ((v2 & 0x70) == 0x20 ? 1 : 0) | ((0xE000 & v2) == 0x4000 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                NavGraphBuilder navGraphBuilder0 = new NavGraphBuilder(q0.getNavigatorProvider(), s, s3);
                l0.invoke(navGraphBuilder0);
                object0 = navGraphBuilder0.build();
                ((s)o1).updateRememberedValue(object0);
            }
            NavHostKt.NavHost(q0, ((NavGraph)object0), w2, null, null, null, null, null, null, ((s)o1), v2 & 910, 504);
            s2 = s3;
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(q0, s, w1, s2, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $builder;
                final w $modifier;
                final Q $navController;
                final String $route;
                final String $startDestination;

                {
                    this.$navController = q0;
                    this.$startDestination = s;
                    this.$modifier = w0;
                    this.$route = s1;
                    this.$builder = l0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    NavHostKt.NavHost(this.$navController, this.$startDestination, this.$modifier, this.$route, this.$builder, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void NavHost(Q q0, kotlin.reflect.d d0, w w0, g g0, kotlin.reflect.d d1, Map map0, l l0, l l1, l l2, l l3, l l4, l l5, o o0, int v, int v1, int v2) {
        l l10;
        l l9;
        l l8;
        l l7;
        l l6;
        Map map1;
        kotlin.reflect.d d2;
        g g1;
        w w1;
        l l15;
        int v5;
        l l14;
        l l13;
        l l12;
        l l11;
        Map map2;
        kotlin.reflect.d d3;
        g g2;
        w w2;
        l l17;
        int v6;
        int v4;
        int v3;
        o o1 = ((s)o0).startRestartGroup(750467758);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(d0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o1).changed(g0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(d1) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o1).changedInstance(map0) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v3 |= (((s)o1).changedInstance(l1) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v3 |= ((v2 & 0x100) != 0 || !((s)o1).changedInstance(l2) ? 0x2000000 : 0x4000000);
        }
        if((0x30000000 & v) == 0) {
            v3 |= ((v2 & 0x200) != 0 || !((s)o1).changedInstance(l3) ? 0x10000000 : 0x20000000);
        }
        if((v2 & 0x400) == 0) {
            v4 = (v1 & 6) == 0 ? v1 | (((s)o1).changedInstance(l4) ? 4 : 2) : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v2 & 0x800) != 0) {
            v4 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v4 |= (((s)o1).changedInstance(l5) ? 0x20 : 16);
        }
        if((v3 & 306783379) != 306783378 || (v4 & 19) != 18 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v2 & 4) == 0 ? w0 : w.Companion;
                g2 = (v2 & 8) == 0 ? g0 : g.Companion.getTopStart();
                d3 = (v2 & 16) == 0 ? d1 : null;
                map2 = (v2 & 0x20) == 0 ? map0 : G0.emptyMap();
                l11 = (v2 & 0x40) == 0 ? l0 : androidx.navigation.compose.NavHostKt.NavHost.11.INSTANCE;
                l l16 = (v2 & 0x80) == 0 ? l1 : androidx.navigation.compose.NavHostKt.NavHost.12.INSTANCE;
                if((v2 & 0x100) == 0) {
                    v6 = v3;
                    l15 = l2;
                }
                else {
                    v6 = v3 & 0xF1FFFFFF;
                    l15 = l11;
                }
                if((v2 & 0x200) == 0) {
                    l17 = l3;
                }
                else {
                    v6 &= 0x8FFFFFFF;
                    l17 = l16;
                }
                if((v2 & 0x400) == 0) {
                    l13 = l17;
                    v5 = v6;
                    l12 = l16;
                    l14 = l4;
                }
                else {
                    l13 = l17;
                    v5 = v6;
                    l14 = null;
                    l12 = l16;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x100) != 0) {
                    v3 &= 0xF1FFFFFF;
                }
                if((v2 & 0x200) != 0) {
                    v3 &= 0x8FFFFFFF;
                }
                w2 = w0;
                g2 = g0;
                d3 = d1;
                map2 = map0;
                l11 = l0;
                l12 = l1;
                l13 = l3;
                l14 = l4;
                v5 = v3;
                l15 = l2;
            }
            ((s)o1).endDefaults();
            boolean z = ((s)o1).changed(d3);
            boolean z1 = ((s)o1).changed(d0);
            Object object0 = ((s)o1).rememberedValue();
            if((z | z1 | ((v4 & 0x70) == 0x20 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                NavGraphBuilder navGraphBuilder0 = new NavGraphBuilder(q0.getNavigatorProvider(), d0, d3, map2);
                l5.invoke(navGraphBuilder0);
                object0 = navGraphBuilder0.build();
                ((s)o1).updateRememberedValue(object0);
            }
            NavHostKt.NavHost(q0, ((NavGraph)object0), w2, g2, l11, l12, l15, l13, l14, ((s)o1), v5 & 8078 | 0xE000 & v5 >> 6 | 0x70000 & v5 >> 6 | 0x380000 & v5 >> 6 | v5 >> 6 & 0x1C00000 | v4 << 24 & 0xE000000, 0);
            l10 = l14;
            l7 = l12;
            map1 = map2;
            d2 = d3;
            l8 = l15;
            w1 = w2;
            l6 = l11;
            l9 = l13;
            g1 = g2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            g1 = g0;
            d2 = d1;
            map1 = map0;
            l6 = l0;
            l7 = l1;
            l8 = l2;
            l9 = l3;
            l10 = l4;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(q0, d0, w1, g1, d2, map1, l6, l7, l8, l9, l10, l5, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final l $builder;
                final g $contentAlignment;
                final l $enterTransition;
                final l $exitTransition;
                final w $modifier;
                final Q $navController;
                final l $popEnterTransition;
                final l $popExitTransition;
                final kotlin.reflect.d $route;
                final l $sizeTransform;
                final kotlin.reflect.d $startDestination;
                final Map $typeMap;

                {
                    this.$navController = q0;
                    this.$startDestination = d0;
                    this.$modifier = w0;
                    this.$contentAlignment = g0;
                    this.$route = d1;
                    this.$typeMap = map0;
                    this.$enterTransition = l0;
                    this.$exitTransition = l1;
                    this.$popEnterTransition = l2;
                    this.$popExitTransition = l3;
                    this.$sizeTransform = l4;
                    this.$builder = l5;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    NavHostKt.NavHost(this.$navController, this.$startDestination, this.$modifier, this.$contentAlignment, this.$route, this.$typeMap, this.$enterTransition, this.$exitTransition, this.$popEnterTransition, this.$popExitTransition, this.$sizeTransform, this.$builder, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.compose.NavHostKt.NavHost.11 extends Lambda implements l {
            public static final androidx.navigation.compose.NavHostKt.NavHost.11 INSTANCE;

            static {
                androidx.navigation.compose.NavHostKt.NavHost.11.INSTANCE = new androidx.navigation.compose.NavHostKt.NavHost.11();
            }

            public androidx.navigation.compose.NavHostKt.NavHost.11() {
                super(1);
            }

            public final x invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                return EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.f.tween$default(700, 0, null, 6, null), 0.0f, 2, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AnimatedContentTransitionScope)object0));
            }
        }


        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.compose.NavHostKt.NavHost.12 extends Lambda implements l {
            public static final androidx.navigation.compose.NavHostKt.NavHost.12 INSTANCE;

            static {
                androidx.navigation.compose.NavHostKt.NavHost.12.INSTANCE = new androidx.navigation.compose.NavHostKt.NavHost.12();
            }

            public androidx.navigation.compose.NavHostKt.NavHost.12() {
                super(1);
            }

            public final androidx.compose.animation.A invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                return EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.f.tween$default(700, 0, null, 6, null), 0.0f, 2, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AnimatedContentTransitionScope)object0));
            }
        }

    }

    public static final boolean access$NavHost$lambda$11(D0 d00) {
        return ((Boolean)d00.getValue()).booleanValue();
    }

    public static final void access$NavHost$lambda$12(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }

    public static final List access$NavHost$lambda$15(a2 a20) {
        return (List)a20.getValue();
    }

    public static final List access$NavHost$lambda$17(a2 a20) {
        return (List)a20.getValue();
    }

    public static final List access$NavHost$lambda$6(a2 a20) {
        return (List)a20.getValue();
    }

    public static final float access$NavHost$lambda$8(z0 z00) {
        return z00.getFloatValue();
    }

    public static final void access$NavHost$lambda$9(z0 z00, float f) {
        z00.setFloatValue(f);
    }

    public static final x access$createEnterTransition(NavDestination navDestination0, AnimatedContentTransitionScope animatedContentTransitionScope0) {
        if(navDestination0 instanceof ComposeNavigator.Destination) {
            l l0 = ((ComposeNavigator.Destination)navDestination0).getEnterTransition$navigation_compose_release();
            return l0 == null ? null : ((x)l0.invoke(animatedContentTransitionScope0));
        }
        if(navDestination0 instanceof androidx.navigation.compose.d) {
            l l1 = ((androidx.navigation.compose.d)navDestination0).getEnterTransition$navigation_compose_release();
            return l1 == null ? null : ((x)l1.invoke(animatedContentTransitionScope0));
        }
        return null;
    }

    public static final androidx.compose.animation.A access$createExitTransition(NavDestination navDestination0, AnimatedContentTransitionScope animatedContentTransitionScope0) {
        if(navDestination0 instanceof ComposeNavigator.Destination) {
            l l0 = ((ComposeNavigator.Destination)navDestination0).getExitTransition$navigation_compose_release();
            return l0 == null ? null : ((androidx.compose.animation.A)l0.invoke(animatedContentTransitionScope0));
        }
        if(navDestination0 instanceof androidx.navigation.compose.d) {
            l l1 = ((androidx.navigation.compose.d)navDestination0).getExitTransition$navigation_compose_release();
            return l1 == null ? null : ((androidx.compose.animation.A)l1.invoke(animatedContentTransitionScope0));
        }
        return null;
    }

    public static final x access$createPopEnterTransition(NavDestination navDestination0, AnimatedContentTransitionScope animatedContentTransitionScope0) {
        if(navDestination0 instanceof ComposeNavigator.Destination) {
            l l0 = ((ComposeNavigator.Destination)navDestination0).getPopEnterTransition$navigation_compose_release();
            return l0 == null ? null : ((x)l0.invoke(animatedContentTransitionScope0));
        }
        if(navDestination0 instanceof androidx.navigation.compose.d) {
            l l1 = ((androidx.navigation.compose.d)navDestination0).getPopEnterTransition$navigation_compose_release();
            return l1 == null ? null : ((x)l1.invoke(animatedContentTransitionScope0));
        }
        return null;
    }

    public static final androidx.compose.animation.A access$createPopExitTransition(NavDestination navDestination0, AnimatedContentTransitionScope animatedContentTransitionScope0) {
        if(navDestination0 instanceof ComposeNavigator.Destination) {
            l l0 = ((ComposeNavigator.Destination)navDestination0).getPopExitTransition$navigation_compose_release();
            return l0 == null ? null : ((androidx.compose.animation.A)l0.invoke(animatedContentTransitionScope0));
        }
        if(navDestination0 instanceof androidx.navigation.compose.d) {
            l l1 = ((androidx.navigation.compose.d)navDestination0).getPopExitTransition$navigation_compose_release();
            return l1 == null ? null : ((androidx.compose.animation.A)l1.invoke(animatedContentTransitionScope0));
        }
        return null;
    }

    public static final g0 access$createSizeTransform(NavDestination navDestination0, AnimatedContentTransitionScope animatedContentTransitionScope0) {
        if(navDestination0 instanceof ComposeNavigator.Destination) {
            l l0 = ((ComposeNavigator.Destination)navDestination0).getSizeTransform$navigation_compose_release();
            return l0 == null ? null : ((g0)l0.invoke(animatedContentTransitionScope0));
        }
        if(navDestination0 instanceof androidx.navigation.compose.d) {
            l l1 = ((androidx.navigation.compose.d)navDestination0).getSizeTransform$navigation_compose_release();
            return l1 == null ? null : ((g0)l1.invoke(animatedContentTransitionScope0));
        }
        return null;
    }
}

