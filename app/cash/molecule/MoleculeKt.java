package app.cash.molecule;

import U7.l;
import U7.p;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

public abstract class MoleculeKt {
    public static final e0 launchMolecule(V v0, RecompositionMode recompositionMode0, p p0) {
        A.checkNotNullParameter(v0, "<this>");
        A.checkNotNullParameter(recompositionMode0, "mode");
        A.checkNotNullParameter(p0, "body");
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        MoleculeKt.launchMolecule(v0, recompositionMode0, new l(ref$ObjectRef0) {
            final Ref.ObjectRef $flow;

            {
                this.$flow = ref$ObjectRef0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(object0);
                return L.INSTANCE;
            }

            public final void invoke(Object object0) {
                Ref.ObjectRef ref$ObjectRef0 = this.$flow;
                P p0 = (P)ref$ObjectRef0.element;
                if(p0 != null) {
                    ((StateFlowImpl)p0).setValue(object0);
                    return;
                }
                ref$ObjectRef0.element = f0.MutableStateFlow(object0);
            }
        }, p0);
        Object object0 = ref$ObjectRef0.element;
        A.checkNotNull(object0);
        return (e0)object0;
    }

    public static final void launchMolecule(V v0, RecompositionMode recompositionMode0, l l0, p p0) {
        EmptyCoroutineContext emptyCoroutineContext0;
        A.checkNotNullParameter(v0, "<this>");
        A.checkNotNullParameter(recompositionMode0, "mode");
        A.checkNotNullParameter(l0, "emitter");
        A.checkNotNullParameter(p0, "body");
        switch(f.$EnumSwitchMapping$0[recompositionMode0.ordinal()]) {
            case 1: {
                emptyCoroutineContext0 = EmptyCoroutineContext.INSTANCE;
                break;
            }
            case 2: {
                emptyCoroutineContext0 = new GatedFrameClock(v0);
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        V v1 = W.plus(v0, emptyCoroutineContext0);
        Recomposer recomposer0 = new Recomposer(v1.getCoroutineContext());
        u u0 = androidx.compose.runtime.A.Composition(g.INSTANCE, recomposer0);
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        app.cash.molecule.MoleculeKt.launchMolecule.2.1 moleculeKt$launchMolecule$2$10 = new p(recomposer0, u0, ref$ObjectRef0, null) {
            final u $composition;
            final Recomposer $recomposer;
            final Ref.ObjectRef $snapshotHandle;
            int label;

            {
                this.$recomposer = recomposer0;
                this.$composition = u0;
                this.$snapshotHandle = ref$ObjectRef0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new app.cash.molecule.MoleculeKt.launchMolecule.2.1(this.$recomposer, this.$composition, this.$snapshotHandle, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((app.cash.molecule.MoleculeKt.launchMolecule.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            this.label = 1;
                            if(this.$recomposer.runRecomposeAndApplyChanges(this) == object1) {
                                return object1;
                            }
                        }
                        catch(CancellationException unused_ex) {
                        label_9:
                            this.$composition.dispose();
                            androidx.compose.runtime.snapshots.f f0 = (androidx.compose.runtime.snapshots.f)this.$snapshotHandle.element;
                            if(f0 != null) {
                                f0.dispose();
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(CancellationException unused_ex) {
                            goto label_9;
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        kotlinx.coroutines.l.launch$default(v1, null, CoroutineStart.UNDISPATCHED, moleculeKt$launchMolecule$2$10, 1, null);
        app.cash.molecule.MoleculeKt.launchMolecule.2.2 moleculeKt$launchMolecule$2$20 = new l(new Ref.BooleanRef(), v1) {
            final Ref.BooleanRef $applyScheduled;
            final V $this_with;

            {
                this.$applyScheduled = ref$BooleanRef0;
                this.$this_with = v0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(object0);
                return L.INSTANCE;
            }

            public final void invoke(Object object0) {
                A.checkNotNullParameter(object0, "it");
                Ref.BooleanRef ref$BooleanRef0 = this.$applyScheduled;
                if(!ref$BooleanRef0.element) {
                    ref$BooleanRef0.element = true;
                    app.cash.molecule.MoleculeKt.launchMolecule.2.2.1 moleculeKt$launchMolecule$2$2$10 = new p(null) {
                        final Ref.BooleanRef $applyScheduled;
                        int label;

                        {
                            this.$applyScheduled = ref$BooleanRef0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new app.cash.molecule.MoleculeKt.launchMolecule.2.2.1(this.$applyScheduled, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((app.cash.molecule.MoleculeKt.launchMolecule.2.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            r.throwOnFailure(object0);
                            this.$applyScheduled.element = false;
                            androidx.compose.runtime.snapshots.l.Companion.sendApplyNotifications();
                            return L.INSTANCE;
                        }
                    };
                    kotlinx.coroutines.l.launch$default(this.$this_with, null, null, moleculeKt$launchMolecule$2$2$10, 3, null);
                }
            }
        };
        ref$ObjectRef0.element = androidx.compose.runtime.snapshots.l.Companion.registerGlobalWriteObserver(moleculeKt$launchMolecule$2$20);
        u0.setContent(b.composableLambdaInstance(0x87F60120, true, new p(l0, p0) {
            final p $body;
            final l $emitter;

            {
                this.$emitter = l0;
                this.$body = p0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(o o0, int v) {
                if((v & 11) == 2 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Object object0 = this.$body.invoke(o0, 0);
                this.$emitter.invoke(object0);
            }
        }));
    }

    public static final h moleculeFlow(RecompositionMode recompositionMode0, p p0) {
        A.checkNotNullParameter(recompositionMode0, "mode");
        A.checkNotNullParameter(p0, "body");
        switch(f.$EnumSwitchMapping$0[recompositionMode0.ordinal()]) {
            case 1: {
                return j.channelFlow(new MoleculeKt.contextClockFlow.1(p0, null));
            }
            case 2: {
                return j.flow(new MoleculeKt.immediateClockFlow.1(p0, null));
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

