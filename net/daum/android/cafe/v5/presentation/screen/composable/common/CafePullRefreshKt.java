package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults;
import androidx.compose.material3.pulltorefresh.PullToRefreshKt;
import androidx.compose.material3.pulltorefresh.b;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import ud.c;

public abstract class CafePullRefreshKt {
    public static final void CafePullRefreshContent(w w0, boolean z, boolean z1, a a0, q q0, q q1, o o0, int v, int v1) {
        q q2;
        boolean z2;
        w w2;
        w w1;
        int v2;
        A.checkNotNullParameter(a0, "onRefresh");
        A.checkNotNullParameter(q1, "content");
        o o1 = ((s)o0).startRestartGroup(0x83F28EB1);
        if((v1 & 1) != 0) {
            v2 = v | 6;
            w1 = w0;
        }
        else if((v & 6) == 0) {
            w1 = w0;
            v2 = (((s)o1).changed(w1) ? 4 : 2) | v;
        }
        else {
            w1 = w0;
            v2 = v;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(q1) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w1 = w.Companion;
            }
            boolean z3 = (v1 & 2) == 0 ? z : true;
            q q3 = (v1 & 16) == 0 ? q0 : Y0.INSTANCE.getLambda$-43756379$app_prodRelease();
            b b0 = PullToRefreshKt.rememberPullToRefreshState(o1, 0);
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            if(!((Boolean)((D0)object0).getValue()).booleanValue() || z1) {
                ((s)o1).startReplaceGroup(0xDFA2BD31);
            }
            else {
                ((s)o1).startReplaceGroup(0xDFB137C0);
                L l0 = L.INSTANCE;
                Object object1 = ((s)o1).rememberedValue();
                if(object1 == n0.getEmpty()) {
                    object1 = new p(((D0)object0), null) {
                        final D0 $isRefreshing$delegate;
                        int label;

                        {
                            this.$isRefreshing$delegate = d00;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new net.daum.android.cafe.v5.presentation.screen.composable.common.CafePullRefreshKt.CafePullRefreshContent.1.1(this.$isRefreshing$delegate, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((net.daum.android.cafe.v5.presentation.screen.composable.common.CafePullRefreshKt.CafePullRefreshContent.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            r.throwOnFailure(object0);
                            CafePullRefreshKt.access$CafePullRefreshContent$lambda$2(this.$isRefreshing$delegate, false);
                            return L.INSTANCE;
                        }
                    };
                    ((s)o1).updateRememberedValue(object1);
                }
                EffectsKt.LaunchedEffect(l0, ((p)object1), ((s)o1), 6);
            }
            ((s)o1).endReplaceGroup();
            boolean z4 = ((Boolean)((D0)object0).getValue()).booleanValue();
            Object object2 = ((s)o1).rememberedValue();
            if((v2 & 0x1C00) == 0x800 || object2 == n0.getEmpty()) {
                object2 = new q0(a0, ((D0)object0));
                ((s)o1).updateRememberedValue(object2);
            }
            s s0 = (s)o1;
            w w3 = PullToRefreshKt.pullToRefresh-Z4HSEVQ$default(w1, z4, b0, z3, 0.0f, ((a)object2), 8, null);
            androidx.compose.ui.d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = androidx.compose.ui.n.materializeModifier(s0, w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p0);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
            q1.invoke(boxScopeInstance0, s0, ((int)(v2 >> 12 & 0x70 | 6)));
            w w5 = boxScopeInstance0.align(w.Companion, d0.getTopCenter());
            long v4 = c.INSTANCE.getColors(s0, 6).getBg1White(s0, 0);
            long v5 = c.INSTANCE.getColors(s0, 6).getLineRed(s0, 0);
            boolean z5 = ((Boolean)((D0)object0).getValue()).booleanValue();
            t t0 = w.Companion;
            PullToRefreshDefaults.INSTANCE.Indicator-2poqoh4(b0, z5, w5, v4, v5, 0.0f, s0, PullToRefreshDefaults.$stable << 18, 0x20);
            if(!z1 || ((Boolean)((D0)object0).getValue()).booleanValue()) {
                s0.startReplaceGroup(1916025195);
            }
            else {
                s0.startReplaceGroup(0x724CE494);
                w w6 = boxScopeInstance0.align(t0, d0.getCenter());
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v6 = k.getCurrentCompositeKeyHash(s0, 0);
                F f2 = s0.getCurrentCompositionLocalMap();
                w w7 = androidx.compose.ui.n.materializeModifier(s0, w6);
                a a2 = f1.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a2);
                }
                else {
                    s0.useNode();
                }
                p p1 = z.e(f1, s0, n01, s0, f2);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                    z.w(v6, s0, v6, p1);
                }
                Updater.set-impl(s0, w7, f1.getSetModifier());
                q3.invoke(boxScopeInstance0, s0, ((int)(v2 >> 9 & 0x70 | 6)));
                s0.endNode();
            }
            s0.endReplaceGroup();
            s0.endNode();
            w2 = w1;
            z2 = z3;
            q2 = q3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            z2 = z;
            q2 = q0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new cd.r(w2, z2, z1, a0, q2, q1, v, v1));
        }
    }

    public static final void access$CafePullRefreshContent$lambda$2(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }
}

