package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query;

import Fa.X;
import U7.l;
import U7.p;
import Vc.e;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.lifecycle.viewmodel.compose.a;
import com.google.common.base.z;
import hd.h;
import java.util.List;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import n1.c;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.domain.model.RecentShotQueryModel;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public abstract class OcafeSearchShotQueryScreenKt {
    public static final void OcafeSearchShotQueryRoute(OcafeSearchShotQueryViewModel ocafeSearchShotQueryViewModel0, String s, l l0, o o0, int v, int v1) {
        OcafeSearchShotQueryViewModel ocafeSearchShotQueryViewModel2;
        int v3;
        int v2;
        OcafeSearchShotQueryViewModel ocafeSearchShotQueryViewModel1;
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(l0, "onSubmitQuery");
        o o1 = ((s)o0).startRestartGroup(0xB6297E40);
        if((v & 6) == 0) {
            if((v1 & 1) == 0) {
                ocafeSearchShotQueryViewModel1 = ocafeSearchShotQueryViewModel0;
                v2 = ((s)o1).changedInstance(ocafeSearchShotQueryViewModel1) ? 4 : 2;
            }
            else {
                ocafeSearchShotQueryViewModel1 = ocafeSearchShotQueryViewModel0;
                v2 = 2;
            }
            v3 = v2 | v;
        }
        else {
            ocafeSearchShotQueryViewModel1 = ocafeSearchShotQueryViewModel0;
            v3 = v;
        }
        if((v & 0x30) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v3 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            s s1 = (s)o1;
            s1.startDefaults();
            if((v & 1) != 0 && !s1.getDefaultsInvalid()) {
                s1.skipToGroupEnd();
                if((v1 & 1) != 0) {
                    v3 &= -15;
                }
            }
            else if((v1 & 1) != 0) {
                s1.startReplaceableGroup(0x70B323C8);
                P0 p00 = a.INSTANCE.getCurrent(s1, a.$stable);
                if(p00 == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                J0 j00 = i1.a.createHiltViewModelFactory(p00, s1, 0);
                s1.startReplaceableGroup(0x671A9C9B);
                c c0 = p00 instanceof r ? ((r)p00).getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
                D0 d00 = androidx.lifecycle.viewmodel.compose.c.viewModel(OcafeSearchShotQueryViewModel.class, p00, null, j00, c0, s1, 0x9048, 0);
                s1.endReplaceableGroup();
                s1.endReplaceableGroup();
                ocafeSearchShotQueryViewModel1 = (OcafeSearchShotQueryViewModel)d00;
                v3 &= -15;
            }
            s1.endDefaults();
            a2 a20 = N1.rememberUpdatedState(s, s1, v3 >> 3 & 14);
            a2 a21 = L.collectAsStateWithLifecycle(ocafeSearchShotQueryViewModel1, null, null, s1, v3 & 14, 3);
            String s2 = (String)a20.getValue();
            boolean z = s1.changedInstance(ocafeSearchShotQueryViewModel1);
            boolean z1 = s1.changed(a20);
            Object object0 = s1.rememberedValue();
            if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new p(ocafeSearchShotQueryViewModel1, a20, null) {
                    final a2 $updateQuery$delegate;
                    final OcafeSearchShotQueryViewModel $viewModel;
                    int label;

                    {
                        this.$viewModel = ocafeSearchShotQueryViewModel0;
                        this.$updateQuery$delegate = a20;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryScreenKt.OcafeSearchShotQueryRoute.1.1(this.$viewModel, this.$updateQuery$delegate, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryScreenKt.OcafeSearchShotQueryRoute.1.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        String s = OcafeSearchShotQueryScreenKt.access$OcafeSearchShotQueryRoute$lambda$0(this.$updateQuery$delegate);
                        this.$viewModel.setSuggestShotQuery(s);
                        return kotlin.L.INSTANCE;
                    }
                };
                s1.updateRememberedValue(object0);
            }
            EffectsKt.LaunchedEffect(s2, ((p)object0), s1, 0);
            String s3 = (String)a20.getValue();
            net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.a a0 = (net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.a)a21.getValue();
            boolean z2 = s1.changedInstance(ocafeSearchShotQueryViewModel1);
            Object object1 = s1.rememberedValue();
            if(z2 || object1 == o.Companion.getEmpty()) {
                object1 = new l(ocafeSearchShotQueryViewModel1) {
                    {
                        super(1, object0, OcafeSearchShotQueryViewModel.class, "deleteRecentShotQuery", "deleteRecentShotQuery(Ljava/lang/String;)Lkotlinx/coroutines/Job;", 8);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((String)object0));
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke(String s) {
                        A.checkNotNullParameter(s, "p0");
                        ((OcafeSearchShotQueryViewModel)this.receiver).deleteRecentShotQuery(s);
                    }
                };
                s1.updateRememberedValue(object1);
            }
            OcafeSearchShotQueryScreenKt.a(s3, a0, ((l)object1), l0, s1, v3 << 3 & 0x1C00);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        ocafeSearchShotQueryViewModel2 = ocafeSearchShotQueryViewModel1;
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.s(v, ocafeSearchShotQueryViewModel2, v1, s, 10, l0));
        }
    }

    public static final void a(String s, net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.a a0, l l0, l l1, o o0, int v) {
        s s2;
        o o1 = ((s)o0).startRestartGroup(0x380EAD1);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(l1) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            s s1 = (s)o1;
            n n0 = (n)s1.consume(TiaraSectionKt.getLocalTiaraSection());
            t t0 = w.Companion;
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), s1, 0);
            int v2 = k.getCurrentCompositeKeyHash(s1, 0);
            androidx.compose.runtime.F f0 = s1.getCurrentCompositionLocalMap();
            w w0 = androidx.compose.ui.n.materializeModifier(s1, t0);
            f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a1 = f1.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a1);
            }
            else {
                s1.useNode();
            }
            p p0 = z.e(f1, s1, n00, s1, f0);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v2)) {
                z.w(v2, s1, v2, p0);
            }
            Updater.set-impl(s1, w0, f1.getSetModifier());
            K.CafeSimpleLineDivider-aM-cp0Q(null, ud.c.INSTANCE.getColors(s1, 6).getLineDivider(s1, 0), 8.0f, s1, 0x180, 1);
            boolean z = true;
            if(s.length() == 0) {
                s1.startReplaceGroup(0x2C9E415A);
                w w1 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
                List list0 = a0.getRecentShotQueries();
                if((v1 & 0x1C00) != 0x800) {
                    z = false;
                }
                boolean z1 = s1.changed(n0);
                Object object0 = s1.rememberedValue();
                if((z1 | z) != 0 || object0 == o.Companion.getEmpty()) {
                    object0 = new e(l1, n0, 22);
                    s1.updateRememberedValue(object0);
                }
                OcafeSearchShotQueryScreenKt.b(w1, list0, ((l)object0), l0, s1, v1 << 3 & 0x1C00 | 6);
                s1.endReplaceGroup();
                s2 = s1;
            }
            else {
                s1.startReplaceGroup(0x2CA78E0E);
                s2 = s1;
                hd.t.SuggestShotQueriesContent(SizeKt.fillMaxSize$default(t0, 0.0f, 1, null), a0.getSuggestShotQueriesState(), l1, s1, 6 | v1 >> 3 & 0x380, 0);
                s2.endReplaceGroup();
            }
            s2.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new X(s, a0, l0, l1, v, 13));
        }
    }

    public static final String access$OcafeSearchShotQueryRoute$lambda$0(a2 a20) {
        return (String)a20.getValue();
    }

    public static final void access$OcafeSearchShotQueryScreen(String s, net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.a a0, l l0, l l1, o o0, int v) {
        OcafeSearchShotQueryScreenKt.a(s, a0, l0, l1, o0, v);
    }

    public static final void b(w w0, List list0, l l0, l l1, o o0, int v) {
        s s1;
        o o1 = ((s)o0).startRestartGroup(0x67861846);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(l1) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            androidx.compose.ui.d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w1 = androidx.compose.ui.n.materializeModifier(s0, w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p0);
            }
            Updater.set-impl(s0, w1, f1.getSetModifier());
            if(list0.isEmpty()) {
                s1 = s0;
                s1.startReplaceGroup(1206077607);
                net.daum.android.cafe.v5.presentation.screen.composable.cafe.d.CafeErrorLayout(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), ErrorLayoutType.EMPTY_SHOT_RECENT_QUERY, null, s1, 54, 4);
            }
            else {
                s0.startReplaceGroup(1205558822);
                w w2 = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), ScrollKt.rememberScrollState(0, s0, 0, 1), false, null, false, 14, null);
                n0 n01 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), d0.getStart(), s0, 0);
                int v3 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
                w w3 = androidx.compose.ui.n.materializeModifier(s0, w2);
                U7.a a1 = f1.getConstructor();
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
                p p1 = z.e(f1, s0, n01, s0, f2);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                    z.w(v3, s0, v3, p1);
                }
                B.e.B(f1, s0, w3, s0, 0x245AFED5);
                for(Object object0: list0) {
                    h.SearchShotQueryListItem(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), ((RecentShotQueryModel)object0), l0, l1, s0, v1 & 0x380 | 6 | v1 & 0x1C00, 0);
                }
                s1 = s0;
                s1.endReplaceGroup();
                s1.endNode();
            }
            s1.endReplaceGroup();
            s1.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new X(w0, list0, l0, l1, v, 14));
        }
    }
}

