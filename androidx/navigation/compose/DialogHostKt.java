package androidx.navigation.compose;

import U7.p;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.SaveableStateHolderKt;
import androidx.compose.runtime.saveable.a;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.M0;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import androidx.navigation.NavDestination;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;

public abstract class DialogHostKt {
    public static final void DialogHost(m m0, o o0, int v) {
        SnapshotStateList snapshotStateList1;
        o o1 = ((s)o0).startRestartGroup(0x118F13D0);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(m0) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            a a0 = SaveableStateHolderKt.rememberSaveableStateHolder(o1, 0);
            a2 a20 = N1.collectAsState(m0.getBackStack$navigation_compose_release(), null, o1, 0, 1);
            SnapshotStateList snapshotStateList0 = DialogHostKt.rememberVisibleList(((List)a20.getValue()), o1, 0);
            DialogHostKt.PopulateVisibleList(snapshotStateList0, ((List)a20.getValue()), o1, 0);
            a2 a21 = N1.collectAsState(m0.getTransitionInProgress$navigation_compose_release(), null, o1, 0, 1);
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = N1.mutableStateListOf();
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).startReplaceGroup(1361037007);
            for(Object object1: snapshotStateList0) {
                androidx.navigation.s s0 = (androidx.navigation.s)object1;
                NavDestination navDestination0 = s0.getDestination();
                A.checkNotNull(navDestination0, "null cannot be cast to non-null type androidx.navigation.compose.DialogNavigator.Destination");
                boolean z = ((s)o1).changedInstance(s0);
                Object object2 = ((s)o1).rememberedValue();
                if(((v1 & 14) == 4 | z) != 0 || object2 == o.Companion.getEmpty()) {
                    object2 = new U7.a(m0, s0) {
                        final androidx.navigation.s $backStackEntry;
                        final m $dialogNavigator;

                        {
                            this.$dialogNavigator = m0;
                            this.$backStackEntry = s0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            this.$dialogNavigator.dismiss$navigation_compose_release(this.$backStackEntry);
                        }
                    };
                    ((s)o1).updateRememberedValue(object2);
                }
                AndroidDialog_androidKt.Dialog(((U7.a)object2), ((l)navDestination0).getDialogProperties$navigation_compose_release(), b.rememberComposableLambda(0x43541EBC, true, new p(s0, m0, a0, ((SnapshotStateList)object0), ((l)navDestination0)) {
                    final androidx.navigation.s $backStackEntry;
                    final l $destination;
                    final m $dialogNavigator;
                    final SnapshotStateList $dialogsToDispose;
                    final a $saveableStateHolder;

                    {
                        this.$backStackEntry = s0;
                        this.$dialogNavigator = m0;
                        this.$saveableStateHolder = a0;
                        this.$dialogsToDispose = snapshotStateList0;
                        this.$destination = l0;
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
                        androidx.navigation.s s0 = this.$backStackEntry;
                        boolean z = ((s)o0).changedInstance(s0);
                        boolean z1 = ((s)o0).changed(this.$dialogNavigator);
                        SnapshotStateList snapshotStateList0 = this.$dialogsToDispose;
                        androidx.navigation.s s1 = this.$backStackEntry;
                        m m0 = this.$dialogNavigator;
                        Object object0 = ((s)o0).rememberedValue();
                        if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                            object0 = new U7.l(s1, m0) {
                                final androidx.navigation.s $backStackEntry;
                                final m $dialogNavigator;
                                final SnapshotStateList $dialogsToDispose;

                                {
                                    this.$dialogsToDispose = snapshotStateList0;
                                    this.$backStackEntry = s0;
                                    this.$dialogNavigator = m0;
                                    super(1);
                                }

                                public final Y invoke(a0 a00) {
                                    this.$dialogsToDispose.add(this.$backStackEntry);
                                    return new h(this.$dialogNavigator, this.$backStackEntry, this.$dialogsToDispose);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    return this.invoke(((a0)object0));
                                }
                            };
                            ((s)o0).updateRememberedValue(object0);
                        }
                        EffectsKt.DisposableEffect(s0, ((U7.l)object0), ((s)o0), 0);
                        androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(0xE256C04C, true, new p(this.$backStackEntry) {
                            final androidx.navigation.s $backStackEntry;
                            final l $destination;

                            {
                                this.$destination = l0;
                                this.$backStackEntry = s0;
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
                                this.$destination.getContent$navigation_compose_release().invoke(this.$backStackEntry, o0, 0);
                            }
                        }, ((s)o0), 54);
                        NavBackStackEntryProviderKt.LocalOwnersProvider(this.$backStackEntry, this.$saveableStateHolder, a0, ((s)o0), 0x180);
                    }
                }, ((s)o1), 54), ((s)o1), 0x180, 0);
            }
            ((s)o1).endReplaceGroup();
            Set set0 = (Set)a21.getValue();
            boolean z1 = ((s)o1).changed(a21);
            Object object3 = ((s)o1).rememberedValue();
            if((z1 | (v1 & 14) == 4) != 0 || object3 == o.Companion.getEmpty()) {
                snapshotStateList1 = (SnapshotStateList)object0;
                object3 = new p(a21, m0, snapshotStateList1, null) {
                    final m $dialogNavigator;
                    final SnapshotStateList $dialogsToDispose;
                    final a2 $transitionInProgress$delegate;
                    int label;

                    {
                        this.$transitionInProgress$delegate = a20;
                        this.$dialogNavigator = m0;
                        this.$dialogsToDispose = snapshotStateList0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.navigation.compose.DialogHostKt.DialogHost.2.1(this.$transitionInProgress$delegate, this.$dialogNavigator, this.$dialogsToDispose, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.navigation.compose.DialogHostKt.DialogHost.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        Iterable iterable0 = DialogHostKt.access$DialogHost$lambda$1(this.$transitionInProgress$delegate);
                        m m0 = this.$dialogNavigator;
                        SnapshotStateList snapshotStateList0 = this.$dialogsToDispose;
                        for(Object object1: iterable0) {
                            androidx.navigation.s s0 = (androidx.navigation.s)object1;
                            if(!((List)m0.getBackStack$navigation_compose_release().getValue()).contains(s0) && !snapshotStateList0.contains(s0)) {
                                m0.onTransitionComplete$navigation_compose_release(s0);
                            }
                        }
                        return L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object3);
            }
            else {
                snapshotStateList1 = (SnapshotStateList)object0;
            }
            EffectsKt.LaunchedEffect(set0, snapshotStateList1, ((p)object3), ((s)o1), 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(m0, v) {
                final int $$changed;
                final m $dialogNavigator;

                {
                    this.$dialogNavigator = m0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    DialogHostKt.DialogHost(this.$dialogNavigator, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void PopulateVisibleList(List list0, Collection collection0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x5BAA69C3);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(list0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(collection0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            boolean z = ((Boolean)((s)o1).consume(M0.getLocalInspectionMode())).booleanValue();
            for(Object object0: collection0) {
                androidx.navigation.s s0 = (androidx.navigation.s)object0;
                y y0 = s0.getLifecycle();
                boolean z1 = ((s)o1).changed(z);
                boolean z2 = ((s)o1).changedInstance(list0);
                boolean z3 = ((s)o1).changedInstance(s0);
                Object object1 = ((s)o1).rememberedValue();
                if((z1 | z2 | z3) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new U7.l(s0, z, list0) {
                        final androidx.navigation.s $entry;
                        final boolean $isInspecting;
                        final List $this_PopulateVisibleList;

                        {
                            this.$entry = s0;
                            this.$isInspecting = z;
                            this.$this_PopulateVisibleList = list0;
                            super(1);
                        }

                        public final Y invoke(a0 a00) {
                            i i0 = new i(this.$entry, this.$isInspecting, this.$this_PopulateVisibleList);
                            this.$entry.getLifecycle().addObserver(i0);
                            return new j(this.$entry, i0);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((a0)object0));
                        }

                        private static final void invoke$lambda$0(boolean z, List list0, androidx.navigation.s s0, F f0, Lifecycle.Event lifecycle$Event0) {
                            if(z && !list0.contains(s0)) {
                                list0.add(s0);
                            }
                            if(lifecycle$Event0 == Lifecycle.Event.ON_START && !list0.contains(s0)) {
                                list0.add(s0);
                            }
                            if(lifecycle$Event0 == Lifecycle.Event.ON_STOP) {
                                list0.remove(s0);
                            }
                        }
                    };
                    ((s)o1).updateRememberedValue(object1);
                }
                EffectsKt.DisposableEffect(y0, ((U7.l)object1), ((s)o1), 0);
            }
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(list0, collection0, v) {
                final int $$changed;
                final Collection $backStack;
                final List $this_PopulateVisibleList;

                {
                    this.$this_PopulateVisibleList = list0;
                    this.$backStack = collection0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    DialogHostKt.PopulateVisibleList(this.$this_PopulateVisibleList, this.$backStack, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final Set access$DialogHost$lambda$1(a2 a20) {
        return (Set)a20.getValue();
    }

    public static final SnapshotStateList rememberVisibleList(Collection collection0, o o0, int v) {
        boolean z = ((Boolean)((s)o0).consume(M0.getLocalInspectionMode())).booleanValue();
        boolean z1 = ((s)o0).changed(collection0);
        Object object0 = ((s)o0).rememberedValue();
        if(z1 || object0 == o.Companion.getEmpty()) {
            object0 = N1.mutableStateListOf();
            ArrayList arrayList0 = new ArrayList();
            for(Object object1: collection0) {
                if((z ? true : ((androidx.navigation.s)object1).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED))) {
                    arrayList0.add(object1);
                }
            }
            ((SnapshotStateList)object0).addAll(arrayList0);
            ((s)o0).updateRememberedValue(object0);
        }
        return (SnapshotStateList)object0;
    }
}

