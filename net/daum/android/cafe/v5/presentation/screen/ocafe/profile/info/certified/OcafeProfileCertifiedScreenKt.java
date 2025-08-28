package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified;

import Bb.c;
import Fa.U;
import Fa.k;
import U7.a;
import U7.p;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import com.google.common.base.z;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.presentation.model.UserInfo.Certified;
import net.daum.android.cafe.v5.presentation.screen.composable.common.c1;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public abstract class OcafeProfileCertifiedScreenKt {
    public static final void OcafeProfileCertifiedScreen(Certified userInfo$Certified0, a a0, o o0, int v) {
        A.checkNotNullParameter(a0, "onNavigateUp");
        o o1 = ((s)o0).startRestartGroup(0x594FE96E);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(userInfo$Certified0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
            NavigationBarTemplate navigationBarTemplate0 = NavigationBarTemplate.OCAFE_PROFILE_MY_CERTIFIED_INFO;
            Object object0 = ((s)o1).rememberedValue();
            if((v1 & 0x70) == 0x20 || object0 == o.Companion.getEmpty()) {
                object0 = new c(a0, 26);
                ((s)o1).updateRememberedValue(object0);
            }
            c1.NavigationScaffold(w0, navigationBarTemplate0, ((e)object0), null, b.rememberComposableLambda(0x7821B430, true, new h(userInfo$Certified0, 0), ((s)o1), 54), ((s)o1), 0x6036, 8);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(userInfo$Certified0, a0, v, 19));
        }
    }

    public static final void OcafeProfileCertifiedScreenRoute(OcafeProfileCertifiedViewModel ocafeProfileCertifiedViewModel0, a a0, o o0, int v, int v1) {
        int v3;
        int v2;
        OcafeProfileCertifiedViewModel ocafeProfileCertifiedViewModel1;
        A.checkNotNullParameter(a0, "onNavigateUp");
        o o1 = ((s)o0).startRestartGroup(0x7EFD9294);
        if((v & 6) == 0) {
            if((v1 & 1) == 0) {
                ocafeProfileCertifiedViewModel1 = ocafeProfileCertifiedViewModel0;
                v2 = ((s)o1).changedInstance(ocafeProfileCertifiedViewModel0) ? 4 : 2;
            }
            else {
                ocafeProfileCertifiedViewModel1 = ocafeProfileCertifiedViewModel0;
                v2 = 2;
            }
            v3 = v | v2;
        }
        else {
            ocafeProfileCertifiedViewModel1 = ocafeProfileCertifiedViewModel0;
            v3 = v;
        }
        if((v & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v3 & 19) != 18 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v1 & 1) != 0) {
                    v3 &= -15;
                }
            }
            else if((v1 & 1) != 0) {
                ((s)o1).startReplaceableGroup(0x70B323C8);
                P0 p00 = androidx.lifecycle.viewmodel.compose.a.INSTANCE.getCurrent(((s)o1), androidx.lifecycle.viewmodel.compose.a.$stable);
                if(p00 == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                J0 j00 = i1.a.createHiltViewModelFactory(p00, ((s)o1), 0);
                ((s)o1).startReplaceableGroup(0x671A9C9B);
                n1.c c0 = p00 instanceof r ? ((r)p00).getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
                D0 d00 = androidx.lifecycle.viewmodel.compose.c.viewModel(OcafeProfileCertifiedViewModel.class, p00, null, j00, c0, ((s)o1), 0x9048, 0);
                ((s)o1).endReplaceableGroup();
                ((s)o1).endReplaceableGroup();
                ocafeProfileCertifiedViewModel1 = (OcafeProfileCertifiedViewModel)d00;
                v3 &= -15;
            }
            ((s)o1).endDefaults();
            a2 a20 = FlowKt.collectAsStateWithLifecycle(ocafeProfileCertifiedViewModel1.getMyCertifiedInfo(), null, null, ((s)o1), 0, 3);
            L l0 = L.INSTANCE;
            boolean z = ((s)o1).changedInstance(ocafeProfileCertifiedViewModel1);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new p(ocafeProfileCertifiedViewModel1, null) {
                    final OcafeProfileCertifiedViewModel $viewModel;
                    int label;

                    {
                        this.$viewModel = ocafeProfileCertifiedViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.OcafeProfileCertifiedScreenKt.OcafeProfileCertifiedScreenRoute.1.1(this.$viewModel, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.OcafeProfileCertifiedScreenKt.OcafeProfileCertifiedScreenRoute.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        this.$viewModel.fetchCertified();
                        return L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.LaunchedEffect(l0, ((p)object0), ((s)o1), 6);
            OcafeProfileCertifiedScreenKt.OcafeProfileCertifiedScreen(((Certified)a20.getValue()), a0, ((s)o1), v3 & 0x70);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new k(ocafeProfileCertifiedViewModel1, a0, v, v1, 16));
        }
    }

    public static final void a(Certified userInfo$Certified0, o o0, int v) {
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x4F63F19B);
        if((((v & 6) == 0 ? (((s)o1).changed(userInfo$Certified0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
            ud.c c0 = ud.c.INSTANCE;
            w w1 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(w0, c0.getColors(o1, 6).getBg1White(o1, 0), null, 2, null), 18.0f, 24.0f);
            androidx.compose.ui.d d0 = g.Companion;
            Arrangement arrangement0 = Arrangement.INSTANCE;
            n0 n00 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getCenterVertically(), o1, 0x30);
            int v1 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v1)) {
                z.w(v1, ((s)o2), v1, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            ImageKt.Image(Z.g.painterResource(S0.ic_badge_certified_56_56, ((s)o1), 0), null, SizeKt.size-3ABfNKs(t0, 56.0f), null, null, 0.0f, null, ((s)o1), 0x1B0, 120);
            s s0 = (s)o1;
            w w3 = PaddingKt.padding-qDBjuR0$default(t0, 16.0f, 0.0f, 0.0f, 0.0f, 14, null);
            n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.getCenter(), d0.getStart(), s0, 6);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p1);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            TextKt.Text--4IGK_g(Z.k.stringResource(Z0.OcafeUserCertifiedActivity_certified, s0, 0), null, c0.getColors(s0, 6).getType1(s0, 0), g0.F.getSp(16), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s0, 0xC00, 0, 0x1FFF2);
            w w5 = PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 4.0f, 0.0f, 0.0f, 13, null);
            n0 n02 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getCenterVertically(), s0, 0x30);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s0, w5);
            a a2 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            p p2 = z.e(f1, s0, n02, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p2);
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            switch(i.$EnumSwitchMapping$0[userInfo$Certified0.getGender().ordinal()]) {
                case 1: {
                    v4 = Z0.OcafeUserCertifiedActivity_gender_male;
                    break;
                }
                case 2: {
                    v4 = Z0.OcafeUserCertifiedActivity_gender_female;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            TextKt.Text--4IGK_g(Z.k.stringResource(v4, s0, 0), null, c0.getColors(s0, 6).getType3(s0, 0), g0.F.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s0, 0xC00, 0, 0x1FFF2);
            i1.Spacer(BackgroundKt.background-bw27NRU$default(SizeKt.size-VpY3zN4(PaddingKt.padding-VpY3zN4$default(t0, 6.0f, 0.0f, 2, null), 1.0f, 12.0f), c0.getColors(s0, 6).getLine3(s0, 0), null, 2, null), s0, 0);
            TextKt.Text--4IGK_g(Z.k.stringResource(Z0.OcafeUserCertifiedActivity_birthday_format, new Object[]{userInfo$Certified0.getBirthday().getYear(), userInfo$Certified0.getBirthday().getMonth(), userInfo$Certified0.getBirthday().getDay()}, s0, 0), null, c0.getColors(s0, 6).getType3(s0, 0), g0.F.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s0, 0xC00, 0, 0x1FFF2);
            s0.endNode();
            s0.endNode();
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(userInfo$Certified0, v, 23));
        }
    }
}

